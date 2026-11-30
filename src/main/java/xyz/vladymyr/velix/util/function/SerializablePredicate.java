package xyz.vladymyr.velix.util.function;

import java.io.Serializable;

public interface SerializablePredicate extends Serializable {
   boolean isEnabled();
}
