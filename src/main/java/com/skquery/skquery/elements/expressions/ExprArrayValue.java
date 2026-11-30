package com.skquery.skquery.elements.expressions;

import ch.njol.skript.lang.Expression;
import ch.njol.skript.lang.SkriptParser;
import ch.njol.skript.lang.util.SimpleExpression;
import ch.njol.util.Kleenean;

import com.skquery.skquery.annotations.Patterns;
import com.skquery.skquery.util.Collect;

import org.bukkit.event.Event;

@Patterns("index %number% of %objects%")
public class ExprArrayValue extends SimpleExpression<Object> {

    private Expression<Number> index;
    private Expression<?> objects;
    private Class<?> returnType = Object.class;

    @Override
    protected Object[] get(Event e) {
        Number n = index.getSingle(e);
        if (n == null) return null;
        int i = n.intValue();
        try {
            Object[] array = Collect.newArray(returnType, 1);
            array[0] = objects.getAll(e)[i];
            return array;
        } catch (ArrayIndexOutOfBoundsException ex) {
            return null;
        }
    }

    @Override
    public boolean isSingle() {
        return true;
    }

    @Override
    public Class<?> getReturnType() {
        return returnType;
    }

    @Override
    public String toString(Event e, boolean debug) {
        return "index";
}

    @SuppressWarnings("unchecked")
	@Override
    public boolean init(Expression<?>[] exprs, int matchedPattern, Kleenean isDelayed, SkriptParser.ParseResult parseResult) {
        index = (Expression<Number>) exprs[0];
        Expression<?> converted = exprs[1].getConvertedExpression(Object.class);
        if (converted == null) return false;
        objects = converted;
        returnType = objects.getReturnType();
        return true;
    }
}
