group = "com.ihletada"
version = "0.0.1-SNAPSHOT"

plugins {
    alias(libs.plugins.spring.boot)
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.plugin.spring)
    alias(libs.plugins.jte)
}


configurations {
    developmentOnly
    compileOnly {
        extendsFrom(developmentOnly.get())
        extendsFrom(configurations.annotationProcessor.get())
    }
}

tasks.named<org.springframework.boot.gradle.tasks.run.BootRun>("bootRun") {
    sourceResources(sourceSets["main"])
}

dependencies {
    developmentOnly(platform(org.springframework.boot.gradle.plugin.SpringBootPlugin.BOM_COORDINATES))

    implementation(libs.spring.boot.starter.webmvc)
    implementation(libs.jte.spring.boot.starter)
    implementation(libs.spring.boot.starter.security)
    implementation(libs.spring.boot.starter.session.jdbc)
    implementation(libs.spring.boot.starter.security.oauth2.client)
    implementation(libs.spring.security.oauth2.jose)
    implementation(libs.spring.boot.starter.flyway)
    implementation(libs.flyway.database.postgresql)
    implementation(libs.jackson.module.kotlin)
    implementation(libs.kotlin.reflect)
    implementation(libs.google.api.client)
    implementation(libs.google.http.client.gson)

    implementation(project(":user"))

    developmentOnly(libs.spring.boot.devtools)

    runtimeOnly(libs.postgresql)
    testImplementation(libs.spring.boot.starter.test)
}

jte {
    generate()
}

tasks.processResources {
    from("src/main/jte") {
        into("jte")
    }
}