plugins { id("com.android.library"); id("org.jetbrains.kotlin.android") }
android { namespace = "io.github.abdulbilalkhan.voiceassistant.tts"; compileSdk = 36
    defaultConfig { minSdk = 23 }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    kotlinOptions { jvmTarget = "17" }
}
dependencies { implementation(project(":voiceassistant-core")) }
