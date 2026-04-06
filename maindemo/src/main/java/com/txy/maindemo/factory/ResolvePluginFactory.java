package com.txy.maindemo.factory;

import com.txy.clientdemo.plugin.IRenderPlugin;
import com.txy.clientdemo.plugin.IResolvePlugin;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.PostConstruct;
import java.util.*;

/**
 * @Author tianxinyu
 * @Create 2026-03-01
 */
@Component
public class ResolvePluginFactory {
    private final List<IResolvePlugin> plugins;

    // 按 pluginName 索引
    private final Map<String, List<IResolvePlugin>> nameMap = new HashMap<>();

    public ResolvePluginFactory(List<IResolvePlugin> plugins) {
        this.plugins = plugins;
    }

    @PostConstruct
    public void init() {
        for (IResolvePlugin plugin : plugins) {
            List<IResolvePlugin> list = nameMap.getOrDefault(plugin.pluginName(), new ArrayList<>());
            list.add(plugin);
            nameMap.put(plugin.pluginName(), list);
        }
    }

    public List<IResolvePlugin> getByName(String pluginName) {
        return nameMap.getOrDefault(pluginName, new ArrayList<>());
    }
}
