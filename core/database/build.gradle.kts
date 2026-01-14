plugins {
    id("com.android.library")
    alias(libs.plugins.kotlin.android)

    // Hilt Android
    alias(libs.plugins.hilt.android)
    alias(libs.plugins.kapt)

    // Room KSP plugin
    id("androidx.room")
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.tc.database"
    compileSdk = 36

    defaultConfig {
        minSdk = 27
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = "11"
    }
}

room {
    schemaDirectory("$projectDir/schemas")
}

dependencies {
    // Depend on users module so we can reference PostEntity/PostDao
    implementation(project(":users"))

    // Hilt Android
    implementation(libs.hilt.android)
    kapt(libs.kapt.hilt.compiler)

    // Room (Android)
    implementation("androidx.room:room-runtime:2.8.4")
    implementation("androidx.room:room-ktx:2.8.4")
    ksp("androidx.room:room-compiler:2.8.4")
}
