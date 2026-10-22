# Fireroof

A Paper, Spigot, and Bukkit plugin for Minecraft 1.16 - 26.3 that creates a fiery particle roof above players who cross configured height thresholds in the Overworld or Nether.

[![License](https://img.shields.io/badge/license-GPL--3.0-blue)](LICENSE)
[![Version](https://img.shields.io/badge/version-1.0.0-green)]()
[![Platform](https://img.shields.io/badge/platform-Paper%20%7C%20Spigot%20%7C%20Bukkit-lightgrey)]()
[![Minecraft](https://img.shields.io/badge/Minecraft-1.16--26.3-green)]()

## What is it

Fireroof adds a dynamic fire-like particle effect above players who exceed certain Y-levels in the Overworld or the Nether. Each dimension has its own height threshold, so the effect can be tuned separately for normal survival worlds and for Nether builds.

The plugin is intended for aesthetic effects, danger indicators, or custom map design. It does not add commands, permissions, or gameplay mechanics beyond the particle roof. Particles are spawned only when a player is above the configured threshold, so the plugin stays lightweight on servers with many players.

Configuration is limited to `config.yml`. The default values set the Nether threshold to `128` and the Overworld threshold to `-65`. Change these values to match your world layout.

## Features

- Shows a fire-like particle roof above players who exceed the configured Y-level in the current dimension.
- Uses separate height thresholds for the Overworld and the Nether.
- Runs automatically after installation, with no commands or permission nodes.
- Spawns particles only when a player is above the relevant threshold.
- Configures through a small `config.yml` file.

## Installation

1. Download the Fireroof `1.0.0` JAR.
2. Place the JAR in your server's `plugins` folder.
3. Restart the server or load the plugin with a plugin manager.
4. Edit `plugins/Fireroof/config.yml` to set the height thresholds.
5. Restart the server again if you change the configuration after the first load.

No additional dependencies are required.

## Usage

Fireroof has no commands. After installation, the particle roof appears automatically for players who cross the configured height thresholds. The effect is client-side particles and does not change blocks, damage players, or alter world data.

To adjust when the effect appears, change `nether-burn-height` or `overworld-burn-height` in `config.yml`. Values are Y coordinates. A player must be above the configured value in the matching dimension for the roof effect to appear.

## Configuration

The plugin generates `plugins/Fireroof/config.yml` with the following settings:

```yaml
nether-burn-height: 128
overworld-burn-height: -65
```

`nether-burn-height` sets the Y-level threshold in the Nether. `overworld-burn-height` sets the Y-level threshold in the Overworld. Players above the threshold in the matching dimension see the fiery particle roof. Lower values make the effect appear at lower altitudes; higher values restrict it to higher altitudes.

## Compatibility

- Minecraft: 1.16 - 26.3
- Platform: Paper, Spigot, Bukkit
- Java: any version supported by the server platform; no specific Java version is required

No known incompatibilities with other plugins or libraries.

## Technologies

- Language: Java
- Platform API: Bukkit, Spigot, Paper
- Build: standard plugin JAR
- Key dependencies: none

## License

This project is distributed under the [GNU General Public License v3.0](LICENSE).