package top.harryxi.allay.groovyse;

import groovy.util.ConfigObject;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.allaymc.api.plugin.PluginDependency;
import org.allaymc.api.plugin.PluginDescriptor;

import java.util.List;
import java.util.Map;

@AllArgsConstructor(access = AccessLevel.PROTECTED)
public class GroovyPluginDescriptor implements PluginDescriptor {

    @Getter
    private final String name;
    @Getter
    private final String version;
    @Getter
    private final List<PluginDependency> dependencies;
    @Getter
    private final String description;
    @Getter
    private final String website;
    @Getter
    private final String APIVersion;
    @Getter
    private final List<String> authors;
    @Getter
    private final String entrance;
    @Getter
    private final boolean reloadable;

    protected static GroovyPluginDescriptor descriptorFromConfigObj(ConfigObject descriptor) {
        if (!descriptor.containsKey("name")) throw new GroovyAllayException("Plugin name is missing");
        Object nameObj = descriptor.get("name");
        if (!(nameObj instanceof String)) throw new GroovyAllayException("Plugin name is not a string");

        if (!descriptor.containsKey("version")) throw new GroovyAllayException("Plugin version is missing");
        Object versionObj = descriptor.get("version");
        if (!(versionObj instanceof String)) throw new GroovyAllayException("Plugin version is not a string");

        if (!descriptor.containsKey("APIVersion")) throw new GroovyAllayException("Plugin APIVersion is missing");
        Object apiVersionObj = descriptor.get("APIVersion");
        if (!(apiVersionObj instanceof String)) throw new GroovyAllayException("Plugin APIVersion is not a string");

        Object dependenciesObj = descriptor.containsKey("dependencies") ? descriptor.get("dependencies") : List.of();
        if (!(dependenciesObj instanceof List)) throw new GroovyAllayException("Plugin dependencies must be a list");

        if (!descriptor.containsKey("authors")) throw new GroovyAllayException("Plugin authors is missing");
        Object authorsObj = descriptor.get("authors");
        if (!(authorsObj instanceof List)) throw new GroovyAllayException("Plugin authors must be a list");

        Object descriptionObj = descriptor.containsKey("description") ? descriptor.get("description") : "";
        if (!(descriptionObj instanceof String)) throw new GroovyAllayException("Plugin description must be a string");

        Object websiteObj = descriptor.containsKey("website") ? descriptor.get("website") : "";
        if (!(websiteObj instanceof String)) throw new GroovyAllayException("Plugin website must be a string");

        Object reloadableObj = descriptor.containsKey("reloadable") ? descriptor.get("reloadable") : false;
        if (!(reloadableObj instanceof Boolean)) throw new GroovyAllayException("Plugin reloadable must be a boolean");

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> dependencies = (List<Map<String, Object>>) dependenciesObj;
        @SuppressWarnings("unchecked")
        List<String> authors = (List<String>) authorsObj;
        return new GroovyPluginDescriptor(
                (String) nameObj,
                (String) versionObj,
                dependencies.stream()
                        .map(dep -> {
                            Object depName = dep.get("name");
                            Object depVersion = dep.getOrDefault("version", "*");
                            Object depOptional = dep.getOrDefault("optional", false);
                            if (!(depName instanceof String)) throw new GroovyAllayException("Dependency name must be a string");
                            if (!(depVersion instanceof String)) throw new GroovyAllayException("Dependency version must be a string");
                            if (!(depOptional instanceof Boolean)) throw new GroovyAllayException("Dependency optional must be a boolean");
                            return new PluginDependency(
                                    (String) depName,
                                    (String) depVersion,
                                    (Boolean) depOptional
                            );
                        })
                        .toList(),
                (String) descriptionObj,
                (String) websiteObj,
                (String) apiVersionObj,
                authors,
                "",
                (Boolean) reloadableObj
        );
    }
}