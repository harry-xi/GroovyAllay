package top.harryxi.allay.groovyse;


import org.allaymc.api.plugin.PluginLoader;
import org.allaymc.api.plugin.PluginLoader.Factory;

import java.nio.file.Path;

public class GroovyPluginLoaderFactory implements Factory{
    @Override
    public boolean canLoad(Path path) {
        return path.resolve("plugin.groovy").toFile().exists();
    }

    @Override
    public PluginLoader create(Path path) {
        return new GroovyPluginLoader(path);
    }
}
