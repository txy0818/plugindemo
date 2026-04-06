package com.txy.maindemo.service;

import com.txy.maindemo.domain.TaskInfo;

/**
 * @Author tianxinyu
 * @Create 2026-03-01
 */
public interface TaskInfoService {
    void upsertTaskInfo(TaskInfo taskInfo);

    TaskInfo queryTaskInfoByTaskId(Long taskId);
}
