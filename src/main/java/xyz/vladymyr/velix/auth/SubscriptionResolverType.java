package xyz.vladymyr.velix.auth;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import xyz.vladymyr.velix.crypto.LazyKeyResolver;
import xyz.vladymyr.velix.util.IndexedResultRegistry;
import xyz.vladymyr.velix.util.VelixTaskScheduler;
import xyz.vladymyr.velix.util.collection.IndexedArrayList;
import xyz.vladymyr.velix.util.collection.IndexedValueMatcher;
import xyz.vladymyr.velix.util.collection.ResultSupplier;
import xyz.vladymyr.velix.util.function.IndexedResultSupplier;
import xyz.vladymyr.velix.util.result.EnumResultRegistry;
import xyz.vladymyr.velix.util.result.ExceptionResultRegistry;
import xyz.vladymyr.velix.util.result.NumberResultRegistry;
import xyz.vladymyr.velix.util.result.StringResultRegistry;

public enum SubscriptionResolverType implements Serializable {
   NUMBER_MANAGER(null),
   INSTANCE(Enum.class, new EnumResultRegistry()),
   ENUM_MANAGER(Exception.class, new ExceptionResultRegistry()),
   VALUES(Number.class, new NumberResultRegistry()),
   STRING_MANAGER(String.class, new StringResultRegistry());

   private final IndexedArrayList<IndexedResultRegistry> resolverList;
   private static final SubscriptionResolverType[] bXY = new SubscriptionResolverType[]{NUMBER_MANAGER, INSTANCE, ENUM_MANAGER, VALUES, STRING_MANAGER};
   public static ResultSupplier COMBINED_LAZY_VALUE_SUPPLIER;
   private final Class<?> managedClass;
   private final VelixTaskScheduler taskScheduler = new VelixTaskScheduler();
   private static LazyKeyResolver keyResolver;
   public static ResultSupplier ENUM_EXCEPTION_VALUE_SUPPLIER;
   public static ResultSupplier MIXED_TYPE_VALUE_SUPPLIER;
   private static final Map<Class<?>, IndexedArrayList<IndexedResultRegistry>> RESOLVERS_BY_CLASS = new HashMap<>();

   public void scheduleResolverRefresh() {
      IndexedResultRegistry.getResultKeys();
      this.taskScheduler.schedule(new LazyKeyResolutionTask(this));
   }

   public IndexedArrayList<IndexedResultRegistry> getResolverList() {
      return this.resolverList;
   }

   public LazyKeyResolver getKeyResolver() {
      return keyResolver;
   }

   public static IndexedArrayList<IndexedResultRegistry> getResolversForClass(Class<?> class1) {
      return RESOLVERS_BY_CLASS.get(class1);
   }

   SubscriptionResolverType(Class<?> class3, IndexedResultRegistry... arr) {
      this.managedClass = class3;
      this.resolverList = new IndexedArrayList<>(arr);
   }

   public Class<?> getManagedClass() {
      return this.managedClass;
   }

   static {
      for (SubscriptionResolverType var11 : values()) {
         RESOLVERS_BY_CLASS.put(var11.managedClass, new IndexedArrayList<>(var11.resolverList.asList()));
      }

      ENUM_EXCEPTION_VALUE_SUPPLIER = new IndexedResultSupplier(
         new IndexedValueMatcher(Enum.class, 102947), new IndexedValueMatcher(Exception.class, 7473453, 10924712)
      );
      COMBINED_LAZY_VALUE_SUPPLIER = new IndexedResultSupplier(
         new IndexedValueMatcher(String.class, 982986),
         new IndexedValueMatcher(Enum.class, 102947),
         new IndexedValueMatcher(Number.class, 90342634, 39806, 19034),
         new IndexedValueMatcher(Exception.class, 10924712)
      );
      MIXED_TYPE_VALUE_SUPPLIER = new IndexedResultSupplier(
         new IndexedValueMatcher(Enum.class, 102947),
         new IndexedValueMatcher(Exception.class, 10924712),
         new IndexedValueMatcher(Number.class, 83453977, 39806, 90342634)
      );
      keyResolver = new LazyKeyResolver(ENUM_EXCEPTION_VALUE_SUPPLIER);
   }
}
