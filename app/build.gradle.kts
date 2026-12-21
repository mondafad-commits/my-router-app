plugins {
    id("com.android.application")
}

android {
    namespace = "com.myr o uter.app".replace(" ", "")
    compileSdk = 35

    defaultConfig {
        applicationId = "com.myrouter.app"
        minSdk = 23
        targetSdk = 28
        versionCode = 1
        versionName = "1.0"
    }
}
