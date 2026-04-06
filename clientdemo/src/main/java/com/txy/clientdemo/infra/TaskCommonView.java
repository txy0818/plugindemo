package com.txy.clientdemo.infra;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collections;
import java.util.List;

/**
 * @Author tianxinyu
 * @Create 2026-02-27
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaskCommonView {
    private Entity leftEntity;
    // size = 0 的list
    private List<Entity> rightEntity = Collections.emptyList();

}
