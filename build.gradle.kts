plugins {
    java
    base
}

allprojects {
    group = rootProject.property("group")!!

    repositories {
        mavenCentral()
    }
}

subprojects {
    version = "${rootProject.findProperty("version")}-${findProperty("minecraft-version")}"

    tasks.withType<JavaCompile>().configureEach {
        options.encoding = "UTF-8"
        options.release.set(21)
    }
}