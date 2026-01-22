plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.gms.google-services") // Google Services plugin
}

android {
    namespace = "com.example.tcim_theapp"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.tcim_theapp"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    // ... other android configurations
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"  // Must match Java version
    }
}

dependencies {
    // Firebase BoM (Bill of Materials)
    implementation(platform("com.google.firebase:firebase-bom:32.5.0"))

    // Firebase dependencies
    implementation("com.google.firebase:firebase-auth")
    implementation("com.google.firebase:firebase-analytics")

    // Other standard dependencies
    implementation(libs.androidx.core.ktx.v1120)
    implementation(libs.androidx.appcompat.v161)
    implementation(libs.material)
    implementation(libs.androidx.ui.graphics.android)
    implementation(libs.androidx.material3.android)
    implementation(libs.androidx.foundation.android)
    implementation(libs.androidx.runtime.android)
    implementation (libs.glide)
    implementation (libs.androidx.drawerlayout)
    implementation (libs.xcom.material)
    implementation (libs.androidx.navigation.fragment)
    implementation (libs.androidx.navigation.ui)

    implementation (libs.material.v170)
// Core ExoPlayer library
    implementation (libs.google.exoplayer)

// UI components (PlayerView, PlaybackControlView, etc.)
    implementation (libs.exoplayer.ui)
    implementation (libs.firebase.auth.vxxxx)
    implementation (libs.firebase.firestore)
    implementation ("androidx.cardview:cardview:1.0.0")








    // ... other dependencies
}