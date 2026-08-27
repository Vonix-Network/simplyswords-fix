# Simply Swords Wildfire Fix

A standalone Forge 1.18.2 compatibility patch for Simply Swords `1.40-1.18.2`.

## Problem

Simply Swords `WildfireEffect` assumes that `LivingEntity.getAttacker()` is always a player and casts it directly to `Player`. A non-player attacker, such as an Isle of Berk Night Fury, can therefore crash the server with a `ClassCastException` during effect ticking.

## Scope

This mod adds a narrow Mixin guard that skips Wildfire's propagation logic when the attacker is not a player. Player-caused Wildfire behavior remains unchanged.

The patch:

- targets Simply Swords Forge `1.40-1.18.2`;
- supports Minecraft `1.18.2`, Forge `40.x`, and Java `17`;
- does not include or redistribute Simply Swords or any other upstream mod;
- is not an Isle of Berk-specific patch and may help with other non-player attackers.

## Status

This project is in early development. The initial development version is `0.1.0` and is not yet a production release.

## Building

Build instructions will be added with the Gradle project scaffold. The release build must be validated against the exact target Simply Swords artifact before publication.

## Installation

Until a release is published, no installable artifact is provided. Future releases will require the matching Simply Swords Forge version listed in their release notes.

## License

MIT. See [LICENSE](LICENSE) when the project license file is added.

## Related Projects

- [Isle of Berk Deadlock Fix](https://github.com/Vonix-Network/isleofberk-deadlockfix)
- [Vonix Mod Hotfixes](https://github.com/Vonix-Network/vonix-mod-hotfixes)
