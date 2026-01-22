// Top-level build.gradle.kts
buildscript {
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        classpath("com.android.tools.build:gradle:8.2.0") // Use latest stable version
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:1.9.20") // Match with your Kotlin version
        classpath("com.google.gms:google-services:4.4.0") // Google Services plugin
    }
}

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    // Remove compose plugin if not using Jetpack Compose
    id("com.google.gms.google-services") version "4.4.0" apply false
}

