package xyz.vladymyr.velix.util;

import java.util.LinkedList;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedList;
import xyz.vladymyr.velix.util.function.FormattedListStringSupplier;
import xyz.vladymyr.velix.util.function.FormattedPairStringSupplier;

public final class DeferredNamedPairBuilder {
   private final String name;
   private final ManagedList<xyz.vladymyr.velix.util.function.StringSupplier2> namedValues;

   public DeferredNamedPairBuilder(String string) {
      this.name = string;
      this.namedValues = ManagedCollectionFactory.wrapManagedList(new LinkedList<>());
   }

   public DeferredNamedPairBuilder addPair(String string1, String string2) {
      this.namedValues.add(new FormattedPairStringSupplier(string1, string2));
      return this;
   }

   public DeferredNamedPairBuilder addListPair(String string1, String string2, String... arr) {
      this.namedValues.add(new FormattedListStringSupplier(string1, string2, arr));
      return this;
   }

   public DeferredNamedPair build() {
      return new DeferredNamedPair(this.name, this.namedValues);
   }
}
