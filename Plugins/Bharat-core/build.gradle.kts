buildscript {
    repositories {
        mavenCentral()
    }
    dependencies {
        classpath("com.guardsquare:proguard-gradle:7.6.1")
    }
}

plugins {
    id("java-library")
    id("maven-publish")
    id("io.papermc.paperweight.userdev") version "2.0.0-beta.21"
    id("com.gradleup.shadow") version "9.4.1"
}

import proguard.gradle.ProGuardTask

group = "com.sryel"
version = "5.0"
description = "A dedicated, heavily optimized core plugin for BharatMC."

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(21))
}

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
    maven("https://repo.extendedclip.com/content/repositories/placeholderapi/")
    maven("https://repo.incredibleplugins.com/releases")
    maven("https://repo.codemc.io/repository/maven-releases/")
    maven("https://jitpack.io")
    maven("https://repo.luckperms.net/repository/everything/")
    maven("https://maven.enginehub.org/repo/")
    maven("https://repo.opencollab.dev/maven-snapshots/")
    maven("https://repo.opencollab.dev/maven-releases/")
    maven("https://repo.aurelium.dev/repository/maven-public/")
    maven("https://repo.viaversion.com")
}

dependencies {
    paperweight.paperDevBundle("1.21.11-R0.1-SNAPSHOT")
    compileOnly("me.clip:placeholderapi:2.11.6")
    compileOnly("com.github.MilkBowl:VaultAPI:1.7") {
        exclude(group = "org.bukkit", module = "bukkit")
    }
    compileOnly("com.github.NEZNAMY:TAB-API:5.0.3")
    compileOnly("net.luckperms:api:5.4")
    compileOnly("com.incredibleplugins:lands-api:7.25.14")
    compileOnly("com.sk89q.worldguard:worldguard-bukkit:7.0.9")
    compileOnly("dev.aurelium:auraskills-api:2.3.12")
    compileOnly("dev.aurelium:auraskills-api-bukkit:2.3.12")

    // High performance primitive collections
    implementation("it.unimi.dsi:fastutil:8.5.15")
    
    implementation("com.github.ben-manes.caffeine:caffeine:3.1.8")
    
    // High performance database connection pool
    implementation("com.zaxxer:HikariCP:6.2.1")
    implementation("org.postgresql:postgresql:42.7.2")
    implementation("com.h2database:h2:2.2.224")

    // Lamp command library
    val lampVersion = "4.0.0-rc.1"
    implementation("io.github.revxrsal:lamp.common:$lampVersion")
    implementation("io.github.revxrsal:lamp.bukkit:$lampVersion")
    
    // implementation("com.github.retrooper:packetevents-spigot:2.7.0")
    
    // Floodgate & Cumulus (Bedrock UI)
    compileOnly("org.geysermc.floodgate:api:2.2.3-SNAPSHOT")
    compileOnly("org.geysermc.cumulus:cumulus:1.1.2")
    compileOnly("com.viaversion:viaversion-api:5.0.0")
}

tasks {

    
    jar {
        archiveFileName.set("BharatCore-Plain.jar")
    }

    shadowJar {
        archiveClassifier.set("shadow")
        archiveFileName.set("BharatCore-Production.jar")
        
        // Size Optimization
        minimize {
            exclude(dependency("com.github.ben-manes.caffeine:caffeine:.*"))
            exclude(dependency("com.zaxxer:HikariCP:.*"))
            exclude(dependency("org.postgresql:postgresql:.*"))
            exclude(dependency("com.h2database:h2:.*"))
        }

        // Relocate all dependencies to prevent conflicts with other plugins
        relocate("it.unimi.dsi.fastutil", "com.sryel.bharatcore.lib.fastutil")
        relocate("com.github.benmanes.caffeine", "com.sryel.bharatcore.lib.caffeine")
        relocate("com.zaxxer.hikari", "com.sryel.bharatcore.lib.hikari")
        relocate("revxrsal.commands", "com.sryel.bharatcore.lib.lamp")
        relocate("org.h2", "com.sryel.bharatcore.lib.h2")

    }

    val proguard by registering(ProGuardTask::class) {
        val shadowJarTask = named<com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar>("shadowJar").get()
        
        injars(shadowJarTask.archiveFile)
        outjars("build/libs/${project.name}-${project.version}-obf.jar")

        libraryjars(configurations.compileClasspath.get().files)
        libraryjars(System.getProperty("java.home") + "/jmods/java.base.jmod")

        configuration("proguard-rules.pro")
        
        // Manual rules for safety
        dontwarn("**")
        ignorewarnings()
        
        keep("public class com.sryel.bharatcore.BharatCore")
        keep("public class * implements org.bukkit.command.CommandExecutor")
        keep("public class * implements org.bukkit.command.TabCompleter")
        keep("public class * implements org.bukkit.event.Listener")
        
        // Keep all command handlers and their annotations
        keep("class com.sryel.bharatcore.commands.** { *; }")
        keep("class com.sryel.bharatcore.gui.** { *; }")
        keepattributes("RuntimeVisibleAnnotations,RuntimeVisibleParameterAnnotations,AnnotationDefault")
        
        // Keep PAPI expansion
        keep("public class com.sryel.bharatcore.hooks.PAPIExpansion")

        // Keep all relocated libraries completely
        keep("class com.sryel.bharatcore.lib.** { *; }")
        
        // Keep DB Drivers and connection pool
        keep("class org.postgresql.** { *; }")
        keep("class org.h2.** { *; }")
        keep("class com.zaxxer.hikari.** { *; }")

        dependsOn(shadowJarTask)
    }


    reobfJar {
        // Reobfuscate the obfuscated jar for Paper compatibility if needed
        inputJar.set(file("build/libs/${project.name}-${project.version}-obf.jar"))
    }
    
    compileJava {
        options.encoding = "UTF-8"
        options.release.set(21)
        options.compilerArgs.add("-parameters")
    }

    // Custom task to produce the production-named jar
    val productionJar by registering(Copy::class) {
        val shadowJarTask = named<com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar>("shadowJar").get()
        from(shadowJarTask.archiveFile)
        into("build/libs")
        rename { "BharatCore-Production.jar" }
        dependsOn(shadowJarTask)
    }

    assemble {
        dependsOn(productionJar)
    }
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            from(components["java"])
            groupId = "com.sryel"
            artifactId = "bharatcore"
            version = "5.0"
        }
    }
}
