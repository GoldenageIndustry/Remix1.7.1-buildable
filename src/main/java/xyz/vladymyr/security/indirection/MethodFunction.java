package xyz.vladymyr.security.indirection;

import java.util.function.Function;
import xyz.vladymyr.velix.scripting.ScriptFunction;

@FunctionalInterface
public interface MethodFunction<A, R> extends Function<A, R>, ScriptFunction {
   @Override
   R apply(A var1);
}
