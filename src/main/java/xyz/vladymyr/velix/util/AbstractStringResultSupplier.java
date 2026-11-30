package xyz.vladymyr.velix.util;

import xyz.vladymyr.velix.util.function.AbstractResultSupplier;
import xyz.vladymyr.velix.util.function.OutcomeFunction;

public abstract class AbstractStringResultSupplier<S, F> extends AbstractResultSupplier<String, S, F> {
   public AbstractStringResultSupplier(LazyNamedObject<S> ahq, NamedObject<F> agY2, NamedObject<String> agY3) {
      super(ahq, agY2, agY3);
   }

   public AbstractStringResultSupplier(OutcomeFunction<S, F> agW, NamedObject<String> agY) {
      super(agW, agY);
   }
}
