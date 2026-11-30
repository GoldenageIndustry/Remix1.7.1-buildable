package xyz.vladymyr.velix.util.function;

import xyz.vladymyr.velix.util.collection.ReferencedValue;

public interface ResultSupplier2<R extends ReferencedValue<?>> {
   R asReferencedValue();
}
