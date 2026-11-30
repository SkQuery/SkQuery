package com.skquery.skquery.elements.conditions;

import org.bukkit.event.Event;

import ch.njol.skript.lang.Condition;
import ch.njol.skript.lang.Expression;
import ch.njol.skript.lang.Literal;
import ch.njol.skript.lang.SkriptParser.ParseResult;
import ch.njol.util.Kleenean;

import com.skquery.skquery.annotations.Patterns;

@Patterns({"%*booleans%", "not %*booleans%"})
public class CondBoolean extends Condition {

	private boolean value;

	@Override
	@SuppressWarnings("unchecked")
	public boolean init(Expression<?>[] expressions, int matchedPattern, Kleenean isDelayed, ParseResult parseResult) {
		Literal<Boolean> literal = (Literal<Boolean>) expressions[0];
		value = literal.getSingle() ^ (matchedPattern == 1);
		return true;
	}

	@Override
	public boolean check(Event event) {
		return value;
	}

	@Override
	public String toString(Event event, boolean debug) {
		return String.valueOf(value);
	}

}
