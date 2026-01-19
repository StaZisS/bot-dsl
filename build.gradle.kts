plugins {
    kotlin("jvm") version "1.9.22" apply false
    id("org.jlleitschuh.gradle.ktlint") version "12.1.0" apply false
}

allprojects {
    repositories {
        mavenCentral()
        maven("https://jitpack.io")
    }
}

subprojects {
    apply(plugin = "org.jetbrains.kotlin.jvm")
    apply(plugin = "java-library")
    apply(plugin = "maven-publish")
    apply(plugin = "signing")
    apply(plugin = "org.jlleitschuh.gradle.ktlint")

    group = findProperty("GROUP") as String
    version = findProperty("VERSION") as String

    configure<JavaPluginExtension> {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
        toolchain {
            languageVersion.set(JavaLanguageVersion.of(21))
        }
        withJavadocJar()
        withSourcesJar()
    }

    tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile> {
        compilerOptions {
            freeCompilerArgs.addAll("-Xjsr305=strict")
        }
    }

    configure<PublishingExtension> {
        publications {
            create<MavenPublication>("mavenJava") {
                from(components["java"])

                groupId = findProperty("GROUP") as String
                artifactId = "bot-dsl-${project.name}"
                version = findProperty("VERSION") as String

                pom {
                    name.set(findProperty("POM_NAME") as String)
                    description.set(findProperty("POM_DESCRIPTION") as String)
                    url.set(findProperty("POM_URL") as String)

                    licenses {
                        license {
                            name.set(findProperty("POM_LICENCE_NAME") as String)
                            url.set(findProperty("POM_LICENCE_URL") as String)
                        }
                    }

                    developers {
                        developer {
                            id.set(findProperty("POM_DEVELOPER_ID") as String)
                            name.set(findProperty("POM_DEVELOPER_NAME") as String)
                            email.set(findProperty("POM_DEVELOPER_EMAIL") as String)
                        }
                    }

                    scm {
                        url.set(findProperty("POM_SCM_URL") as String)
                        connection.set(findProperty("POM_SCM_CONNECTION") as String)
                        developerConnection.set(findProperty("POM_SCM_DEV_CONNECTION") as String)
                    }
                }
            }
        }

        repositories {
            // GitHub Packages
            maven {
                name = "GitHubPackages"
                url = uri("https://maven.pkg.github.com/StaZisS/bot-dsl")
                credentials {
                    username = findProperty("gpr.user") as String? ?: System.getenv("GITHUB_ACTOR")
                    password = findProperty("gpr.key") as String? ?: System.getenv("GITHUB_TOKEN")
                }
            }

            // Local Maven for testing
            maven {
                name = "local"
                url = uri(rootProject.layout.buildDirectory.dir("local-repo"))
            }
        }
    }

    // Signing is optional for GitHub Packages
    configure<SigningExtension> {
        setRequired { false }
    }
}
