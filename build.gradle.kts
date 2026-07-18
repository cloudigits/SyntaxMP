plugins {
    alias(libs.plugins.kotlinMultiplatform) apply false
    alias(libs.plugins.androidMultiplatformLibrary) apply false
    alias(libs.plugins.composeMultiplatform) apply false
    alias(libs.plugins.composeCompiler) apply false
    alias(libs.plugins.vanniktechMavenPublish) apply false
}

allprojects {
    group = "com.gallatinapps.syntaxmp"
    version = providers.gradleProperty("syntaxmp.version").getOrElse("0.3.0-js1")

    plugins.withId("maven-publish") {
        extensions.configure<PublishingExtension> {
            repositories {
                maven(rootProject.layout.buildDirectory.dir("mvn-repo")) {
                    name = "localRepo"
                }
            }
        }
    }

    tasks.withType<Sign>().configureEach {
        enabled = false
    }
}
