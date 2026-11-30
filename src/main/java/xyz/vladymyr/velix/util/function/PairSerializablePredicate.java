package xyz.vladymyr.velix.util.function;

import xyz.vladymyr.velix.util.SerializableRunnable;

public interface PairSerializablePredicate extends SerializablePredicate {
   SerializableRunnable getFirstValue();

   BooleanOption getBooleanOption();
}
