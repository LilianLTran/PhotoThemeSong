plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)

}

android {
    namespace = "com.example.photothemesong"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.photothemesong"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildFeatures {
        compose = true
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom.v20240600))

    // Import Compose and Material3
    implementation(libs.androidx.compose.material3.material3)
    implementation(libs.androidx.activity.compose.v192)
    implementation(libs.ui)
    implementation(libs.ui.tooling.preview)
    implementation(libs.material.v1120)
    implementation(libs.androidx.navigation.compose)
    implementation(libs.image.labeling)
    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.kotlinx.coroutines.play.services)
    implementation(libs.coil.compose)
    implementation(libs.androidx.material.icons.extended)

    // Debugging tools
    debugImplementation(libs.ui.tooling)
    debugImplementation(libs.ui.test.manifest)
}