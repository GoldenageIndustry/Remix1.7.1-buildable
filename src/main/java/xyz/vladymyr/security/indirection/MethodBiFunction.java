package xyz.vladymyr.security.indirection;

import java.util.function.BiFunction;
import xyz.vladymyr.velix.scripting.ScriptFunction;

@FunctionalInterface
public interface MethodBiFunction<A, B, R> extends BiFunction<A, B, R>, ScriptFunction {
   @Override
   R apply(A var1, B var2);
}
