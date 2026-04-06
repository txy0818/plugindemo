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
public class SubEntity {
    private String id = "0";
    private List<Attribute> attributes = Collections.emptyList();
}
