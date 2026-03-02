plugins {
    java
    application
}

group = "com.timotheus.matchmaking"
version = "0.1.0"

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.redisson:redisson:3.27.2")
    implementation("org.slf4j:slf4j-simple:2.0.12")
}

application {
    mainClass.set("com.timotheus.matchmaking.MatchmakingApplication")
}