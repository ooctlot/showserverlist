import java.util.Properties

plugins {
    `java-library`
    id("dev.kikugie.loom-back-compat")
    `maven-publish`
}

val modId = "showserverlist"
val minecraftVersion = sc.current.version
val javaVersion = if (sc.current.parsed >= "26.1") 25 else 21
val loaderVersion = providers.gradleProperty("fabric_loader_version").get()
val versionProperties = Properties().apply {
    project.file("gradle.properties").reader().use { load(it) }
}
val fabricApiVersion = requireNotNull(versionProperties.getProperty("fabric_api_version"))

version = "3.0.0"
group = providers.gradleProperty("maven_group").get()

base {
    archivesName = "$modId-$minecraftVersion"
}

repositories {
    mavenCentral()
}

dependencies {
    minecraft("com.mojang:minecraft:$minecraftVersion")
    loomx.applyMojangMappings()
    modImplementation("net.fabricmc:fabric-loader:$loaderVersion")
    modImplementation("net.fabricmc.fabric-api:fabric-api:$fabricApiVersion")
}

java {
    toolchain.languageVersion = JavaLanguageVersion.of(javaVersion)
    withSourcesJar()
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.release.set(javaVersion)
}

tasks.processResources {
    val metadata = mapOf(
        "version" to project.version.toString(),
        "minecraft_version" to minecraftVersion,
        "loader_version" to loaderVersion
    )
    inputs.properties(metadata)
    filesMatching("fabric.mod.json") {
        expand(metadata)
    }
    inputs.property("java_version", javaVersion)
    filesMatching("showserverlist.mixins.json") {
        expand("java_version" to javaVersion)
    }
}

tasks.jar {
    from(rootProject.file("LICENSE.txt")) {
        rename { "${it}_$modId" }
    }
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            artifactId = "$modId-$minecraftVersion"
            from(components["java"])
        }
    }
}
