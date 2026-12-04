plugins {
    id("com.android.application")
}

android {
    namespace = "com.example.rejestracja"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.rejestracja"
        minSdk = 23
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }
}

dependencies {
    implementation(platform("org.jetbrains.kotlin:kotlin-bom:1.8.22"))
    implementation("androidx.appcompat:appcompat:1.7.0")
}
