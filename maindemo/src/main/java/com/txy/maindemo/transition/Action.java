package com.txy.maindemo.transition;

import com.txy.maindemo.domain.Task;

/**
 * event 有几个，action就有几个
 * @Author tianxinyu
 * @Create 2026-03-01
 */
@FunctionalInterface
public interface Action {
    Task execute(TaskContext context);
}
