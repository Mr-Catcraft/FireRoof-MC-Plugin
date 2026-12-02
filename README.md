# Fireroof

A Paper, Spigot, and Bukkit plugin for Minecraft 1.16 - 26.3 that turns the Nether roof and the void beneath Overworld bedrock into lethal extreme-heat zones.

[![License](https://img.shields.io/badge/license-GPL--3.0-blue)](LICENSE)
[![Version](https://img.shields.io/badge/version-1.1.0-green)]()
[![Platform](https://img.shields.io/badge/platform-Paper%20%7C%20Spigot%20%7C%20Bukkit-lightgrey)]()
[![Minecraft](https://img.shields.io/badge/Minecraft-1.16--26.3-green)]()

## What is it

Fireroof punishes players who venture onto the Nether roof or fall below Overworld bedrock by simulating unbearable heat. When a player crosses the configured Y-level threshold, they catch fire, take gradual heat damage, and become surrounded by an intense aura of flames and ash particles.

However, players prepared with a **Fire Resistance** potion effect are completely shielded from the heat: they will not ignite, take heat damage, or trigger the surrounding heat particles until the potion wears off.

## Features

- Ignites and slowly damages players on the Nether roof (`Y >= 128`) and beneath Overworld bedrock (`Y <= -65`).
- Surrounds affected players with atmospheric fire and ash particles.
- Full **Fire Resistance** integration: having Fire Resistance extinguishes the player and disables all heat damage and particle effects.
- Automatically ignores players in `CREATIVE` and `SPECTATOR` game modes, as well as players with the bypass permission.
- Reloadable configuration with `/fireroof reload` (or `/fr reload`).

## Installation

1. Download the Fireroof `1.1.0` JAR.
2. Place the JAR in your server's `plugins` folder.
3. Start or restart the server to generate `plugins/Fireroof/config.yml`.
4. Edit `plugins/Fireroof/config.yml` if needed and run `/fr reload`.

No additional dependencies are required.

## Commands & Permissions

| Command            | Alias        | Description                                     | Permission        | Default |
|:-------------------|:-------------|:------------------------------------------------|:------------------|:--------|
| `/fireroof reload` | `/fr reload` | Reloads `config.yml` and restarts the heat task | `fireroof.reload` | `op`    |

| Permission        | Description                                    | Default |
|:------------------|:-----------------------------------------------|:--------|
| `fireroof.reload` | Allows using `/fireroof reload` (`/fr reload`) | `op`    |
| `fireroof.bypass` | Exempts the player from extreme heat effects   | `false` |

## Configuration

The plugin generates `plugins/Fireroof/config.yml` with the following default settings:

```yaml
settings:
  check-interval-ticks: 10
  fire-duration-ticks: 30
  heat-damage: 1.5
  fire-resistance-protects: true

worlds:
  nether:
    enabled: true
    height: 128

  overworld:
    enabled: true
    height: -65

particles:
  enabled: true
  radius: 0.9
  primary:
    type: FLAME
    count: 10
  secondary:
    type: ASH
    count: 15

```

### Configuration Options

* `settings.check-interval-ticks`: Interval in server ticks (`20` ticks = `1` second) between heat checks.
* `settings.fire-duration-ticks`: Duration in ticks that the player is set on fire per check.
* `settings.heat-damage`: Direct heat damage dealt per check (`1.0` = half a heart). Set to `0` to rely solely on fire damage.
* `settings.fire-resistance-protects`: When `true`, Fire Resistance prevents ignition, heat damage, and heat particles.
* `worlds.nether.enabled` / `height`: Enables extreme heat in the Nether at or above the specified Y-level.
* `worlds.overworld.enabled` / `height`: Enables extreme heat in the Overworld at or below the specified Y-level.
* `particles`: Customizes the primary and secondary particles surrounding burning players.

## Compatibility

* Minecraft: 1.16 - 26.3
* Platform: Paper, Spigot, Bukkit
* Java: any version supported by the server platform

## License

This project is distributed under the [GNU General Public License v3.0](LICENSE).