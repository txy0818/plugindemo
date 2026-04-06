package com.txy.maindemo.service;

import com.txy.maindemo.domain.TaskResult;

/**
 * @Author tianxinyu
 * @Create 2026-03-01
 */
public interface TaskResultService {
    void upsertTaskResult(TaskResult taskResult);
}
