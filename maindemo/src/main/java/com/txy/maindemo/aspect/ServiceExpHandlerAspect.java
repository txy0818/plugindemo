package com.txy.maindemo.aspect;

import com.txy.maindemo.resp.BaseResp;
import com.txy.maindemo.resp.constants.BaseRespConstant;
import com.txy.maindemo.utils.ObjectMapperUtils;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.ReflectionUtils;
import org.springframework.util.StopWatch;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

@Component
@Aspect
@Slf4j
@Order(1000)
public class ServiceExpHandlerAspect {
    // 方法上的注解
    @Pointcut("@annotation(com.txy.maindemo.aspect.LogExecution)")
    private void pointCut() {
    }

    @Around("pointCut()")
    public Object serviceExceptionHandler(ProceedingJoinPoint joinPoint)
            throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        Object res;
        // 方法信息
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        // 获取该注解
        LogExecution annotation = signature.getMethod().getAnnotation(LogExecution.class);
        // 计时器
        final StopWatch stopWatch = new StopWatch();
        try {
            if (annotation.logTime()) {
                stopWatch.start();
            }
            res = joinPoint.proceed();
        } catch (Throwable throwable) {
            log.error("统一异常处理,入参:{} ", ObjectMapperUtils.toJSON(Arrays.stream(joinPoint.getArgs())
                    .map(LogArgFilter::filter)), throwable);
          	// 创建出返回值
            res = ReflectionUtils.accessibleConstructor(annotation.returnType()).newInstance();

            Field responseFiled;
            Field[] fields = annotation.returnType().getDeclaredFields();
            for (Field field : fields) {
                if (BaseResp.class.isAssignableFrom(field.getType())) {
                    ReflectionUtils.makeAccessible(field);
                    BaseResp responseInfo =
                            BaseRespConstant.failUnknown("异常信息:" + throwable.getMessage());
                    responseFiled = field;
                    ReflectionUtils.setField(responseFiled, res, responseInfo);
                    break;
                }
            }
        } finally {
            if (annotation.logTime()) {
                stopWatch.stop();
                log.info("接口总耗时:{} 毫秒", stopWatch.getTotalTimeMillis());
            }
        }
        return res;
    }
}