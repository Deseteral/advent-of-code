plugins {
    kotlin("jvm") version "2.4.21"
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("dev.romainguy:kotlin-math:1.8.0")
    implementation("com.michael-bull.kotlin-itertools:kotlin-itertools:1.1.0")
}

sourceSets {
    main {
        kotlin.srcDir("src")
    }
}

tasks {
    wrapper {
        gradleVersion = "9.9.2"
    }
}
