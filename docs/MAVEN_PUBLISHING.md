# Maven Central publishing

The five Android library modules are configured for signed Maven Central Portal publishing using the Vanniktech Maven Publish plugin.

## Coordinates

The default development version is `0.1.0-SNAPSHOT`. Release versions are supplied by the release tag.

| Module | Maven coordinate |
| --- | --- |
| Core | `io.github.abdulbilalkhan:voiceassistant-core:<version>` |
| Speech-to-text | `io.github.abdulbilalkhan:voiceassistant-stt:<version>` |
| Text-to-speech | `io.github.abdulbilalkhan:voiceassistant-tts:<version>` |
| Audio | `io.github.abdulbilalkhan:voiceassistant-audio:<version>` |
| AI | `io.github.abdulbilalkhan:voiceassistant-ai:<version>` |

These coordinates are configured in Gradle; they are not published or available to consume until a release is successfully completed and indexed by Maven Central.

## One-time account setup

1. Create/sign in to a Sonatype Central Portal account: https://central.sonatype.com/.
2. Register and verify the namespace `io.github.abdulbilalkhan`. Do not start a release until the namespace is approved.
3. Generate a Central Portal user token (use the generated token username/password, not your website login password).
4. Create an ASCII-armored GPG signing key and publish its public key to a keyserver.
5. In GitHub repository Settings → Secrets and variables → Actions, add:
   - `MAVEN_CENTRAL_USERNAME`
   - `MAVEN_CENTRAL_PASSWORD`
   - `MAVEN_GPG_PRIVATE_KEY` (ASCII-armored private key)
   - `MAVEN_GPG_PASSPHRASE`

Never commit these credentials or the private signing key.

## Local configuration

Alternatively, put the following in your user-level `~/.gradle/gradle.properties` file (never in this repository):

```properties
mavenCentralUsername=YOUR_CENTRAL_TOKEN_USERNAME
mavenCentralPassword=YOUR_CENTRAL_TOKEN_PASSWORD
signingInMemoryKey=YOUR_ASCII_ARMORED_PRIVATE_KEY
signingInMemoryKeyPassword=YOUR_GPG_PASSPHRASE
```

## Validate before release

Use JDK 17 and Gradle 8.14.3 or newer.

```bash
gradle assemble
gradle tasks --all
```

The publishing plugin configures Android library publications with source and Javadoc artifacts. Validate the generated POMs and publications before the first release. The repository includes an Apache License 2.0 `LICENSE` file, and each module POM declares the same license. Review third-party dependency licenses before release.

## Release process

1. Confirm CI passes and the SDK APIs, dependencies, and Android compatibility have been tested.
2. Confirm the Central Portal namespace and all four GitHub Actions secrets are configured.
3. Create and push a semantic version tag, for example `v0.1.0`.
4. The `Publish to Maven Central` workflow uploads signed artifacts to the Central Portal. Review and publish the deployment in the Portal if required.
5. Wait for Central indexing before using the coordinates in consumer apps.

A tag starts a real publishing workflow. Do not create a release tag until the release is approved. The workflow does not run on ordinary branch pushes or pull requests.
