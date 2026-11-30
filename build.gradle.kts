plugins {
    kotlin("jvm") version "2.4.21"
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation("dev.romainguy:kotlin-math:1.8.0")
    testImplementation("com.michael-bull.kotlin-itertools:kotlin-itertools:1.1.0")

    testImplementation(platform("org.junit:junit-bom:5.14.5"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

sourceSets {
    test {
        kotlin.srcDir("src")
    }
}

tasks {
    wrapper {
        gradleVersion = "9.9.2"
    }

    test {
        useJUnitPlatform()
    }
}
