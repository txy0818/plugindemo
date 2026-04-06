package com.txy.clientdemo.infra;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Author tianxinyu
 * @Create 2026-02-27
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Attribute {

    private String key;

    private String value;
}
