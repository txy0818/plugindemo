package com.txy.clientdemo.infra;

/**
 * @Author tianxinyu
 * @Create 2026-03-01
 */
public enum ActionType {
    MATCH("match"),
    UNMATCH("unmatch"),
    UNCERTAIN("uncertain");
    private String desc;
    ActionType(String desc) {
        this.desc = desc;
    }
}
