plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "id.personal.youtubelite"
    compileSdk = 35

    defaultConfig {
        applicationId = "id.personal.youtubelite"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}
