plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.example.thermobubble"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.thermobubble"
        minSdk = 23
        targetSdk = 33
        versionCode = 1
        versionName = "1.0"
    }
}
