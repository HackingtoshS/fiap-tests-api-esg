plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")

    // <<< CORREÇÃO AQUI: Apenas aplicamos o plugin, SEM a versão.
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.cristiano.aplicacaosolidaria"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.cristiano.aplicacaosolidaria"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildFeatures {
        // Habilita o Jetpack Compose
        compose = true
    }

    // O bloco "composeOptions" foi removido corretamente.

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {

    // Dependências já existentes...
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")
    // ...

    val composeBom = platform("androidx.compose:compose-bom:2024.05.00")
    implementation(composeBom)
    androidTestImplementation(composeBom)

    // Material Design 3
    implementation("androidx.compose.material3:material3")

    // Integração com Activity
    implementation("androidx.activity:activity-compose:1.9.0")

    // Ferramentas de UI (Previews, etc.)
    implementation("androidx.compose.ui:ui-tooling-preview")
    debugImplementation("androidx.compose.ui:ui-tooling")

    // UI (Básico)
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")

    // Biblioteca de ícones estendidos do Material Design
    implementation("androidx.compose.material:material-icons-extended")

    implementation("androidx.navigation:navigation-compose:2.7.7")
}