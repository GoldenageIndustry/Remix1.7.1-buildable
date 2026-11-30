package xyz.vladymyr.velix.util.result;

import xyz.vladymyr.velix.security.ThreatLevelIndexedCollection;
import xyz.vladymyr.velix.security.WindowsSystemThreatDetector;
import xyz.vladymyr.velix.util.AbstractEnumResultSupplier;
import xyz.vladymyr.velix.util.DefaultStringNamedValue;
import xyz.vladymyr.velix.util.IndexedResultRegistry;
import xyz.vladymyr.velix.util.collection.IndexedResultResolver;
import xyz.vladymyr.velix.util.collection.IndexedResultResolverList;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedMap;

public final class EnumResultRegistry extends IndexedResultRegistry<AbstractEnumResultSupplier, Enum> {
    public EnumResultRegistry() {
        this(ManagedCollectionFactory.createManagedMap());
    }

    public EnumResultRegistry(ManagedMap<Integer, AbstractEnumResultSupplier> agy, IndexedResultResolver<Enum, AbstractEnumResultSupplier> ahH) {
        super(agy, ahH);
    }

    public EnumResultRegistry(ManagedMap<Integer, AbstractEnumResultSupplier> agy) {
        this(agy, (IndexedResultResolver<Enum, AbstractEnumResultSupplier>) (IndexedResultResolver<?, ?>) new IndexedResultResolverList<>(new ThreatLevelIndexedCollection()));
        this.getResultSupplierMap().put(102947, new WindowsSystemThreatDetector(new DefaultStringNamedValue()));
    }
}
