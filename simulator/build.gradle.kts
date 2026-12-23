plugins {
    alias(libs.plugins.kotlin.jvm)
    application
}

repositories {
    mavenCentral()
}

// Build with the installed JDK 27, but emit Java 21 bytecode: Kotlin 2.4 cannot target 27 yet.
java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(27)
    }
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21
    }
}

application {
    mainClass = "proxipia.sim.MainKt"
}
