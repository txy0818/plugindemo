package com.txy.maindemo.resp;

import com.txy.clientdemo.infra.TaskCommonView;
import com.txy.maindemo.infra.MappingTaskView;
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
public class RenderResp {
    private BaseResp baseResp;
    private MappingTaskView mappingTaskView;
}
