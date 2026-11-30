package xyz.vladymyr.velix.util.collection;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Predicate;
import xyz.vladymyr.velix.util.function.ResultSupplier2;

public final class FilteredLazyMap<K, V> extends ManagedMap<K, V> implements ResultSupplier2<ManagedMap<K, V>> {
   private final Predicate<? super V> valuePredicate;
   private final ManagedMap<K, V> delegateMap;
   private final Predicate<? super K> keyPredicate;
   private Map<K, V> acceptedEntries;
   private static String DEBUG_TAG;
   private Map<K, V> rejectedEntries;

   public FilteredLazyMap(ManagedMap<K, V> agy, Predicate<? super K> predicate2, Predicate<? super V> predicate3, boolean boolean4) {
      super(agy.get());
      getDebugTag();
      this.delegateMap = agy;
      this.keyPredicate = predicate2;
      this.valuePredicate = predicate3;
      if (boolean4) {
         this.acceptedEntries = new HashMap<>();
         this.rejectedEntries = new HashMap<>();
      }
   }

   public static String getDebugTag() {
      return DEBUG_TAG;
   }

   public Predicate<? super K> getKeyPredicate() {
      return this.keyPredicate;
   }

   public static void setDebugTag(String string) {
      DEBUG_TAG = string;
   }

   @Override
   public V put(K object1, V object2) {
      return !this.testAndRecord(object1, object2) ? null : super.put(object1, object2);
   }

   public ManagedMap<K, V> getDelegate() {
      return this.delegateMap;
   }

   private boolean testAndRecord(K object1, V object2) {
      boolean var3 = this.valuePredicate != null ? this.valuePredicate.test(object2) : true;
      boolean var4 = this.keyPredicate != null ? this.keyPredicate.test(object1) : true;
      if (var4 && var3) {
         if (this.acceptedEntries != null) {
            this.acceptedEntries.put(object1, object2);
         }

         return true;
      } else {
         if (this.rejectedEntries != null) {
            this.rejectedEntries.put(object1, object2);
         }

         return false;
      }
   }

   @Override
   public void putAll(Map<? extends K, ? extends V> map) {
      getDebugTag();

      for (Entry var4 : map.entrySet()) {
         if (!this.testAndRecord((K)var4.getKey(), (V)var4.getValue())) {
            return;
         }
      }

      super.putAll(map);
   }

   public ManagedMap<K, V> asReferencedValue() {
      return this.getDelegate();
   }

   public Predicate<? super V> getValuePredicate() {
      return this.valuePredicate;
   }
}
