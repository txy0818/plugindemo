package com.txy.maindemo.service.impl;

import com.txy.maindemo.domain.Task;
import com.txy.maindemo.domain.TaskPhase;
import com.txy.maindemo.mapper.TaskMapper;
import com.txy.maindemo.service.TaskService;
import com.txy.maindemo.transition.StateEvent;
import com.txy.maindemo.transition.StateMachine;
import com.txy.maindemo.transition.TaskContext;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

/**
 * @Author tianxinyu
 * @Create 2026-03-01
 */
@Service
@Slf4j
public class TaskServiceImpl implements TaskService {

    private final StateMachine stateMachine;

    public TaskServiceImpl(@Lazy StateMachine stateMachine) {
        this.stateMachine = stateMachine;
    }
    @Override
    public Task claimTask(Long taskId, String operator) {
        TaskContext taskContext = new TaskContext();
        taskContext.setTaskId(taskId);
        taskContext.setOperator(operator);
        return stateMachine.trigger(TaskPhase.CREATE, StateEvent.CLAIM, taskContext);
    }
    @Override
    public void finishTask(Long taskId, String operator) {
        TaskContext taskContext = new TaskContext();
        taskContext.setTaskId(taskId);
        taskContext.setOperator(operator);
        stateMachine.trigger(TaskPhase.CLAIM, StateEvent.COMPLETE, taskContext);

    }
    @Override
    public void skipTask(Long taskId, String operator) {
        TaskContext taskContext = new TaskContext();
        taskContext.setTaskId(taskId);
        taskContext.setOperator(operator);
        stateMachine.trigger(TaskPhase.CLAIM, StateEvent.SKIP, taskContext);
    }
    @Override
    public void claimTaskException(Long taskId, String operator) {
        TaskContext taskContext = new TaskContext();
        taskContext.setTaskId(taskId);
        taskContext.setOperator(operator);
        stateMachine.trigger(TaskPhase.CREATE, StateEvent.CLAIM_EXCEPTION, taskContext);
    }
    @Override
    public void finishTaskException(Long taskId, String operator) {
        TaskContext taskContext = new TaskContext();
        taskContext.setTaskId(taskId);
        taskContext.setOperator(operator);
        stateMachine.trigger(TaskPhase.CLAIM, StateEvent.COMPLETE_EXCEPTION, taskContext);
    }

    @Autowired
    private TaskMapper taskMapper;
    @Override
    public void upsertTask(Task task) {
        if (ObjectUtils.isEmpty(task)) {
            return;
        }
        taskMapper.upsert(task);
    }

    @Override
    public void insertTask(Task task) {
        if (ObjectUtils.isEmpty(task)) {
            return;
        }
        taskMapper.insert(task);
    }

    @Override
    public Task queryTaskById(Long taskId) {
        if (ObjectUtils.isEmpty(taskId) || taskId <= 0) {
            return null;
        }
        return taskMapper.queryTaskById(taskId);
    }

    @Override
    public void updateTaskById(Long taskId, String operator, Long updateTime, TaskPhase phase) {
        if (ObjectUtils.isEmpty(taskId) || taskId <= 0 || StringUtils.isBlank(operator)) {
            return;
        }
        taskMapper.updateTaskById(taskId, operator, updateTime, phase.getPhase());
    }


}
