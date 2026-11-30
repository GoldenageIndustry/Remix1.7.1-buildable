package xyz.vladymyr.velix.util;

import java.io.Serializable;
import xyz.vladymyr.velix.auth.InvalidHwidFailureRecorder;
import xyz.vladymyr.velix.auth.SecurityPermissionEntry;
import xyz.vladymyr.velix.util.function.AbstractDirectoryPredicate;
import xyz.vladymyr.velix.util.function.AbstractIdentifierPredicate;
import xyz.vladymyr.velix.util.function.PairSerializablePredicate;
import xyz.vladymyr.velix.util.function.PairSerializablePredicateAet;

public abstract class SerializableTuple implements Serializable {
   public abstract PairSerializablePredicate getEnabledRunnablePredicate();

   public abstract PairSerializablePredicateAet getSupportedRunnablePredicate();

   public abstract SecurityPermissionEntry getSecurityPermissionEntry();

   public abstract InvalidHwidFailureRecorder getInvalidHwidFailureRecorder();

   public abstract AbstractIdentifierPredicate getIdentifierPredicate();

   public abstract AbstractDirectoryPredicate getDirectoryPredicate();
}
