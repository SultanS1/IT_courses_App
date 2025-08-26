plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.jetbrains.kotlin.android)
}

android {
    namespace = "test.com.it_courses"
    compileSdk = Configs.compileSdk

    defaultConfig {
        applicationId = Configs.defaultConfig.applicationId
        minSdk = Configs.defaultConfig.minSdk
        targetSdk = Configs.defaultConfig.targetSdk
        versionCode = Configs.defaultConfig.versionCode
        versionName = Configs.defaultConfig.versionName

        testInstrumentationRunner = Configs.defaultConfig.testInstrumentationRunner
    }

    buildTypes {
        release {
            isMinifyEnabled = Configs.buildTypes.release.isMinifyEnabled
            proguardFiles(
                file(Configs.buildTypes.release.proguardFiles.androidOptimize),
                file(Configs.buildTypes.release.proguardFiles.customRules)
            )
        }
    }
    compileOptions {
        sourceCompatibility = Configs.compileOptions.sourceCompatibility
        targetCompatibility = Configs.compileOptions.targetCompatibility
    }

    kotlinOptions {
        jvmTarget = Configs.kotlinOptions.jvmTarget
    }

    buildFeatures {
        viewBinding = Configs.buildFeatures.viewBinding
    }
}

dependencies {
    implementation(project(":common"))
    implementation(project(":core"))

    implementation(project(":presentation:presentation-auth"))
    implementation(project(":presentation:presentation-main"))
    implementation(project(":presentation:presentation-onboarding"))

    implementation(project(":data:data-main"))
}