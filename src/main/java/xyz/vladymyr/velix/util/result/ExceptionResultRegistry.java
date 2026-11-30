package xyz.vladymyr.velix.util.result;

import xyz.vladymyr.velix.auth.ValidationExceptionIndexedCollection;
import xyz.vladymyr.velix.auth.rule.HttpExceptionResultRule;
import xyz.vladymyr.velix.auth.rule.ValidationExceptionResultRule;
import xyz.vladymyr.velix.http.HttpExceptionIndexedCollection;
import xyz.vladymyr.velix.security.IntegerCacheTamperNamedValue;
import xyz.vladymyr.velix.util.DecompilationFailedStringNamedValue;
import xyz.vladymyr.velix.util.IndexedResultRegistry;
import xyz.vladymyr.velix.util.collection.IndexedResultResolver;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedMap;
import xyz.vladymyr.velix.util.function.AbstractExceptionResultSupplier;

public class ExceptionResultRegistry extends IndexedResultRegistry<AbstractExceptionResultSupplier, Exception> {
    public ExceptionResultRegistry() {
        this(ManagedCollectionFactory.createManagedMap());
    }

    public ExceptionResultRegistry(
        ManagedMap<Integer, AbstractExceptionResultSupplier> agy, IndexedResultResolver<Exception, AbstractExceptionResultSupplier> ahH
    ) {
        super(agy, ahH);
    }

    public ExceptionResultRegistry(ManagedMap<Integer, AbstractExceptionResultSupplier> agy) {
        this(agy, (IndexedResultResolver) new ExceptionResultResolver(new xyz.vladymyr.velix.util.collection.IndexedCollection[] { new HttpExceptionIndexedCollection(), new ValidationExceptionIndexedCollection() }));
        this.getResultSupplierMap().put(7473453, new HttpExceptionResultRule(new IntegerCacheTamperNamedValue()));
        this.getResultSupplierMap().put(10924712, new ValidationExceptionResultRule(new DecompilationFailedStringNamedValue()));
    }
}
