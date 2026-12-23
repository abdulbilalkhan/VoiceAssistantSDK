# VoiceAssistantSDK

Kotlin-first, Java-interoperable Android voice assistant SDK.

## Modules
- `voiceassistant-core`: configuration and SDK facade.
- `voiceassistant-stt`: Android SpeechRecognizer adapter with partial results.
- `voiceassistant-tts`: Android TextToSpeech adapter.
- `voiceassistant-audio`: platform AEC, noise suppression and AGC controls.
- `voiceassistant-ai`: provider-neutral coroutine-based AI contract.

## License
This project is licensed under the [Apache License 2.0](LICENSE).

## Requirements
- Android minSdk 23; compileSdk 36
- JDK 17
- Kotlin 2.1.20 / Android Gradle Plugin 8.9.1

## Integration
During development, include the modules as Gradle project dependencies. Maven coordinates will be published after CI, compatibility and release validation.

## Permissions
The consuming app must declare and request `RECORD_AUDIO` at runtime before microphone use. The SDK does not silently start recording.

## Audio limitations
AEC, NS and AGC use Android platform effects and are device/audio-session dependent. Attach them to an active AudioRecord session. This initial version does not claim neural speaker isolation; a dedicated DSP/VAD/denoising adapter remains future work.

## API keys
No provider key is bundled. Never ship privileged API keys in an APK; use an authenticated backend or short-lived user credentials.

## Status
Initial implementation branch. Automated build and device tests are required before production use or Maven Central release.
