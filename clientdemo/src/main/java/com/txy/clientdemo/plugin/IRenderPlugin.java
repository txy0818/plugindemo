package com.txy.clientdemo.plugin;

import com.txy.clientdemo.infra.TaskCommonView;
import com.txy.clientdemo.infra.TaskType;

/**
 * @Author tianxinyu
 * @Create 2026-02-27
 */
public interface IRenderPlugin {
    TaskType clientType();

    String pluginName();

    TaskCommonView render(String context);

}
