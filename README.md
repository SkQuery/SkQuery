SkQuery
=======

A Skript addon for Paper, adding a collection of extra syntaxes, expressions, conditions, effects, and bug fixes on top of vanilla Skript.

## Requirements

- Java 21+
- Paper 26.x (Minecraft 1.21.5+)
- Skript 2.16.2+

## Features

### MIDI player

Play, stop, and control MIDI files, including from web links and with a tempo:

```skript
play midi %string% to %players% [at [tempo] %-number%] [with id %string%]
play midi from [(website|link)] %string% to %players% [at [tempo] %-number%] [with id %string%]
stop midi[s] [[with] id] %strings%
```

### File existence

```skript
file %string% exists
file %string% (doesn't|does not) exist
existance of file %string% is %boolean%
```

### Lambda effects

Execute a lambda, optionally multiple times:

```skript
do [%number% time[s]] %lambda%
```

### Former movement location

Uses `getFrom()` from the movement event, which never existed in vanilla:

```skript
[the] (past|former) move[ment] [location]
```

### Player time with relative option

```skript
(relative|player) time of %player% [with relative %-boolean%]
%player%'s (relative|player) time [with relative %-boolean%]
```

### Expressions and conditions

- Character indexing: `char[acter][s] [at index] %numbers% (within|of) %strings%`
- Array value access: `index %number% of %objects%`
- Inline if: `%boolean% %object% : %object%`
- Strict equality: `%object% === %object%`
- Lambda concatenation: `%lambda% -> %lambda%`
- Checked predicate: `check[ed] %predicate%`
- Direction: `direction from %location% to %location%`
- Former movement: `[the] (past|former) move[ment] [location]`
- YAML read/write: `yaml (value|nodes|nodes with keys|list) %string% from [file] %string%`
- Boolean condition: `%*booleans%` / `not %*booleans%`
- Math helpers: modulus, nth prime, roman numerals, radix, random characters, and more
- Inventory name/title, tab completions, text from URL, buffered images, and more

### Effects

- Branching: `branch %number%`
- Escape: `escape %number% [(level[s]|line[s])]`
- Evaluate markup: `evaluate %string/markup%` / `^%markup%`
- Branching lambdas: `do [%number% time[s]] %lambda%`
- Branch effects: `make %entity% home towards %location%`, `make %entities% home towards %location% normally`
- Leash: `make %entities% (leash|lead)...`
- Tame: `tame %entities% to %player%`
- Shoot item projectiles: `make %livingentitys% shoot [an] item projectile [of] %itemtype% [at speed %number%]`
- Trail projectiles: `trail projectile with %particles%`
- Spawn falling blocks: `spawn falling block of %itemtype% at %locations%`
- Set blocks without updates: `set %blocks% to %itemtype% with no [block] updates`
- Restore inventories: `restore %inventories% (to|from)...`
- Display credits: `display credits to %player%`
- Update texture packs: `send [(resource|texture)...` / `update %string%`
- Set blocks: `make %livingentitys% shoot...` (see above)
- MIDI play/stop (see MIDI section)
- SQL helpers, developer mode, pooling, threading

### bStats

Metrics are reported to https://bstats.org/plugin/bukkit/SkQuery

### Client-side visuals

```skript
make %players% see %block% as %itemtype%
make %players% see lines of %block% as %string%, %string%, %string%[ and], %string%
make %livingentitys% shoot [an] item projectile [of] %itemtype% [at speed %number%]
trail projectile with %particles%
tame %entities% to %player%
make %entities% (leash|lead)...
```

## History of changes (from Gatt's SkQuery edit)

- A lot of bug fixes.
- Fixed Yaml.
- Fixed `getOnlinePlayers()` crash.
- Fixed glowing itemtype.
- Fixed protocolib crash error.
- Fixed the permission manager.
- Fixed a bunch of null pointers.
- Fixed Time Relative not being able to be reset.
- Fixed fireworks.
- Fixed the where filter expression not working.
- Changed any movement syntax from `[on] any movement` to `[on] any move[ment]`.
- Removed broken map support.
- Removed the annoying startup message saying this is an unofficial build.
- Added bStats metrics.
- Removed ProtocolLib as a dependency (see above).
- Removed dead bossbar, scoreboard, particle, JSON message, change skin, and packet stuff.

## Testing

See [TESTING.md](TESTING.md) for how the addon is tested with Skript's integration test system and where the test scripts live.
