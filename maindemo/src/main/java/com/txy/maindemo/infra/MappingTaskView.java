package com.txy.maindemo.infra;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author tianxinyu
 * @Create 2026-03-01
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MappingTaskView {
    // 任务基本信息
    private Long taskId = 0L;
    private Long batchId = 0L;
    // 渲染组件标识
    private String taskType = "";      // spu_match / sku_match / brand_match

    // 左侧主体
    private Map<String, String> left = new HashMap<>();

    // 右侧候选列表
    private List<Map<String, String>> rights = new ArrayList<>();
}
