plugins {
    application
}

repositories {
    mavenCentral()
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

application {
    mainClass = "com.nerixgo.coffeeshare.cli.Main"
}

dependencies {
    implementation(project(":core"))
}