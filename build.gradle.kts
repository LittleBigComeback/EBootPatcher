plugins {
    java
    application
    id("com.gradleup.shadow") version "9.4.0"
}

val group = "net.littlebigcomeback"
val version = "1.0-SNAPSHOT"


repositories {
    mavenCentral()
    maven { url = uri("https://jitpack.io") }
}

dependencies {
    implementation("com.formdev:flatlaf:3.7.1")
    implementation("commons-io:commons-io:2.21.0")
    implementation("org.apache.commons:commons-lang3:3.20.0")
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}

tasks.shadowJar {
    archiveBaseName.set("EBootPatcher")
    archiveVersion.set(version)
    destinationDirectory.set(layout.buildDirectory.dir("builtJars"))
}

application {
    mainClass = "net.littlebigcomeback.Patcher"
}

tasks.test {
    failOnNoDiscoveredTests = false
}