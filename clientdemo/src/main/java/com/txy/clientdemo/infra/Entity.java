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
public class Entity {
    /**
     * 实体id
     */
    private String id = "0";

    /**
     * 子实体列表
     */
    private List<SubEntity> subEntities = Collections.emptyList();

    /**
     * 实体属性
     */
    private List<Attribute> attributes = Collections.emptyList();

}

