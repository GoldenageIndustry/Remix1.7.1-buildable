package xyz.vladymyr.velix.util.result;

import xyz.vladymyr.velix.auth.AuthResultCodeSupplier;
import xyz.vladymyr.velix.util.AbstractStringResultSupplier;
import xyz.vladymyr.velix.util.DecompilationFailedStringNamedValue;
import xyz.vladymyr.velix.util.IndexedResultRegistry;
import xyz.vladymyr.velix.util.collection.IndexedResultResolver;
import xyz.vladymyr.velix.util.collection.IndexedResultResolverList;
import xyz.vladymyr.velix.util.collection.IndexedStringCollection;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedMap;

public class StringResultRegistry extends IndexedResultRegistry<AbstractStringResultSupplier, String> {
   public StringResultRegistry(ManagedMap<Integer, AbstractStringResultSupplier> agy) {
      this(agy, new IndexedResultResolverList<>(new IndexedStringCollection()));
      this.getResultSupplierMap().put(982986, new AuthResultCodeSupplier(new DecompilationFailedStringNamedValue()));
   }

   public StringResultRegistry(ManagedMap<Integer, AbstractStringResultSupplier> agy, IndexedResultResolver<String, AbstractStringResultSupplier> ahH) {
      super(agy, ahH);
   }

   public StringResultRegistry() {
      this(ManagedCollectionFactory.createManagedMap());
   }
}
