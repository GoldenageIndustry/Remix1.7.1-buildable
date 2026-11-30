package xyz.vladymyr.velix.util.collection;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;

public final class ManagedCollectionFactory {
   public static final <E> FilteredManagedList<E> createFilteredList(List<E> list, Predicate<E> predicate) {
      return createFilteredList(list, predicate, false);
   }

   public static final <K, V> FilteredLazyMap<K, V> createFilteredMap(Predicate<K> predicate1, Predicate<V> predicate2, boolean boolean3) {
      return new FilteredLazyMap<>(createManagedMap(), predicate1, predicate2, boolean3);
   }

   public static final <A, B> MappedManagedList<A, B> createMappedList(Function<A, B> function1, Function<B, A> function2) {
      return new MappedManagedList<>(createManagedList(), function1, function2);
   }

   public static final <K, V> FilteredLazyMap<K, V> createFilteredMap(Predicate<K> predicate1, Predicate<V> predicate2) {
      return createFilteredMap(predicate1, predicate2, false);
   }

   public static final <K, V> FilteredLazyMap<K, V> createFilteredMap(Map<K, V> map, Predicate<K> predicate2, Predicate<V> predicate3) {
      return createFilteredMap(map, predicate2, predicate3, false);
   }

   public static final <E> ManagedList<E> createManagedList() {
      return new ManagedList<>();
   }

   public static final <K, V> FilteredLazyMap<K, V> createFilteredMap(Map<K, V> map, Predicate<K> predicate2, Predicate<V> predicate3, boolean boolean4) {
      return new FilteredLazyMap<>(wrapManagedMap(map), predicate2, predicate3, boolean4);
   }

   public static final <E> FilteredManagedList<E> createFilteredList(List<E> list, Predicate<E> predicate, boolean boolean3) {
      return new FilteredManagedList<>(wrapManagedList(list), predicate, boolean3);
   }

   public static final <E> FilteredManagedList<E> createFilteredList(Predicate<E> predicate) {
      return new FilteredManagedList<>(createManagedList(), predicate, false);
   }

   public static final <E> ManagedList<E> wrapManagedList(List<E> list) {
      return new ManagedList<>(list);
   }

   public static final <K, V> ManagedMap<K, V> createManagedMap() {
      return new ManagedMap<>();
   }

   public static final <K, V> ManagedMap<K, V> wrapManagedMap(Map<K, V> map) {
      return new ManagedMap<>(map);
   }

   public static final <E> FilteredManagedList<E> createFilteredList(Predicate<E> predicate, boolean boolean2) {
      return new FilteredManagedList<>(createManagedList(), predicate, boolean2);
   }

   public static final <A, B> MappedManagedList<A, B> createMappedList(List<B> list, Function<A, B> function2, Function<B, A> function3) {
      return new MappedManagedList<>(wrapManagedList(list), function2, function3);
   }
}
