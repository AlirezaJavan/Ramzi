plugins {
    id("ramzi.android.library")
    id("ramzi.hilt")
}

android {
    namespace = "com.javan.ramzi.core.domain"
}

dependencies {
    implementation(project(":core:common"))
    implementation(project(":core:data"))

    testImplementation(libs.junit)
    testImplementation(libs.mockk)
    testImplementation(libs.kotlinx.coroutines.test)
}
