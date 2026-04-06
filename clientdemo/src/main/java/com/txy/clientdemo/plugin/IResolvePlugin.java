package com.txy.clientdemo.plugin;


import com.txy.clientdemo.infra.MappingResult;
import com.txy.clientdemo.infra.TaskType;

/**
 * @Author tianxinyu
 * @Create 2026-02-27
 */
public interface IResolvePlugin {

    TaskType clientType();

    String pluginName();

    void resolve(MappingResult mappingResult);
}
