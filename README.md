# Fire Sweep — Forge 1.20.1

## Colours
Fire Orange, Red, Blue and Green. Press **K** to cycle colours.

## Build
Requires Java 17. Run `gradle build --no-daemon`; output should appear in `build/libs/`.

## Fix in this revision
Forge 1.20.1 uses Mojang mappings. The vanilla sweep particle class is named `AttackSweepParticle` in those mappings (not `SweepAttackParticle`). The obsolete accessor referencing the incorrect class has been removed, and the particle colour accessor mixin is registered.

## Testing status
This source is still uncompiled and untested. A successful compile does not by itself guarantee the mixin loads in-game. Share any new GitHub Actions error log for the next correction.
