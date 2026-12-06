# Obsidian Client — Fabric 1.21.11

A Java Fabric client starter with a simple custom ClickGUI and a module registry.

## Requirements
- JDK 21
- Git
- Internet access for Gradle to download Minecraft/Fabric dependencies

## Build
On Windows:
```bat
gradlew.bat build
```
On macOS/Linux:
```bash
./gradlew build
```

The built mod will be in `build/libs/`. Put the regular mod JAR (not the `-sources.jar`) in `.minecraft/mods` alongside Fabric API.

## Open the GUI
Press **Right Shift** in-game.

## Current status
This repository is a starter framework. The module names are registered and can be toggled in the GUI, but most gameplay modules are placeholders and do not implement their advertised behavior yet.
