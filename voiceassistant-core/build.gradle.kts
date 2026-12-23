plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.android")
    id("com.vanniktech.maven.publish")
}

android {
    namespace = "io.github.abdulbilalkhan.voiceassistant.core"
    compileSdk = 36
    defaultConfig {
        minSdk = 23
        consumerProguardFiles("consumer-rules.pro")
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

mavenPublishing {
    publishToMavenCentral()
    signAllPublications()
    coordinates(group.toString(), "voiceassistant-core", version.toString())
    pom {
        name.set("VoiceAssistantSDK Core")
        description.set("Core APIs and configuration for the Kotlin-first Android VoiceAssistant SDK.")
        url.set("https://github.com/abdulbilalkhan/VoiceAssistantSDK")
        licenses {
            license {
                name.set("The Apache License, Version 2.0")
                url.set("https://www.apache.org/licenses/LICENSE-2.0.txt")
                distribution.set("repo")
            }
        }
        developers {
            developer {
                id.set("abdulbilalkhan")
                name.set("Abdul Bilal Khan")
                url.set("https://github.com/abdulbilalkhan")
            }
        }
        scm {
            url.set("https://github.com/abdulbilalkhan/VoiceAssistantSDK")
            connection.set("scm:git:git://github.com/abdulbilalkhan/VoiceAssistantSDK.git")
            developerConnection.set("scm:git:ssh://git@github.com/abdulbilalkhan/VoiceAssistantSDK.git")
        }
    }
}
