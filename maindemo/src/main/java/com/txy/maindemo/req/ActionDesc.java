package com.txy.maindemo.req;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @Author tianxinyu
 * @Create 2026-03-01
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActionDesc {
    private String action;
    private List<String> rightIds;
}
