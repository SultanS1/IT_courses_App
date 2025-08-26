import org.gradle.api.JavaVersion

/**
 * Configuration object containing various settings for the project.
 */
object Configs {

    const val compileSdk = 36

    val defaultConfig = DefaultConfig()
    val buildTypes = BuildTypes()
    val compileOptions = CompileOptions()
    val kotlinOptions = KotlinOptions()
    val buildFeatures = BuildFeatures()

    class DefaultConfig {
        val applicationId= "test.com.it_courses"
        val minSdk = 26
        val targetSdk = 36
        val testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        val consumerProguardFiles = "consumer-rules.pro"
        val versionCode = 1
        val versionName = "1.0"
    }

    class BuildTypes {
        val release = Release()

        class Release {
            val isMinifyEnabled = false
            val proguardFiles = ProguardFiles(
                androidOptimize = "proguard-android-optimize.txt",
                customRules = "proguard-rules.pro"
            )
        }
    }

    class ProguardFiles(val androidOptimize: String, val customRules: String)

    class CompileOptions {
        val sourceCompatibility = JavaVersion.VERSION_1_8
        val targetCompatibility = JavaVersion.VERSION_1_8
    }

    class KotlinOptions {
        val jvmTarget = "1.8"
    }

    class BuildFeatures {
        val viewBinding = true
    }
}
