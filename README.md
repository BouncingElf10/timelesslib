<div align="center">

# TimelessLib
A lightweight time & animation utility library for Fabric (and maybe forge to come) <br>
Download on [Modrinth](https://modrinth.com/mod/timelesslib) and CurseForge

</div>

## Features
- Animation System
  - Double channels
  - Vec3 channels
  - Easings
  - Interpolation system
- Cooldowns
- Countdowns
- Scheduler
- Time Utils
  - Time Anchors
  - Time Conversions
  - Time Formatter
  - Time Parser
- Real time / Game time system
  - Respects pausing in singleplayer
- Duration class that includes ticks

## Installation (for developers)
Add these to your project (the only dependency is Fabric API)
### repositories (build.gradle)
```gradle
repositories {
    maven {
        name = "Modrinth"
        url = "https://api.modrinth.com/maven"
    }
}
```

### dependencies

```gradle
dependencies {
    modImplementation "maven.modrinth:timelesslib:${project.timelesslib_version}"
}
```
On Minecraft 26.1 and up use `implementation` instead of `modImplementation`, since the game isn't obfuscated anymore.

### gradle.properties

```
timelesslib_version=VERSION
```
You can check the version of timelesslib on the versions tab or in the dropdown below:
<details>
<summary><strong>Click to expand version list</strong></summary>

| TimelessLib Version              | Minecraft Versions           | Loader |
| -------------------------------- | ---------------------------- | ------ |
| **2.0.3-fabric-26.4**            | 26.4                         | Fabric |
| **2.0.3-fabric-26.3**            | 26.3                         | Fabric |
| **2.0.3-fabric-26.2**            | 26.2                         | Fabric |
| **2.0.3-fabric-26.1**            | 26.1–26.1.2                  | Fabric |
| **2.0.3-fabric-1.20.5-1.21.11**  | 1.21–1.21.11 / 1.20.5–1.20.6 | Fabric |
| **2.0.3-fabric-1.19.3-1.20.4**   | 1.20–1.20.4 / 1.19.3–1.19.4  | Fabric |
| **2.0.3-fabric-1.19-1.19.2**     | 1.19–1.19.2                  | Fabric |
| **2.0.3-fabric-1.17-1.18.2**     | 1.18.x / 1.17.x              | Fabric |
| **2.0.3-fabric-1.14-1.16.5**     | 1.16.x / 1.15.x / 1.14.x     | Fabric |

</details>

## Documentation

Documentation can be found [here](https://github.com/BouncingElf10/timelesslib/wiki) and the libary does include Javadoc and an example mod found [here](https://github.com/BouncingElf10/timelesslib-example-mod-1.21.1).
