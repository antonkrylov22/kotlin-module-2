plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

val greetingScreen = providers.gradleProperty("greetingScreen").orElse("")

android {
    namespace = "ru.module2.practice"
    compileSdk = 35

    defaultConfig {
        applicationId = "ru.module2.practice"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
        val entryPage = when (greetingScreen.get()) {
            "name" -> "HELLO_NAME"
            "null" -> "HELLO_NULL"
            "" -> ""
            else -> error("greetingScreen must be name or null")
        }
        buildConfigField("String", "GREETING_SCREEN", "\"$entryPage\"")
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

kotlin { compilerOptions { jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17) } }

dependencies {
    val composeBom = platform("androidx.compose:compose-bom:2024.10.01")
    implementation(composeBom)
    androidTestImplementation(composeBom)

    implementation("androidx.activity:activity-compose:1.9.3")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.ui:ui-tooling-preview")
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
    androidTestImplementation("androidx.test.ext:junit:1.2.1")
    androidTestImplementation("androidx.test:runner:1.6.2")
}
