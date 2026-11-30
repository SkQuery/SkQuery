package com.skquery.skquery.elements.conditions;

import java.io.File;

import org.bukkit.event.Event;
import org.jetbrains.annotations.Nullable;

import com.skquery.skquery.annotations.Patterns;

import ch.njol.skript.doc.Description;
import ch.njol.skript.doc.Name;
import ch.njol.skript.lang.Condition;
import ch.njol.skript.lang.Expression;
import ch.njol.skript.lang.SkriptParser.ParseResult;
import ch.njol.util.Kleenean;

@Name("File existance")
@Description("Checks whether or not a file at the defined path(s) exist.")
@Patterns({"file %string% [does] exist[s]", "file %string% (doesn't|does not) exist[s]", "existance of [file] %string% is %boolean%"})
public class CondFileExistance extends Condition {

	private Expression<Boolean> check;
	private Expression<String> files;

	@SuppressWarnings("unchecked")
	@Override
	public boolean init(Expression<?>[] expressions, int matchedPattern, Kleenean isDelayed, ParseResult parseResult) {
		files = (Expression<String>) expressions[0];
		if (expressions.length > 1) {
			check = (Expression<Boolean>) expressions[1];
		} else if (matchedPattern == 1) {
			setNegated(true);
		}
		return true;
	}

	@Override
	public boolean check(Event event) {
		String path = files.getSingle(event);
		if (path == null)
			return false;
		boolean exists = new File(path).exists();
		Boolean expected = check != null ? check.getSingle(event) : null;
		return expected != null ? expected == exists : (isNegated() ? !exists : exists);
	}

	@Override
	public String toString(@Nullable Event event, boolean debug) {
		return "existance of file " + files.toString(event, debug);
	}

}
