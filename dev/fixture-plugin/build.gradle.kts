plugins {
    java
}

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:26.4.1.build.83-alpha")
}

java {
    toolchain { languageVersion = JavaLanguageVersion.of(25) }
}

tasks.jar { archiveFileName = "mcagents-fixture.jar" }

tasks.withType<JavaCompile> {
    options.compilerArgs.addAll(listOf("-Xlint:all,-processing,-serial", "-Werror"))
}
