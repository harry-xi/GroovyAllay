plugins {
    id("java-library")
    id("org.allaymc.gradle.plugin") version "0.2.1"
}

// TODO: Update the group to yours (should be same to the package of the plugin main class)
group = "top.harryxi.allay.groovyse"
// TODO: Update the description to yours
description = "Allay's Groovy scripting engine"
version = "0.1.0"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

// See also https://github.com/AllayMC/AllayGradle
allay {
    // TODO: Update the api version to the latest
    // You can find the latest version here: https://central.sonatype.com/artifact/org.allaymc.allay/api
    api = "0.22.0"
    apiOnly = false
    plugin {
        // TODO: Update the entrance when you change your plugin main class
        // Same to `org.allaymc.javaplugintemplate.JavaPluginTemplate`
        entrance = ".GroovyAllay"
        // TODO: Use your handsome name here
        authors += "harry-xi"
        // TODO: Update the website to yours
        website = "https://github.com/harry-xi/GroovyAllay"
    }
}

dependencies {
    compileOnly(group = "org.projectlombok", name = "lombok", version = "1.18.34")
    annotationProcessor(group = "org.projectlombok", name = "lombok", version = "1.18.34")
    // Source: https://mvnrepository.com/artifact/org.apache.groovy/groovy-all
    implementation("org.apache.groovy:groovy-all:5.0.3")
}
