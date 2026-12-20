import org.gradle.api.publish.maven.MavenPublication
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    `maven-publish`
}

group = "es.fwirtz"
version = "1.0.0"

kotlin {
    explicitApi()

    jvm()
    android {
        namespace = "es.fwirtz.componente"
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        minSdk = libs.versions.android.minSdk.get().toInt()
        compilerOptions {
            jvmTarget = JvmTarget.JVM_11
        }
    }

    sourceSets.commonMain.dependencies {
        implementation(libs.compose.runtime)
        implementation(libs.compose.foundation)
        implementation(libs.compose.material3)
        implementation(libs.compose.uiToolingPreview)
    }
}

publishing {
    // GitHub Packages no acepta mayúsculas en el nombre del artefacto
    // (https://docs.github.com/packages/working-with-a-github-packages-registry/working-with-the-apache-maven-registry):
    // "If you use uppercase letters in the artifact name, you'll get a 422
    // Unprocessable Entity response". Se publican las coordenadas en
    // minúsculas: es.fwirtz:avatarcamarero:1.0.0
    publications.withType<MavenPublication>().configureEach {
        artifactId = artifactId.lowercase()
    }
    repositories {
        maven {
            name = "GitHubPackages"
            url = uri("https://maven.pkg.github.com/nombox/AvatarCamarero-NodoVisual")
            credentials {
                username = providers.gradleProperty("gpr.user").orNull
                password = providers.gradleProperty("gpr.key").orNull
            }
        }
    }
}
