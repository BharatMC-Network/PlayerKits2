plugins {
    java
}

group = "com.sryel"
version = "1.0.0"

repositories {
    mavenCentral()
    maven("https://hub.spigotmc.org/nexus/content/repositories/snapshots/") // Spigot
    maven("https://oss.sonatype.org/content/repositories/snapshots") // Sonatype
    maven("https://repo.extendedclip.com/content/repositories/placeholderapi/") // PlaceholderAPI
}

dependencies {
    compileOnly("org.spigotmc:spigot-api:1.20.4-R0.1-SNAPSHOT") // Assuming 1.20.4 based on modern trends, will adjust if needed
    compileOnly("me.clip:placeholderapi:2.11.5")
    compileOnly(fileTree(mapOf("dir" to "..", "include" to listOf("Bharat-core.jar", "BharatCore.jar"))))
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21)) // Updated to 21 to match BharatCore
    }
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}

tasks.register<Copy>("copyToPlugins") {
    doNotTrackState("Destination directory is too large/complex for state tracking")
    from(tasks.jar)
    into(file("..")) // Copy to Plugins folder
}

tasks.build {
    finalizedBy("copyToPlugins")
}
