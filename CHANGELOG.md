# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

## [1.0.0] - 2026-12-01

First public release. Server-side only; players do not need this mod installed.

### Fixed

- Wildfire effect tick `NullPointerException` in `HelperMethods.checkFriendlyFire` when the last-hurt-by attacker is gone, which kicked affected players with "Internal server error" on every join.
- Wildfire effect tick `ClassCastException` when a non-player attacker (e.g. a dragon) applied Wildfire, from Simply Swords casting the attacker directly to `Player`.

Player-caused behavior is unchanged and still uses Simply Swords' original friendly-fire check. Proven in production on the Claws of Berk server (Vonix Network).

## [0.1.0] - 2026-08-28

- Development baseline; never publicly released.

[unreleased]: https://github.com/Vonix-Network/simplyswords-fix/compare/v1.0.0...HEAD
[1.0.0]: https://github.com/Vonix-Network/simplyswords-fix/releases/tag/v1.0.0
[0.1.0]: https://github.com/Vonix-Network/simplyswords-fix/releases/tag/v0.1.0
