pluginManagement { repositories { google(); mavenCentral(); gradlePluginPortal() } }
dependencyResolutionManagement { repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS); repositories { google(); mavenCentral() } }
rootProject.name = "VoiceAssistantSDK"
include(":voiceassistant-core", ":voiceassistant-stt", ":voiceassistant-tts", ":voiceassistant-audio", ":voiceassistant-ai")
