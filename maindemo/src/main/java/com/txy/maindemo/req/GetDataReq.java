package com.txy.maindemo.req;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Author tianxinyu
 * @Create 2026-02-28
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetDataReq {
    private String pluginName = "";
    private Long batchId = 0L;
    private String taskType = "";
    private String content = "";
}
