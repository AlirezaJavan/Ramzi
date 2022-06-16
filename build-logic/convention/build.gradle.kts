import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    `kotlin-dsl`
}

group = "com.javan.ramzi.buildlogic"

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_17
    }
}

dependencies {
    implementation(libs.android.gradlePlugin)
    implementation(libs.kotlin.gradlePlugin)
    implementation(libs.compose.compiler.gradlePlugin)
    implementation(libs.ksp.gradlePlugin)
}

gradlePlugin {
    plugins {
        register("androidApplication") {
            id = "ramzi.android.application"
            implementationClass = "com.javan.ramzi.convention.AndroidApplicationConventionPlugin"
        }
        register("androidLibrary") {
            id = "ramzi.android.library"
            implementationClass = "com.javan.ramzi.convention.AndroidLibraryConventionPlugin"
        }
        register("androidLibraryCompose") {
            id = "ramzi.android.library.compose"
            implementationClass = "com.javan.ramzi.convention.AndroidLibraryComposeConventionPlugin"
        }
        register("androidFeatureImpl") {
            id = "ramzi.android.feature.impl"
            implementationClass = "com.javan.ramzi.convention.AndroidFeatureImplConventionPlugin"
        }
        register("hilt") {
            id = "ramzi.hilt"
            implementationClass = "com.javan.ramzi.convention.HiltConventionPlugin"
        }
    }
}
