package com.javan.ramzi.convention

import com.javan.ramzi.buildlogic.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

class AndroidFeatureImplConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("ramzi.android.library")
            pluginManager.apply("ramzi.android.library.compose")
            pluginManager.apply("ramzi.hilt")

            dependencies {
                "implementation"(libs.findLibrary("hilt-navigation-compose").get())
                "implementation"(libs.findLibrary("androidx-lifecycle-runtime-ktx").get())
                "implementation"(libs.findLibrary("androidx-lifecycle-viewmodel-compose").get())
            }
        }
    }
}
