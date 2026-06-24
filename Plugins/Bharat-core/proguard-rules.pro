# Standard ProGuard rules for Bukkit/Paper plugins
-allowaccessmodification
-repackageclasses 'com.sryel.bharatcore.obf'
-optimizationpasses 5
# Ignore all warnings from libraries to allow build to succeed despite missing superclasses
-dontwarn **
-ignorewarnings

# Ignore warnings from common libraries
-dontwarn it.unimi.dsi.fastutil.**
-dontwarn com.github.benmanes.caffeine.**
-dontwarn com.zaxxer.hikari.**
-dontwarn org.postgresql.**
-dontwarn org.h2.**

-keep class org.geysermc.** { *; }
-dontwarn org.geysermc.**
