package com.skquery.skquery.elements.effects;

import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

import org.bukkit.event.Event;
import org.jetbrains.annotations.Nullable;

import ch.njol.skript.config.SectionNode;
import ch.njol.skript.doc.Name;
import ch.njol.skript.lang.Expression;
import ch.njol.skript.lang.Section;
import ch.njol.skript.lang.SectionExitHandler;
import ch.njol.skript.lang.SkriptParser.ParseResult;
import ch.njol.skript.lang.TriggerItem;
import ch.njol.util.Kleenean;

import com.skquery.skquery.annotations.Description;
import com.skquery.skquery.annotations.Examples;
import com.skquery.skquery.annotations.Patterns;

@Name("Branch")
@Description("Execute the following code X times. Useful for testing probabilities without requiring a loop and indentation.")
@Examples({"on script load:",
		"	branch 10",
		"	message \"This message will pop up 10 times\" to console"})
@Patterns("branch %number%")
public class EffBranch extends Section implements SectionExitHandler {

	private Expression<Number> branch;
	private final transient Map<Event, Integer> remaining = new WeakHashMap<>();
	protected @Nullable TriggerItem actualNext;

	@SuppressWarnings("unchecked")
	@Override
	public boolean init(Expression<?>[] expressions, int matchedPattern, Kleenean isDelayed, ParseResult parseResult,
						 SectionNode sectionNode, List<TriggerItem> triggerItems) {
		branch = (Expression<Number>) expressions[0];
		loadOptionalCode(sectionNode);
		super.setNext(this);
		return true;
	}

	@Override
	public EffBranch setNext(@Nullable TriggerItem next) {
		actualNext = next;
		return this;
	}

	@Override
	protected @Nullable TriggerItem walk(Event event) {
		debug(event, false);
		Integer left = remaining.get(event);
		if (left == null) {
			Number jumps = branch.getSingle(event);
			if (jumps == null)
				return actualNext;
			left = Math.max(0, jumps.intValue());
		}
		if (first == null || left <= 0) {
			remaining.remove(event);
			return actualNext;
		}
		remaining.put(event, left - 1);
		return first;
	}

	@Override
	public void exit(Event event) {
		remaining.remove(event);
	}

	@Override
	public String toString(@Nullable Event event, boolean debug) {
		return "branch " + branch.toString(event, false);
	}

}
