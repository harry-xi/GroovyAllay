package top.harryxi.allay.groovyse;

import groovy.lang.Closure;
import groovy.lang.Script;

public abstract class GroovyPluginScript extends Script {
    protected Closure<?> onEnableClosure;
    protected Closure<?> onDisableClosure;

    public void onEnable(Closure<?> closure) {
        this.onEnableClosure = closure;
    }
    public void onDisable(Closure<?> closure) {
        this.onDisableClosure = closure;
    }
}
