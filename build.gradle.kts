import org.springframework.boot.gradle.plugin.SpringBootPlugin
import org.gradle.api.plugins.JavaPlugin
import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.api.tasks.compile.JavaCompile
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile
import org.jetbrains.kotlin.gradle.tasks.KotlinJvmCompile

plugins {
    alias(libs.plugins.spring.boot) apply false
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.kotlin.plugin.spring) apply false
    alias(libs.plugins.jte) apply false
}

allprojects {
    group = "com.ihletada"
    version = "0.0.1"

    repositories {
        mavenCentral()
    }
}

subprojects {
    plugins.withType<JavaPlugin> {
        extensions.configure<JavaPluginExtension>("java") {
            sourceCompatibility = JavaVersion.VERSION_25
            targetCompatibility = JavaVersion.VERSION_25
        }
        dependencies {
            add("implementation", platform(SpringBootPlugin.BOM_COORDINATES))
            add("runtimeOnly", platform(SpringBootPlugin.BOM_COORDINATES))
            add("testImplementation", platform(SpringBootPlugin.BOM_COORDINATES))
        }
    }

    tasks.withType<KotlinJvmCompile>().configureEach {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_25)
            freeCompilerArgs.add("-Xjdk-release=25")
        }
    }

    tasks.withType<KotlinCompile>().configureEach {
        compilerOptions.freeCompilerArgs.add("-Xannotation-default-target=param-property")
    }

    tasks.withType<JavaCompile>().configureEach {
        options.compilerArgs.add("--enable-preview")
    }
//
//    tasks.withType<JavaExec>().configureEach {
//        jvmArgs(
//            "--enable-preview",
//            "-XX:+UseCompactObjectHeaders",
//            "--enable-final-field-mutation=ALL-UNNAMED",
//        )
//    }
}
