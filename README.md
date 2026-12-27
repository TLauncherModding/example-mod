# TL Loom example mod

This project builds a TLauncher mod with a Mixin and an access widener. `tlauncher-version` in `gradle.properties` pins the release. TL Loom downloads the launcher and its dependencies; you do not need to install TLauncher first.

Run these commands from the example directory with the included Gradle Wrapper (`gradlew.bat` on Windows). By default, Gradle downloads [TL Loom 0.1.1](https://github.com/Asbestosstar/tl-loom/releases/tag/v0.1.1) and [TLModLoader 1.0.5](https://github.com/TLauncherModding/tlmodloader/releases/tag/v1.0.5) from GitHub Releases. The TL Loom version is pinned in `build.gradle`, and the loader version is pinned in `gradle.properties`. To test a local TL Loom checkout instead, add `-Ptl-loom-build=../tl-loom/central`.

```sh
./gradlew build
./gradlew genSources
```

## Inspect original and transformed sources

- **Original sources:** Comment out `tlauncher-access-widener` in `gradle.properties`, run `genSources`, and open `build/tl-loom/sources`.
- **Access-widened sources:** Restore the project's `tlauncher-access-widener` setting, edit the referenced resource, then rerun `genSources`. Use the `accessWidener v2 official` header and original launcher names and JVM descriptors. The Gradle property enables compile-time widening; the `accessWideners` entry in `src/main/resources/tlmod.json` registers the resource for runtime.
- **Mixin-transformed sources:** Edit the example `TLauncherMixin` under `src/main/java`. Register mixins in the Mixin JSON referenced by `tlmod.json`. Target original launcher names with `remap = false`. Generate a view of the runtime Mixins and access wideners from the loader, this mod, and its Gradle runtime mod dependencies:

  ```sh
  ./gradlew genTransformedSources
  ```

  Open `build/tl-loom/transformed-sources/org/tlauncher/tlauncher/rmo/TLauncher.java` to see the transformed entry point, and `build/tl-loom/transformed-sources/org/tlauncher/tlauncher/ui/TLauncherFrame.java` to see TLModLoader’s built-in menu hooks. Declare dependencies with `implementation` or `runtimeOnly`; dependency JARs with a root `tlmod.json` are discovered as mods, and ordinary runtime libraries are available on the transforming classpath. Both output directories are decompiled views. Edit the mod or widener, not the generated files, and regenerate to see your changes. Only export transformations from trusted mods: transformer code can execute during export.

## Run the mod

```sh
./gradlew runTLauncher
```

The development profile lives under `build/tl-loom/run`, separate from the normal installation. It is not a security sandbox. Both `runTLauncher` and `genTransformedSources` use the released loader by default. Pass `-Ptlmodloader-build=../tlmodloader` only when testing unpublished loader changes. `build` alone verifies compilation and packaging, not runtime transformations.
