package com.txy.maindemo.service.impl;

import com.txy.maindemo.domain.TaskResult;
import com.txy.maindemo.mapper.TaskResultMapper;
import com.txy.maindemo.service.TaskResultService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @Author tianxinyu
 * @Create 2026-03-01
 */
@Service
@Slf4j
public class TaskResultServiceImpl implements TaskResultService {
    @Autowired
    private TaskResultMapper taskResultMapper;
    @Override
    public void upsertTaskResult(TaskResult taskResult) {
        if (ObjectUtils.isEmpty(taskResult) || ObjectUtils.isEmpty(taskResult.getTaskId())
                || taskResult.getTaskId() == 0L || StringUtils.isBlank(taskResult.getActionCode())
        || StringUtils.isBlank(taskResult.getPayload())) {
            return;
        }
        taskResultMapper.upsert(taskResult);
    }
}
