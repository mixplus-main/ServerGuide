allprojects {
    group = rootProject.property("group")!!

    repositories {
        mavenCentral()
    }
}

subprojects {
    version = "${rootProject.findProperty("version")}-${findProperty("minecraft_version")}"

    tasks.withType<JavaCompile>().configureEach {
        options.encoding = "UTF-8"
        options.release.set(21)
    }
}