// Estas restricciones actualizan bibliotecas de los complementos de compilación.
// Solo intervienen si el complemento ya solicita el módulo.
buildscript {
    dependencies {
        constraints {
            add("classpath", "com.google.errorprone:error_prone_annotations:2.54.0")
            add("classpath", "com.google.guava:guava:33.8.0-jre")
            add("classpath", "org.apache.commons:commons-lang3:3.22.0")
            add("classpath", "org.bitbucket.b_c:jose4j:0.9.7")
            add("classpath", "org.bouncycastle:bcpkix-jdk18on:1.87")
            add("classpath", "org.checkerframework:checker-qual:4.5.0")
            add("classpath", "org.jdom:jdom2:2.0.6.1")
        }
    }
}

plugins {
    id("com.android.application") version "9.5.3" apply false
    id("org.jetbrains.kotlin.plugin.compose") version "2.5.0" apply false
}
