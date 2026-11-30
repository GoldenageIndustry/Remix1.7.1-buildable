package xyz.vladymyr.velix.util.function;

import xyz.vladymyr.velix.util.LazyNamedObject;
import xyz.vladymyr.velix.util.NamedObject;

public interface OutcomeFunction<S, F> {
   S applySuccess(LazyNamedObject<S> var1);

   F applyFailure(NamedObject<F> var1);
}
