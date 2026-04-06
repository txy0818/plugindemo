package com.txy.maindemo.domain;

/**
 * @Author tianxinyu
 * @Create 2026-03-01
 */
public enum TaskPhase {
    CREATE(10),
    CLAIM(20),
    END(30);
    private int phase;
    TaskPhase(int phase) {
        this.phase = phase;
    }

    public int getPhase() {
        return phase;
    }
}
