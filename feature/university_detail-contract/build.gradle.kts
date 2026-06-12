plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "com.modular_mvi_university.feature.university_detail.contract"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        minSdk = 24
    }
}

dependencies {
    implementation(project(":core:model"))
}
