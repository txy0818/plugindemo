package com.txy.maindemo.transition;

import com.txy.maindemo.domain.Task;
import com.txy.maindemo.domain.TaskPhase;

import java.util.HashMap;
import java.util.Map;

/**
 * @Author tianxinyu
 * @Create 2026-03-01
 */
public class StateMachine {
    private final Map<TaskPhase, Map<StateEvent, Transition>> transitions = new HashMap<>();

    public void addTransition(Transition transition) {
        transitions.computeIfAbsent(transition.getSource(), k -> new HashMap<>())
                .put(transition.getEvent(), transition);
    }

    public Task trigger(TaskPhase currentPhase, StateEvent event, TaskContext taskContext) {
        Map<StateEvent, Transition> stateEventTransitionMap = transitions.get(currentPhase);
        if (stateEventTransitionMap == null || !stateEventTransitionMap.containsKey(event)) {
            throw new IllegalStateException("非法状态转移:" + currentPhase + "->" + event);
        }

        Transition transition = stateEventTransitionMap.get(event);
        if (transition.getAction() != null) {
            return transition.getAction().execute(taskContext);
        }
        return null;
    }

}
