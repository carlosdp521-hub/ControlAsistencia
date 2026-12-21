plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.controlasistencia"

    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.controlasistencia"
        minSdk = 24
        targetSdk = 37
        versionCode = 2
        versionName = "1.1.0"

        testInstrumentationRunner =
            "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    buildFeatures {
        compose = true
    }
}

dependencies {

    // ==========================================
    // JETPACK COMPOSE BOM
    // ==========================================

    implementation(
        platform(
            libs.androidx.compose.bom
        )
    )


    // ==========================================
    // ANDROID
    // ==========================================

    implementation(
        libs.androidx.core.ktx
    )

    implementation(
        libs.androidx.lifecycle.runtime.ktx
    )

    implementation(
        libs.androidx.activity.compose
    )


    // ==========================================
    // JETPACK COMPOSE
    // ==========================================

    implementation(
        libs.androidx.compose.ui
    )

    implementation(
        libs.androidx.compose.ui.graphics
    )

    implementation(
        libs.androidx.compose.ui.tooling.preview
    )


    // ==========================================
    // MATERIAL 3
    // ==========================================

    implementation(
        libs.androidx.compose.material3
    )


    // ==========================================
    // ICONOS DE MATERIAL
    // ==========================================

    implementation(
        "androidx.compose.material:material-icons-extended"
    )


    // ==========================================
    // PRUEBAS
    // ==========================================

    testImplementation(
        libs.junit
    )

    androidTestImplementation(
        platform(
            libs.androidx.compose.bom
        )
    )

    androidTestImplementation(
        libs.androidx.compose.ui.test.junit4
    )

    androidTestImplementation(
        libs.androidx.espresso.core
    )

    androidTestImplementation(
        libs.androidx.junit
    )


    // ==========================================
    // DEBUG
    // ==========================================

    debugImplementation(
        libs.androidx.compose.ui.test.manifest
    )

    debugImplementation(
        libs.androidx.compose.ui.tooling
    )
}