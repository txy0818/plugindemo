package com.txy.maindemo.factory;

import com.txy.clientdemo.plugin.IRenderPlugin;
import com.txy.maindemo.utils.ObjectMapperUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author tianxinyu
 * @Create 2026-03-01
 */
@Slf4j
@Component
public class RenderPluginFactory {
    private final List<IRenderPlugin> plugins;

    // 按 pluginName 索引
    private final Map<String, List<IRenderPlugin>> nameMap = new HashMap<>();

    public RenderPluginFactory(List<IRenderPlugin> plugins) {
        this.plugins = plugins;
    }

    @PostConstruct
    public void init() {
        log.info("plugins:{}", plugins);
        for (IRenderPlugin plugin : plugins) {
            List<IRenderPlugin> list = nameMap.getOrDefault(plugin.pluginName(), new ArrayList<>());
            list.add(plugin);
            nameMap.put(plugin.pluginName(), list);
        }
        log.info("nameMap:{}", nameMap.get("plugin_client"));
    }

    public List<IRenderPlugin> getByName(String pluginName) {
        log.info("pluginName:{}", pluginName);
        return nameMap.getOrDefault(pluginName, new ArrayList<>());
    }
}
