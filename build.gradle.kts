plugins {
    kotlin("jvm") version "2.2.21"
}

group = "org.dev.mp"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    val junitVersion = "5.9.2"
    testImplementation("org.junit.jupiter:junit-jupiter-params:$junitVersion") // for parameterized tests
}

kotlin {
    jvmToolchain(21)
}

tasks.test {
    useJUnitPlatform()
}