package com.txy.maindemo.transition;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Author tianxinyu
 * @Create 2026-03-01
 */
@NoArgsConstructor
@Data
public class TaskContext {
    private Long taskId;
    private Long batchId;
    private String operator;
    private String taskType;


    public TaskContext(Long taskId) {
        this.taskId = taskId;
    }
}
