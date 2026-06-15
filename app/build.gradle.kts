plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    id("org.jetbrains.kotlin.plugin.serialization") version "1.9.24"
}

android {
    namespace = "org.izv.acm.mockapi"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "org.izv.acm.mockapi"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.volley)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
    // 1. Retrofit (Para el import retrofit2.Retrofit)
    implementation("com.squareup.retrofit2:retrofit:2.11.0")

    // 2. Kotlinx Serialization Converter (Para el import de jakewharton)
    // Nota: A partir de Retrofit 2.11.0, el convertidor ya viene integrado de forma oficial en Retrofit!
    // Puedes usar el oficial de Squareup en lugar del de Jake Wharton para evitar problemas:
    implementation("com.squareup.retrofit2:converter-kotlinx-serialization:2.11.0")

    // Si necesitas usar estrictamente la librería externa de Jake Wharton:
    // implementation("com.jakewharton.retrofit2:converter-kotlinx-serialization-converter:1.0.0")

    // 3. Kotlinx Serialization Json (Para kotlinx.serialization.json.Json)
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.3")

    // 4. OkHttp (Para okhttp3.MediaType.Companion.toMediaType)
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("io.coil-kt:coil-compose:2.6.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.2")
}