package com.txy.clientdemo.infra;

import lombok.Data;

import java.util.Map;

/**
 * @Author tianxinyu
 * @Create 2026-02-27
 */
@Data
public class MappingResult {

    /**
     * 任务ID
     */
    private Long id;

    /**
     * 批次号
     */
    private Long batchId;

    /**
     * 插件名称
     */
    private String pluginName;

    /**
     * 任务类型 spu/sku/brand
     */
    private String taskType;

    private Map<String, String> actionJson;

    private String content;

    private String leftId;
}
