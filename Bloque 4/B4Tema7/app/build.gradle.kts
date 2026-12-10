plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "edu.carrascojavier.b4_tema7"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "edu.carrascojavier.b4_tema7"
        minSdk = 29
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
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
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)

    // Material Icons Extended
    implementation("androidx.compose.material:material-icons-extended")

    // CameraX — vista previa, captura de imagen y grabación de vídeo
    implementation(libs.androidx.camera.core)
    implementation(libs.androidx.camera.camera2)     // implementación sobre Camera2
    implementation(libs.androidx.camera.lifecycle)   // vinculación con el Lifecycle
    implementation(libs.androidx.camera.view)        // PreviewView
    implementation(libs.androidx.camera.video)       // VideoCapture (sección 9)

    // Media3 — reproducción de vídeo
    implementation(libs.androidx.media3.exoplayer)
    implementation(libs.androidx.media3.ui)          // PlayerView
}