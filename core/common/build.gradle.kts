plugins {
    id("ramzi.android.library")
    id("ramzi.hilt")
}

android {
    namespace = "com.javan.ramzi.core.common"
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.kotlinx.coroutines.android)

    testImplementation(libs.junit)
}
