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
public class Task {

    /**
     * 任务ID
     */
    private Long id = 0L;

    /**
     * 批次号
     */
    private Long batchId = 0L;

    /**
     * 插件名称
     */
    private String pluginName = "";

    /**
     * 任务类型 spu/sku/brand
     */
    private String taskType = "";

    /**
     * 阶段 10,20,30
     */
    private Integer phase;

    /**
     * 处理人
     */
    private String operator = "";

    /**
     * 扩展字段(JSON)
     */
    private String ext;

    /**
     * 创建时间
     */
    private Long createTime = System.currentTimeMillis();

    /**
     * 更新时间
     */
    private Long updateTime = System.currentTimeMillis();
}
