plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android") version "2.1.0"
    id("com.google.devtools.ksp") version "2.1.0-1.0.29"
    id("org.jetbrains.kotlin.plugin.serialization") version "2.1.0"
    id("org.jetbrains.kotlin.plugin.compose") version "2.1.0"
}

android {
    namespace = "com.example.flavorvault"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.flavorvault"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildFeatures {
        compose = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {

    // 1. FORCE STABLE VERSIONS (Strictly API 34 & AGP 8.2.2 compatible)
    constraints {
        // Force core libraries to stop pulling in API 35/36 versions
        implementation("androidx.core:core-ktx:1.13.1")
        implementation("androidx.core:core:1.13.1")
        implementation("androidx.browser:browser:1.8.0")

        // Force Lifecycle to a stable version
        implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.4")
        implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.4")
        implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.4")

        // Force Compose UI components to stay at 1.7.x (1.9.0 requires API 35)
        implementation("androidx.compose.ui:ui:1.7.0")
        implementation("androidx.compose.ui:ui-graphics:1.7.0")
        implementation("androidx.compose.ui:ui-text:1.7.0")
        implementation("androidx.compose.runtime:runtime-saveable:1.7.0")
    }

    val paging_version = "3.3.5" // Use the latest stable version

    // Core Paging Library
    implementation("androidx.paging:paging-runtime-ktx:$paging_version")

    // Jetpack Compose Integration (Essential for your LandingScreen)
    implementation("androidx.paging:paging-compose:3.3.5")

    // Optional: Test dependencies
    testImplementation("androidx.paging:paging-common-ktx:$paging_version")

    // 2. ANDROID CORE & UI
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.activity:activity-compose:1.9.1")
    implementation(platform("androidx.compose:compose-bom:2024.08.00")) // Updated BOM for stability
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3")
    implementation("com.google.android.material:material:1.12.0")

    // 3. NAVIGATION & VIEWMODEL
    implementation("androidx.navigation:navigation-compose:2.7.7")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.4")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.4")

    // 4. RETROFIT & GSON
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")

    implementation("androidx.compose.material:material-icons-extended:1.7.6")

    // 5. COIL
    implementation("io.coil-kt:coil-compose:2.6.0")

    // 6. SUPABASE (Fixed stable version for your SDK)
    implementation(platform("io.github.jan-tennert.supabase:bom:3.0.2"))
    implementation("io.github.jan-tennert.supabase:postgrest-kt")
    implementation("io.github.jan-tennert.supabase:auth-kt")
    implementation("io.github.jan-tennert.supabase:realtime-kt")

    // 7. KTOR
    val ktor_version = "3.0.1"
    implementation("io.ktor:ktor-client-android:$ktor_version")
    implementation("io.ktor:ktor-client-content-negotiation:$ktor_version")
    implementation("io.ktor:ktor-serialization-kotlinx-json:$ktor_version")

    // 8. ROOM
    val room_version = "2.6.1"
    implementation("androidx.room:room-runtime:$room_version")
    ksp("androidx.room:room-compiler:$room_version")
    implementation("androidx.room:room-ktx:$room_version")
}

configurations.all {
    resolutionStrategy {
        force("androidx.browser:browser:1.8.0")
    }
}