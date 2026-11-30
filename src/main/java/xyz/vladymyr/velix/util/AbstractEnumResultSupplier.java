package xyz.vladymyr.velix.util;

import xyz.vladymyr.velix.util.function.AbstractResultSupplier;
import xyz.vladymyr.velix.util.function.OutcomeFunction;

public abstract class AbstractEnumResultSupplier<T extends Enum, S, F> extends AbstractResultSupplier<T, S, F> {
   public AbstractEnumResultSupplier(OutcomeFunction<S, F> agW, NamedObject<T> agY) {
      super(agW, agY);
   }

   public AbstractEnumResultSupplier(LazyNamedObject<S> ahq, NamedObject<F> agY2, NamedObject<T> agY3) {
      super(ahq, agY2, agY3);
   }
}
