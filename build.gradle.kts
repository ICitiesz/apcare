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
    implementation(libs.log4j.api)
    implementation(libs.log4j.core)
    implementation(libs.flatlaf)
    implementation(libs.flatlaf.extras)
    implementation(libs.jfreechart)
    implementation("com.toedter:jcalendar:1.4")
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(26)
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

        exclude("resources/log4j2.xml")
    }

    from("src/main/resources/log4j2.xml")
}
