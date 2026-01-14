plugins {
    id("java-library")
    alias(libs.plugins.jetbrains.kotlin.jvm)

    // Hilt
    alias(libs.plugins.kapt)


}
java {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
}
kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_11
    }
}


dependencies {
    // Retrofit
    implementation(libs.retrofit)
    implementation(libs.retrofit.gson.converter)

    // OkHttp
    implementation(libs.okhttp)
    implementation(libs.okhttp.interceptor)

    // DI Hilt compiler only -> no runtime
    // Hilt annotations (no AndroidX deps)
    implementation(libs.hilt.core)
    kapt(libs.kapt.hilt.compiler)


}