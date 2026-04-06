package com.txy.maindemo.req;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @Author tianxinyu
 * @Create 2026-02-28
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResolveReq {
    private Long taskId;
    private List<ActionDesc> actions;
}
