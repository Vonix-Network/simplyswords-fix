# Simply Swords Wildfire Fix

A standalone Forge 1.18.2 compatibility patch for Simply Swords `1.40-1.18.2`.

## Problem

Simply Swords `WildfireEffect` assumes that the `LivingEntity` returned by `getLastHurtByMob()` is always a player and casts it directly to `Player`. A non-player attacker, such as an Isle of Berk Night Fury, can therefore crash the server with a `ClassCastException` during effect ticking.

The same assumption also produces a `NullPointerException` inside `HelperMethods.checkFriendlyFire` when the attacker is gone (a null last-hurt-by mob). A player who logs in with the Wildfire effect still active is then kicked with "Internal server error" on every join, locking them out of the server until the effect is removed from their player data.

## Scope

This mod adds a narrow Mixin adaptation for the player-only assumption inside Wildfire. Player-caused behavior still uses Simply Swords' original friendly-fire check; non-player attackers retain Wildfire's configured radius, duration, entity scan, and fire application without executing the invalid `Player` cast.

The patch:

- targets Simply Swords Forge `1.40-1.18.2`;
- supports Minecraft `1.18.2`, Forge `40.x`, and Java `17`;
- does not include or redistribute Simply Swords or any other upstream mod;
- is not an Isle of Berk-specific patch and may help with other non-player attackers.

## Status

`1.0.0` is the first public release. It is proven in production on the Claws of Berk server (Vonix Network), where it restored access for a player locked out by the Wildfire join-kick bug.

## Building

Use Java 17 and the included Gradle wrapper:

```sh
JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64 ./gradlew build --no-daemon
```

The build verifies the pinned Simply Swords artifact before compilation. The target jar is developer-supplied and is not redistributed by this project.

## Installation

Download the release jar from GitHub Releases or CurseForge and drop it into the **server's** `mods` folder alongside Simply Swords Forge `1.40-1.18.2`. This is a server-side fix: players do **not** need this mod installed to join.

## License

MIT. See [LICENSE](LICENSE).

## Related Projects

- [Isle of Berk Deadlock Fix](https://github.com/Vonix-Network/isleofberk-deadlockfix)
- [Vonix Mod Hotfixes](https://github.com/Vonix-Network/vonix-mod-hotfixes)
