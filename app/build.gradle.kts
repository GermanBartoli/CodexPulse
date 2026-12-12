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
        versionCode = 24
        versionName = "0.9.4"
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
    compileOptions { sourceCompatibility = JavaVersion.VERSION_27; targetCompatibility = JavaVersion.VERSION_27 }
    testOptions { unitTests.isReturnDefaultValues = true }
}
kotlin { compilerOptions { jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.fromTarget("27")) } }
dependencies {
    // Las restricciones solo actualizan módulos presentes en la aplicación o sus pruebas.
    constraints {
        androidTestImplementation("org.hamcrest:hamcrest-library:3.0")
        implementation("androidx.annotation:annotation-experimental:1.6.0")
        implementation("androidx.annotation:annotation:1.11.0")
        implementation("androidx.autofill:autofill:1.3.0")
        implementation("androidx.collection:collection:1.7.0")
        implementation("androidx.concurrent:concurrent-futures:1.3.0")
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
        implementation("org.jetbrains.kotlinx:kotlinx-serialization-core:1.13.0")
        implementation("org.jspecify:jspecify:1.0.1")
    }
    implementation(platform("androidx.compose:compose-bom:2026.12.00"))
    implementation("androidx.activity:activity-compose:1.13.0")
    implementation("androidx.compose.material3:material3")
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

// Las restricciones participan en la resolución sin incorporar módulos nuevos.
// Una versión superior solicitada por una futura herramienta puede prevalecer.
val versionesVerificadas = configurations.create("versionesVerificadas") {
    isCanBeResolved = false
    isCanBeConsumed = false
}
configurations.configureEach {
    if (name in setOf("implementation", "testImplementation", "androidTestImplementation", "androidLintTool", "unified-test-platform-gradle-work-action", "kotlinBuildToolsApiClasspath", "kotlinCompilerClasspath", "kotlinCompilerPluginClasspath", "composeMappingProducerClasspath")) extendsFrom(versionesVerificadas)
}
dependencies.constraints {
    add(versionesVerificadas.name, "androidx.core:core-ktx:1.19.1")
    add(versionesVerificadas.name, "com.google.code.gson:gson:2.15.0")
    add(versionesVerificadas.name, "com.google.errorprone:error_prone_annotations:2.53.0")
    add(versionesVerificadas.name, "com.google.guava:guava:33.8.0-jre")
    add(versionesVerificadas.name, "com.google.jimfs:jimfs:1.3.2")
    add(versionesVerificadas.name, "com.google.protobuf:protobuf-java:4.37.0")
    add(versionesVerificadas.name, "com.squareup.okio:okio:3.18.2")
    add(versionesVerificadas.name, "com.sun.istack:istack-commons-runtime:4.2.1")
    add(versionesVerificadas.name, "commons-codec:commons-codec:1.23.0")
    add(versionesVerificadas.name, "commons-io:commons-io:2.22.0")
    add(versionesVerificadas.name, "commons-logging:commons-logging:1.4.0")
    add(versionesVerificadas.name, "jakarta.xml.bind:jakarta.xml.bind-api:4.0.6")
    add(versionesVerificadas.name, "net.java.dev.jna:jna-platform:5.19.1")
    add(versionesVerificadas.name, "org.apache.commons:commons-compress:1.28.0")
    add(versionesVerificadas.name, "org.apache.commons:commons-lang3:3.22.0")
    add(versionesVerificadas.name, "org.apache.groovy:groovy:6.0.1")
    add(versionesVerificadas.name, "org.apache.httpcomponents:httpmime:4.5.14")
    add(versionesVerificadas.name, "org.bouncycastle:bcpkix-jdk18on:1.87")
    add(versionesVerificadas.name, "org.glassfish.jaxb:jaxb-runtime:4.0.10")
    add(versionesVerificadas.name, "org.glassfish.jaxb:txw2:4.0.10")
    add(versionesVerificadas.name, "org.hamcrest:hamcrest-core:3.0")
    add(versionesVerificadas.name, "org.jetbrains.kotlin:kotlin-reflect:2.5.0")
    add(versionesVerificadas.name, "org.jetbrains.kotlin:kotlin-stdlib:2.5.0")
    add(versionesVerificadas.name, "org.jetbrains.kotlin:kotlin-stdlib-jdk8:2.5.0")
    add(versionesVerificadas.name, "org.jetbrains.kotlinx:atomicfu:0.33.0")
    add(versionesVerificadas.name, "org.jetbrains.kotlinx:kotlinx-coroutines-core-jvm:1.11.0")
    add(versionesVerificadas.name, "org.jetbrains:annotations:26.1.0")
    add(versionesVerificadas.name, "org.junit.platform:junit-platform-engine:6.1.3")
    add(versionesVerificadas.name, "org.ow2.asm:asm-analysis:9.11.1")
    add(versionesVerificadas.name, "org.ow2.asm:asm-commons:9.11.1")
    add(versionesVerificadas.name, "org.ow2.asm:asm-tree:9.11.1")
}
