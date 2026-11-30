package xyz.vladymyr.velix.util.function;

import xyz.vladymyr.velix.util.LazyNamedObject;
import xyz.vladymyr.velix.util.NamedObject;

public abstract class AbstractNumberResultSupplier<T extends Number, S, F> extends AbstractResultSupplier<T, S, F> {
   public AbstractNumberResultSupplier(LazyNamedObject<S> ahq, NamedObject<F> agY2, NamedObject<T> agY3) {
      super(ahq, agY2, agY3);
   }

   public AbstractNumberResultSupplier(OutcomeFunction<S, F> agW, NamedObject<T> agY) {
      super(agW, agY);
   }
}
