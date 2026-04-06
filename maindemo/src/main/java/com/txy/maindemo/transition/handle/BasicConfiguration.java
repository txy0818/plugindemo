package com.txy.maindemo.transition.handle;

import com.txy.maindemo.domain.TaskPhase;
import com.txy.maindemo.transition.StateEvent;
import com.txy.maindemo.transition.StateMachine;
import com.txy.maindemo.transition.Transition;
import com.txy.maindemo.transition.impl.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @Author tianxinyu
 * @Create 2026-03-02
 */
@Configuration
public class BasicConfiguration {

    @Autowired
    private ClaimTaskAction claimTaskAction;
    @Autowired
    private FinishTaskAction finishTaskAction;
    @Autowired
    private ClaimTaskExceptionAction claimTaskExceptionAction;
    @Autowired
    private FinishTaskExceptionAction finishTaskExceptionAction;
    @Autowired
    private SkipTaskAction skipTaskAction;

    @Bean
    public StateMachine stateMachine() {
        StateMachine stateMachine = new StateMachine();
        // context -> claimTaskAction.execute(context) 创建一个新对象
//        stateMachine.addTransition(new Transition(TaskPhase.CREATE, StateEvent.CLAIM, TaskPhase.CLAIM, context -> claimTaskAction.execute(context)));
        stateMachine.addTransition(new Transition(TaskPhase.CREATE, StateEvent.CLAIM, TaskPhase.CLAIM, claimTaskAction));
        stateMachine.addTransition(new Transition(TaskPhase.CLAIM, StateEvent.COMPLETE, TaskPhase.END, finishTaskAction));
        // 待领取异常
        stateMachine.addTransition(new Transition(TaskPhase.CREATE, StateEvent.CLAIM_EXCEPTION, TaskPhase.END, claimTaskExceptionAction));
        // 领取异常
        stateMachine.addTransition(new Transition(TaskPhase.CLAIM, StateEvent.COMPLETE_EXCEPTION, TaskPhase.END, finishTaskExceptionAction));
        // 领取后跳过
        stateMachine.addTransition(new Transition(TaskPhase.CLAIM, StateEvent.SKIP, TaskPhase.END, skipTaskAction));
        return stateMachine;
    }
}
