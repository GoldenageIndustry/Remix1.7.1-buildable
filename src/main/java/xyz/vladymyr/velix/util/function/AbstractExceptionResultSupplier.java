package xyz.vladymyr.velix.util.function;

import xyz.vladymyr.velix.util.LazyNamedObject;
import xyz.vladymyr.velix.util.NamedObject;

public abstract class AbstractExceptionResultSupplier<T extends Class<? extends Exception>, S, F> extends AbstractResultSupplier<T, S, F> {
   public AbstractExceptionResultSupplier(LazyNamedObject<S> ahq, NamedObject<F> agY2, NamedObject<T> agY3) {
      super(ahq, agY2, agY3);
   }

   public AbstractExceptionResultSupplier(OutcomeFunction<S, F> agW, NamedObject<T> agY) {
      super(agW, agY);
   }
}
