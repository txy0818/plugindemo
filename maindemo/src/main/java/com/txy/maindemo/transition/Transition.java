package com.txy.maindemo.transition;

import com.txy.maindemo.domain.TaskPhase;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * @Author tianxinyu
 * @Create 2026-03-01
 */
@Data
@AllArgsConstructor
public class Transition {
    private final TaskPhase source;
    private final StateEvent event;
    private final TaskPhase target;
    private final Action action;
}
