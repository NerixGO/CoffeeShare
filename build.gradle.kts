plugins {
    id("com.diffplug.spotless") version "8.0.0"
}

repositories {
    mavenCentral()
}

spotless {
    java {
        target("**/src/**/*.java")
        palantirJavaFormat()
    }
}