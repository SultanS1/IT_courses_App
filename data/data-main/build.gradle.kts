plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.jetbrains.kotlin.android)
    kotlin("kapt")
}

android {
    namespace = "test.com.data"
    compileSdk = Configs.compileSdk

    defaultConfig {
        minSdk = Configs.defaultConfig.minSdk
        testInstrumentationRunner = Configs.defaultConfig.testInstrumentationRunner
        consumerProguardFiles(file(Configs.defaultConfig.consumerProguardFiles))
    }

    compileOptions {
        sourceCompatibility = Configs.compileOptions.sourceCompatibility
        targetCompatibility = Configs.compileOptions.targetCompatibility
    }
    kotlinOptions {
        jvmTarget = Configs.kotlinOptions.jvmTarget
    }
}


dependencies {
    implementation(project(":domain:domain-main"))
    implementation(project(":common"))
    kapt(libs.androidx.room.compiler)
}