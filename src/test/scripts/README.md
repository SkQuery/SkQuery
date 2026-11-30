# SkQuery test scripts

These scripts are executed by [Skript's testing system](https://github.com/SkriptLang/Skript/tree/master/src/test/skript) -
the same system used by the official [skript-test-action](https://github.com/SkriptLang/skript-test-action).
The scripts are installed into `src/test/skript/tests/custom` of a cloned Skript
repository by the `prepareSkriptTests` Gradle task and executed on a real Paper
server by the `skriptTest` task.

## Layout

The layout mirrors Skript's own test suite:

- `syntaxes/conditions/` - one `.sk` file per condition class
- `syntaxes/expressions/` - one `.sk` file per expression class
- `syntaxes/effects/` - one `.sk` file per effect class

File names should match the Java class that implements the syntax
(e.g. `ExprModulus.sk` tests `ExprModulus`).

## Writing tests

Every script starts with a `test` section and uses the `assert` effect:

	test "ExprModulus":
		assert 5 mod 3 is 2 with "5 mod 3 should be 2"

Useful extras:

- `test "name" when running minecraft "1.21.5":` only runs the case on matching versions
- `assert ... to fail` asserts that a condition does NOT hold
- `case_equals(...)` function for case-sensitive string comparisons

Rules of thumb (same as for Skript's own tests):

- Use tabs for indentation.
- Write descriptive assert messages.
- Clean up after yourself (reset blocks, remove spawned entities, delete variables).
- Avoid syntaxes that require players, other plugins, or internet access.
