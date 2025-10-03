import org.gradle.kotlin.dsl.implementation
import org.gradle.plugins.ide.idea.model.IdeaModel
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {

    id("idea")
    kotlin("jvm") version "2.2.20"

}

repositories {
    gradlePluginPortal()
    mavenCentral()
    flatDir {
        dirs("libs")
    }
}

configure<IdeaModel> {
    module {
        inheritOutputDirs = true
    }
}

kotlin {
    jvmToolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
        vendor.set(JvmVendorSpec.ADOPTIUM)
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}

tasks.withType<JavaCompile> {
    sourceCompatibility = JavaVersion.VERSION_24.toString()
    targetCompatibility = JavaVersion.VERSION_24.toString()
}

tasks.withType<KotlinCompile> {
    compilerOptions {
        freeCompilerArgs = listOf("-Xjsr305=strict", "-Xannotation-default-target=param-property")
        jvmTarget = JvmTarget.JVM_24
        javaParameters = true
    }
}

dependencies {

    implementation(files("libs/simplejavable-v0.10.3.jar"))

    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}