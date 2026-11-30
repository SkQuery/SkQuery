SkQuery
=======

A Skript addon for Paper, adding a collection of extra syntaxes and bug fixes on top of vanilla Skript.

## Requirements

- Java 21+
- Paper 26.x (Minecraft 1.21.5+)
- Skript 2.16.2+

## Features

- MIDI player with tempo, web links, and stopping:
```skript
play midi %string% to %players% [at [tempo] %-number%]
play midi from [(website|link)] %string% to %players% [at [tempo] %-number%] [with id %string%]
stop midi[s] [[with] id] %strings%
```
- File existence condition:
```skript
file %string% exists
existance of file %string% is true
```
- Lambda effects with a repeat count:
```skript
do [%number% time[s]] %lambda%
```
- Former movement location (uses `getFrom()` from the movement event):
```skript
[the] (past|former) move[ment] [location]
```
- Player time with a settable relative option:
```skript
(relative|player) time of %player% [with relative %-boolean%]
%player%'s (relative|player) time [with relative %-boolean%]
```
- bStats metrics: https://bstats.org/plugin/bukkit/SkQuery

## Removed syntaxes

These were removed because vanilla Skript covers them now:

- `blocks within %location% (to|and) %location%` — covered by vanilla block/position expressions.
- `blocks within %chunk%` — covered by vanilla chunk/block expressions.
- Function default arguments (`%object% %object%`) — native to Skript 2.x.
- Potion effect condition — duplicate of vanilla potion syntaxes.

## Testing

See [TESTING.md](TESTING.md) for how the addon is tested with Skript's integration test system and where the test scripts live.
