package com.txy.maindemo.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Author tianxinyu
 * @Create 2026-03-01
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaskInfo {
    private Long id = 0L;
    private Long taskId = 0L;
    private String data = "";
}
