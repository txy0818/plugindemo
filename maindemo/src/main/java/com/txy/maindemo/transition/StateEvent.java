package com.txy.maindemo.transition;

/**
 * @Author tianxinyu
 * @Create 2026-03-01
 */
public enum StateEvent {
    CLAIM, // 领取
    COMPLETE, // 完成
    CLAIM_EXCEPTION, // 待领取异常完结
    COMPLETE_EXCEPTION, // 已领取异常完结
    SKIP; // 已领取跳过
}
