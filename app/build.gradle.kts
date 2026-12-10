plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
}
android {
    namespace = "com.germanbartoli.codexpulse"
    compileSdk { version = release(37) { minorApiLevel = 2 } }
    buildToolsVersion = "37.0.0"
    defaultConfig {
        applicationId = "com.germanbartoli.codexpulse"
        minSdk = 31
        targetSdk = 36
        versionCode = 15
        versionName = "0.8.4"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    signingConfigs {
        create("publicacion") {
            val ruta = System.getenv("PULSE_KEYSTORE")
            if (ruta != null) {
                storeFile = file(ruta)
                storePassword = System.getenv("PULSE_STORE_PASSWORD")
                keyAlias = "codexpulse"
                keyPassword = System.getenv("PULSE_STORE_PASSWORD")
            }
        }
    }
    buildTypes {
        debug { if (System.getenv("PULSE_KEYSTORE") != null) signingConfig = signingConfigs.getByName("publicacion") }
        release {
            isMinifyEnabled = false
            signingConfig = signingConfigs.getByName("publicacion")
        }
    }
    buildFeatures { compose = true }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    testOptions { unitTests.isReturnDefaultValues = true }
}
kotlin { compilerOptions { jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17) } }
dependencies {
    // Las restricciones actualizan únicamente módulos que ya necesita la aplicación o su prueba.
    constraints {
        androidTestImplementation("com.google.errorprone:error_prone_annotations:2.53.0")
        androidTestImplementation("org.hamcrest:hamcrest-library:3.0")
        implementation("androidx.annotation:annotation-experimental:1.6.0")
        implementation("androidx.annotation:annotation:1.11.0")
        implementation("androidx.autofill:autofill:1.3.0")
        implementation("androidx.collection:collection:1.7.0")
        implementation("androidx.concurrent:concurrent-futures:1.3.0")
        implementation("androidx.core:core:1.19.1")
        implementation("androidx.customview:customview-poolingcontainer:1.1.0")
        implementation("androidx.datastore:datastore-core:1.3.0")
        implementation("androidx.graphics:graphics-shapes:1.1.0")
        implementation("androidx.lifecycle:lifecycle-common:2.11.1")
        implementation("androidx.navigationevent:navigationevent:1.2.0")
        implementation("androidx.profileinstaller:profileinstaller:1.4.1")
        implementation("androidx.room:room-runtime:2.8.5")
        implementation("androidx.sqlite:sqlite:2.7.1")
        implementation("androidx.startup:startup-runtime:1.2.0")
        implementation("androidx.tracing:tracing:2.0.5")
        implementation("androidx.versionedparcelable:versionedparcelable:1.2.1")
        implementation("androidx.window:window:1.5.1")
        implementation("org.jetbrains:annotations:26.1.0")
        implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0")
        implementation("org.jetbrains.kotlinx:kotlinx-serialization-core:1.13.0")
        implementation("org.jspecify:jspecify:1.0.1")
    }
    implementation(platform("androidx.compose:compose-bom:2026.12.00"))
    implementation("androidx.activity:activity-compose:1.13.0")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.ui:ui-tooling-preview")
    debugImplementation("androidx.compose.ui:ui-tooling")
    implementation("androidx.glance:glance-appwidget:1.2.0")
    implementation("androidx.glance:glance-material3:1.2.0")
    implementation("androidx.work:work-runtime-ktx:2.12.0")
    androidTestImplementation("androidx.test.ext:junit:1.3.0")
    androidTestImplementation("androidx.test:runner:1.7.0")
    androidTestImplementation(platform("androidx.compose:compose-bom:2026.12.00"))
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
    testImplementation("junit:junit:4.13.2")
    testImplementation("org.json:json:20260814")
}
