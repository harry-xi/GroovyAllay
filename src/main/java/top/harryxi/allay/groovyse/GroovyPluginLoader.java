package top.harryxi.allay.groovyse;

import groovy.lang.Binding;
import groovy.util.ConfigSlurper;
import groovy.util.GroovyScriptEngine;
import lombok.Getter;
import lombok.SneakyThrows;
import org.allaymc.api.plugin.*;
import org.slf4j.LoggerFactory;
import java.nio.file.Path;

public class GroovyPluginLoader implements PluginLoader {

    @Getter
    private final Path pluginPath;

    private GroovyPluginDescriptor pluginDescriptor;

    private GroovyPluginScript pluginScript;

    protected GroovyPluginLoader(Path path) {
        pluginPath = path;
    }

    @SneakyThrows
    @Override
    public PluginDescriptor loadDescriptor() {
        var oldCl = Thread.currentThread().getContextClassLoader();
        try {
            Thread.currentThread().setContextClassLoader(getClass().getClassLoader());
            var descriptor = new ConfigSlurper().parse(
                    pluginPath.resolve("plugin.groovy").toUri().toURL()
            );

            pluginDescriptor = GroovyPluginDescriptor.descriptorFromConfigObj(descriptor);
            return pluginDescriptor;
        } finally {
            Thread.currentThread().setContextClassLoader(oldCl);
        }
    }

    @SneakyThrows
    @Override
    public PluginContainer loadPlugin() {
        var binding = new Binding();
        binding.setVariable("logger", LoggerFactory.getLogger(pluginDescriptor.getName()));
        var engine = new GroovyScriptEngine(pluginPath.toString());
        engine.getConfig().setScriptBaseClass("top.harryxi.allay.groovyse.GroovyPluginScript");
        return new PluginContainer(
                new Plugin() {
                    @SneakyThrows
                    @Override
                    public void onLoad() {
                        pluginScript = (GroovyPluginScript) engine.createScript("main.groovy", binding);
                        pluginScript.run();
                    }
                    @Override
                    public boolean isReloadable() {
                        return true;
                    }
                    @Override
                    public void reload() {
                    }
                    @Override
                    public void onEnable() {
                        if (pluginScript != null && pluginScript.onEnableClosure != null) {
                            pluginScript.onEnableClosure.call();
                        }
                    }
                    @Override
                    public void onDisable() {
                        if (pluginScript != null && pluginScript.onDisableClosure != null) {
                            pluginScript.onDisableClosure.call();
                        }
                    }
                },
                pluginDescriptor
                ,this, pluginPath
        );
    }
}
