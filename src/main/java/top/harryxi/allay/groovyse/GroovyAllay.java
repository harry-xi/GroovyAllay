package top.harryxi.allay.groovyse;


import org.allaymc.api.plugin.Plugin;
import org.allaymc.api.registry.Registries;
import org.allaymc.api.server.Server;



public class GroovyAllay extends Plugin {
    @Override
    public void onLoad() {
        Server.getInstance().getPluginManager().registerCustomSource(new GroovyPluginSource());
        Server.getInstance().getPluginManager().registerCustomLoaderFactory(new GroovyPluginLoaderFactory());
        Registries.COMMANDS.register(new GroovyAllayCommand());
    }

    @Override
    public void onEnable() {
        this.pluginLogger.info("JavaPluginTemplate is enabled!");
    }

    @Override
    public void onDisable() {
        this.pluginLogger.info("JavaPluginTemplate is disabled!");
    }
}