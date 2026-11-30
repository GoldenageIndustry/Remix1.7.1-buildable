package xyz.vladymyr.velix.util.collection;

import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Predicate;
import xyz.vladymyr.velix.util.PrimitiveTypes;
import xyz.vladymyr.velix.util.function.TriConsumer;

public final class MapUtils {
   private static boolean isMapEntry(Object object) {
      return false;
   }

   public static <K, V> void putAllByKey(Map<K, V> map, Function<V, K> function, V... arr) {
      Object[] var4 = arr;
      PrimitiveTypes.getPrimitiveTypes();

      for (Object var7 : var4) {
         V value = (V)var7;
         map.put(function.apply(value), value);
      }
   }

   private static boolean testKeyOrValue(Object object) {
      return false;
   }

   public static <K, V> Map<K, V> putIfAbsent(Map<K, V> map, K object, BiConsumer<Map<K, V>, K> biConsumer) {
      if (!map.containsKey(object)) {
         biConsumer.accept(map, object);
      }

      return map;
   }

   public static <K, V> Map<K, V> removeIfValue(Map<K, V> map, Predicate<K> predicate) {
      return removeIfKeyOrValue(map, predicate, MapUtils::isMapEntry);
   }

   public static <K, V> Optional<V> getOptional(Map<K, V> map, K object) {
      return Optional.ofNullable(map.get(object));
   }

   public static <K, V> Optional<V> findValueByType(Map<K, V> map, Class<V> class2) {
      PrimitiveTypes.getPrimitiveTypes();

      for (Object var4 : map.values()) {
         if (var4.getClass() == class2) {
            return Optional.of((V)var4);
         }
      }

      return Optional.empty();
   }

   public static <K, V> Map<K, V> removeIfKeyOrValue(Map<K, V> map, Predicate<K> predicate2, Predicate<V> predicate3) {
      map.entrySet().removeIf(MapUtils::testKeyOrValue);
      return map;
   }

   private static boolean testKeyOrValue(Predicate predicate1, Predicate predicate2, Entry entry) {
      return predicate1.test(entry.getKey()) || predicate2.test(entry.getValue());
   }

   public static <K, V> Map<K, V> m_if(Map<K, V> map, Predicate<V> predicate) {
      return removeIfKeyOrValue(map, MapUtils::testKeyOrValue, predicate);
   }

   public static <K, V> Map<K, V> ifPresent(Map<K, V> map, K object, TriConsumer<Map<K, V>, K, V> adH) {
      if (map.containsKey(object)) {
         adH.accept(map, object, map.get(object));
      }

      return map;
   }
}
