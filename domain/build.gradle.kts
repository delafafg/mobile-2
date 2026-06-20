plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "ru.mirea.nefimov.securitymonitor.domain"
    compileSdk = 34

    defaultConfig {
        minSdk = 26
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    api(libs.lifecycle.livedata)
}