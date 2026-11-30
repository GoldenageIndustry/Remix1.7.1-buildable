package xyz.vladymyr.velix.util.result;

import xyz.vladymyr.velix.auth.AuthResultCodeLongSupplier;
import xyz.vladymyr.velix.auth.rule.DoubleChecksumResultRule;
import xyz.vladymyr.velix.auth.rule.FloatChecksumResultRule;
import xyz.vladymyr.velix.auth.rule.IntegerChecksumResultRule;
import xyz.vladymyr.velix.security.ExitMethodNamedValue;
import xyz.vladymyr.velix.security.IntegerCacheTamperNamedValue;
import xyz.vladymyr.velix.security.NullPointerNamedValue;
import xyz.vladymyr.velix.util.IndexedResultRegistry;
import xyz.vladymyr.velix.util.ObfuscatedReflectionStringValue;
import xyz.vladymyr.velix.util.collection.IndexedDoubleArrayCollection;
import xyz.vladymyr.velix.util.collection.IndexedFloatArrayCollection;
import xyz.vladymyr.velix.util.collection.IndexedResultResolver;
import xyz.vladymyr.velix.util.collection.IndexedResultResolverList;
import xyz.vladymyr.velix.util.collection.IntegerIndexedArrayCollection;
import xyz.vladymyr.velix.util.collection.LongIndexedArrayCollection;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedMap;
import xyz.vladymyr.velix.util.function.AbstractNumberResultSupplier;

public class NumberResultRegistry extends IndexedResultRegistry<AbstractNumberResultSupplier, Number> {
    public NumberResultRegistry(ManagedMap<Integer, AbstractNumberResultSupplier> agy) {
        this(
            agy,
            (IndexedResultResolver) new IndexedResultResolverList(
                new xyz.vladymyr.velix.util.collection.IndexedCollection[] {
                    new IndexedDoubleArrayCollection(),
                    new IndexedFloatArrayCollection(),
                    new IntegerIndexedArrayCollection(),
                    new LongIndexedArrayCollection()
                }
            )
        );
        this.getResultSupplierMap().put(19034, new DoubleChecksumResultRule(new NullPointerNamedValue()));
        this.getResultSupplierMap().put(90342634, new FloatChecksumResultRule(new ExitMethodNamedValue()));
        this.getResultSupplierMap().put(39806, new IntegerChecksumResultRule(new IntegerCacheTamperNamedValue()));
        this.getResultSupplierMap().put(83453977, new AuthResultCodeLongSupplier(new ObfuscatedReflectionStringValue()));
    }

    public NumberResultRegistry() {
        this(ManagedCollectionFactory.createManagedMap());
    }

    public NumberResultRegistry(ManagedMap<Integer, AbstractNumberResultSupplier> agy, IndexedResultResolver<Number, AbstractNumberResultSupplier> ahH) {
        super(agy, ahH);
    }
}
