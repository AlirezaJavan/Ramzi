plugins {
    id("ramzi.android.library")
    id("ramzi.hilt")
}

android {
    namespace = "com.javan.ramzi.core.notifications"
}

dependencies {
    implementation(project(":core:common"))
    implementation(libs.androidx.work.runtime.ktx)
}
