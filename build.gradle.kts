plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.hilt) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.ktlint)
}

subprojects {
    apply(plugin = "org.jlleitschuh.gradle.ktlint")

    configurations.all {
        resolutionStrategy {
            force("org.jetbrains.kotlin:kotlin-metadata-jvm:2.4.0")
            dependencySubstitution {
                substitute(module("androidx.savedstate:savedstate-ktx"))
                    .using(module("androidx.savedstate:savedstate:1.5.0"))
                    .because("savedstate-ktx was merged into savedstate in 1.3.0+")
            }
        }
    }
}
