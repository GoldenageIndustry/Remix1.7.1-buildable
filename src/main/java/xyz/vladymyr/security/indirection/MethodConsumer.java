package xyz.vladymyr.security.indirection;

import java.util.function.Consumer;
import xyz.vladymyr.velix.scripting.ScriptFunction;

@FunctionalInterface
public interface MethodConsumer<A> extends Consumer<A>, ScriptFunction {
   @Override
   void accept(A var1);
}
