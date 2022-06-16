import java.util.Properties

plugins {
    id("ramzi.android.application")
    id("ramzi.hilt")
}

// Release signing values come from environment variables in CI (see .github/workflows/release.yml).
// For local release builds, put the same keys in a git-ignored local.properties instead.
val localProperties =
    Properties().apply {
        val localPropertiesFile = rootProject.file("local.properties")
        if (localPropertiesFile.exists()) {
            localPropertiesFile.inputStream().use { load(it) }
        }
    }

fun releaseProp(name: String): String? = System.getenv(name) ?: localProperties.getProperty(name)

android {
    namespace = "com.javan.ramzi"

    defaultConfig {
        applicationId = "com.javan.ramzi"
        versionCode = 7
        versionName = "2.0.1"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    val releaseStoreFile = releaseProp("RELEASE_STORE_FILE")
    val releaseStorePassword = releaseProp("RELEASE_STORE_PASSWORD")
    val releaseKeyAlias = releaseProp("RELEASE_KEY_ALIAS")
    val releaseKeyPassword = releaseProp("RELEASE_KEY_PASSWORD")

    if (!releaseStoreFile.isNullOrBlank() &&
        !releaseStorePassword.isNullOrBlank() &&
        !releaseKeyAlias.isNullOrBlank() &&
        !releaseKeyPassword.isNullOrBlank()
    ) {
        signingConfigs {
            create("release") {
                storeFile = file(releaseStoreFile)
                storePassword = releaseStorePassword
                keyAlias = releaseKeyAlias
                keyPassword = releaseKeyPassword
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            signingConfigs.findByName("release")?.let { signingConfig = it }
        }
    }
}

dependencies {
    implementation(project(":core:common"))
    implementation(project(":core:data"))
    implementation(project(":core:domain"))
    implementation(project(":core:notifications"))
    implementation(project(":feature:home"))

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)

    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.navigation.compose)

    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.androidx.work.runtime.ktx)

    implementation(libs.acra.core)
    implementation(libs.acra.mail)
}
