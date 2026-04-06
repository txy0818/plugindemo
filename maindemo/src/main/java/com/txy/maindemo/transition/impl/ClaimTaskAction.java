package com.txy.maindemo.transition.impl;

import com.txy.maindemo.domain.Task;
import com.txy.maindemo.domain.TaskPhase;
import com.txy.maindemo.service.TaskService;
import com.txy.maindemo.transition.Action;
import com.txy.maindemo.transition.TaskContext;
import org.springframework.context.annotation.Lazy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @Author tianxinyu
 * @Create 2026-03-02
 */
@Component
public class ClaimTaskAction implements Action {

    // @Lazy 可以解决循环依赖问题，默认bean是在spring容器启动就生成，@Lazy则在第一次调用他方法时延迟生成
    @Autowired
    @Lazy
    private TaskService taskService;
    @Override
    public Task execute(TaskContext context) {
        // 把任务从公共队列放到个人队列中(redis等)
        taskService.updateTaskById(context.getTaskId(), context.getOperator(), System.currentTimeMillis(), TaskPhase.CLAIM);
        return taskService.queryTaskById(context.getTaskId());
    }
}
