package com.txy.maindemo.service;

import com.txy.maindemo.domain.Task;
import com.txy.maindemo.domain.TaskPhase;
import com.txy.maindemo.transition.StateEvent;
import com.txy.maindemo.transition.TaskContext;

/**
 * @Author tianxinyu
 * @Create 2026-03-01
 */
public interface TaskService {
    void upsertTask(Task task);

    void insertTask(Task task);

    Task queryTaskById(Long taskId);

    void updateTaskById(Long taskId, String operator, Long updateTime, TaskPhase phase);

    Task claimTask(Long taskId, String operator);

    void finishTask(Long taskId, String operator);

    void skipTask(Long taskId, String operator);

    void claimTaskException(Long taskId, String operator);
    void finishTaskException(Long taskId, String operator);
}
