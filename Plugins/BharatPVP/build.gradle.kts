plugins {
    java
    id("io.papermc.paperweight.userdev") version "1.7.1"
    id("com.gradleup.shadow") version "8.3.5"





}

group = "net.bharatmc.pvp"
version = "1.0.0-SNAPSHOT"

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
    maven("https://repo.triumphteam.dev/repository/maven-releases/")
    maven("https://repo.codemc.io/repository/maven-public/")
    maven("https://repo.extendedclip.com/content/repositories/placeholderapi/")
    maven("https://repo.glaremasters.me/repository/concuncan/")
    maven("https://jitpack.io")
}

dependencies {
    paperweight.paperDevBundle("1.21.1-R0.1-SNAPSHOT")
    
    // Database & Fast Pooling (Player Profiles, Elo, Match History)
    implementation("com.zaxxer:HikariCP:5.1.0")
    implementation("org.postgresql:postgresql:42.7.3")

    // Async Redis (Matchmaking Pub/Sub, Cross-Server Routing)
    implementation("io.lettuce:lettuce-core:6.3.2.RELEASE")

    // Async Caching (In-match memory to avoid DB lookups)
    implementation("com.github.ben-manes.caffeine:caffeine:3.1.8")

    // Command Framework (Upgraded to v4 for Paper 1.21+ compatibility)
    implementation("io.github.revxrsal:lamp.common:4.0.0-beta.23")
    implementation("io.github.revxrsal:lamp.bukkit:4.0.0-beta.23")



    // Lightweight Scoreboards (Upgraded for 1.21 support)
    implementation("fr.mrmicky:fastboard:2.1.5")

    // GUI/Inventory Framework (Anti-dupe, Lightweight)
    implementation("dev.triumphteam:triumph-gui:3.1.10")





    // Dependencies for expansion and world management
    compileOnly("me.clip:placeholderapi:2.11.6")
    compileOnly("com.grinderwolf:slimeworldmanager-api:2.2.1")
    compileOnly("net.luckperms:api:5.4")
}

java {
    toolchain.languageVersion = JavaLanguageVersion.of(21)
}

tasks.shadowJar {
    relocate("com.zaxxer.hikari", "net.bharatmc.pvp.libs.hikari")
    relocate("org.postgresql", "net.bharatmc.pvp.libs.postgresql")
    relocate("io.lettuce", "net.bharatmc.pvp.libs.lettuce")
    relocate("com.github.benmanes.caffeine", "net.bharatmc.pvp.libs.caffeine")
    relocate("io.github.revxrsal.lamp", "net.bharatmc.pvp.libs.lamp")
    relocate("net.kyori.adventure.platform", "net.bharatmc.pvp.libs.adventure.platform")
    // relocate("fr.mrmicky.fastboard", "net.bharatmc.pvp.libs.fastboard")

    // relocate("dev.triumphteam.gui", "net.bharatmc.pvp.libs.gui")






    archiveFileName.set("BharatPVP-Latest.jar")
}

tasks.build {
    dependsOn(tasks.shadowJar)
}
