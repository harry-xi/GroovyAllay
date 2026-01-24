package top.harryxi.allay.groovyse;

import org.allaymc.api.plugin.PluginSource;

import java.nio.file.Path;
import java.util.Set;

public class GroovyPluginSource implements PluginSource {
    @Override
    public Set<Path> find() {
        return Set.of();
    }
}
