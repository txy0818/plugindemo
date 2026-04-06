package com.txy.maindemo.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Author tianxinyu
 * @Create 2026-03-01
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaskResult {
    /**
     * ID
     */
    private Long id = 0L;

    /**
     * 任务ID
     */
    private Long taskId = 0L;

    /**
     * 操作类型 MATCH/UNMATCH/UNCERTAIN/REJECT
     */
    private String actionCode = "";

    /**
     * 操作数据(JSON结构)
     */
    private String payload = "";

    /**
     * 操作时间
     */
    private Long resultTime = System.currentTimeMillis();
}
