import gg.ginco.hygradle.tasks.RunAllModsTask

plugins {
    id("gg.ginco.hygradle.workspace")
    kotlin("jvm") version "2.3.21" apply false
    id("com.google.devtools.ksp") version "2.3.6" apply false
}

hytaleWorkspace {
    serverVersion = "0.8.0-pre.8"
}

tasks.named<RunAllModsTask>("runAllMods") {
    pluginJars.from(fileTree("libs") {
        include("*.jar")
        include("*.zip")
    })
}