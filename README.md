**This mod adds a Server List button above Disconnect in the pause screen — no need to return to the main menu, if you want to check on your servers.**

Pause Screen
![Pause Screen](https://cdn.modrinth.com/data/cached_images/547ab268d4d58e07a8053d35c00ace48833ff944.png)

Server List
![Server List](https://cdn.modrinth.com/data/cached_images/f08adfdc16a4e36f57886d2bff30fdf537cb9f0f.png)

## Development

Use JDK 25 as the Gradle JVM and install JDK 21 to build Minecraft 1.21.11. Stonecutter builds Minecraft 1.21.11, 26.1.2, 26.2, and 26.3 from the shared sources in `src/main/`. The active development version is 26.3.

Loom Back Compat uses Java 21 and Mojang mappings for Minecraft 1.21.11. The Minecraft 26.x targets use Java 25.

```sh
./gradlew build
./gradlew :26.3:runClient
```

On Windows, use `.\gradlew.bat`. To build just one version, run its task, for example `./gradlew :26.1.2:build`. The mod JAR for each version is written to `versions/<version>/build/libs/`.

If Gradle cannot find JDK 21, pass its installation directory with `"-Porg.gradle.java.installations.paths=C:/path/to/jdk-21"`.
