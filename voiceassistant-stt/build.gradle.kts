plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.android")
    id("com.vanniktech.maven.publish")
}

android {
    namespace = "io.github.abdulbilalkhan.voiceassistant.stt"
    compileSdk = 36
    defaultConfig { minSdk = 23 }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

dependencies { implementation(project(":voiceassistant-core")) }

mavenPublishing {
    publishToMavenCentral()
    signAllPublications()
    coordinates(group.toString(), "voiceassistant-stt", version.toString())
    pom {
        name.set("VoiceAssistantSDK Speech-to-Text")
        description.set("Speech recognition integration for the Android VoiceAssistant SDK.")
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
