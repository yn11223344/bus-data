plugins { id("com.android.application") }

android {
    namespace = "com.yn.busapp"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.yn.busapp"
        minSdk = 23
        targetSdk = 34
        versionCode = 2
        versionName = "1.1"
    }
    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
