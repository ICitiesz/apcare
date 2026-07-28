plugins {
    application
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
    //implementation(libs.guava)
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
    manifest {
        attributes(
            "Main-Class" to application.mainClass
        )
    }
}

tasks.processResources {
    from("src/main/resources") {
        into("resources/")
    }
}

