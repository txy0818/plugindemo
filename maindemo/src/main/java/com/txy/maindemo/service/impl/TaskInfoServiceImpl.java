package com.txy.maindemo.service.impl;

import com.txy.maindemo.domain.TaskInfo;
import com.txy.maindemo.mapper.TaskInfoMapper;
import com.txy.maindemo.service.TaskInfoService;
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
public class TaskInfoServiceImpl implements TaskInfoService {
    @Autowired
    private TaskInfoMapper taskInfoMapper;
    @Override
    public void upsertTaskInfo(TaskInfo taskInfo) {
        if (ObjectUtils.isEmpty(taskInfo) || ObjectUtils.isEmpty(taskInfo.getTaskId())
    || taskInfo.getTaskId() == 0L || StringUtils.isBlank(taskInfo.getData())) {
            return;
        }
        taskInfoMapper.insert(taskInfo);
    }

    @Override
    public TaskInfo queryTaskInfoByTaskId(Long taskId) {
        if (ObjectUtils.isEmpty(taskId) || taskId == 0L) {
            return null;
        }
        return taskInfoMapper.queryTaskInfoByTaskId(taskId);
    }
}
