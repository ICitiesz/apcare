import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar.Companion.shadowJar

plugins {
    application
    alias(libs.plugins.gradle.shadow) apply true
}

application {
    applicationName = "APCare"
    version = "1.0.0"
    mainClass = "com.islandstudio.apcare.APCare"
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(libs.flatlaf)
    implementation(libs.flatlaf.extras)
    implementation(libs.jfreechart)
    implementation(libs.jcalandar)
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

sourceSets {
    main {
        java.srcDir("src/main/java")
        resources {
            srcDir("src/main/resources")
            exclude("**")
        }
    }
}

tasks.jar {
    dependsOn(tasks.shadowJar)

    manifest {
        attributes(
            "Main-Class" to application.mainClass,
            "Class-Path" to "libs/"
        )
    }
}

tasks.processResources {
    from("src/main/resources") {
        into("resources/")
    }
}
