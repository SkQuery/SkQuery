# Testing SkQuery

SkQuery is tested with [Skript's testing system](https://github.com/SkriptLang/Skript/tree/master/src/test/skript),
the same integration test platform used by the official
[skript-test-action](https://github.com/SkriptLang/skript-test-action).

## Test scripts

The test scripts live in `src/test/scripts`, organized like Skript's own suite
(`syntaxes/conditions`, `syntaxes/expressions`, `syntaxes/effects`, ...).
See [src/test/scripts/README.md](src/test/scripts/README.md) for how to write them.

## Running

Tests run through the **Skript Tests** workflow (`.github/workflows/skript-test.yml`)
using the official `SkriptLang/skript-test-action`.

## Current status

Paper 26.1 + Skript 2.16.2: all tests pass — the full vanilla suite plus every
SkQuery test in `src/test/scripts`. This includes Skript's built-in `parse scripts`
check, which loads every `.sk` file under the clone's test directory and fails on any
parse error.

## Removed syntaxes (covered by vanilla Skript)

- `ExprBlockCube` — covered by vanilla block/position expressions.
- `ExprBlockChunk` — covered by vanilla chunk/block expressions.
- `ExprDefaultValue` — function default arguments are native to Skript 2.x.
- `CondHasPotion` — duplicate of vanilla potion condition syntaxes.
