package xyz.vladymyr.velix.util.collection;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import xyz.vladymyr.velix.auth.VelixLicenseException;
import xyz.vladymyr.velix.util.IllegalReflectionException;

public class ManagedMap<K, V> extends ReferencedValue<Map<K, V>> {
   public Map<K, V> unmodifiableMap() {
      return Collections.unmodifiableMap(this.get());
   }

   public Collection<V> values() {
      return Collections.unmodifiableCollection(this.get().values());
   }

   public ManagedMap() {
      this(new HashMap<>());
   }

   public boolean isNull() {
      return this.get() == null;
   }

   public ManagedMap(Map<K, V> map) {
      super(map);
   }

   public Optional<V> findValue(K object) {
      return Optional.ofNullable(this.get().get(object));
   }

   public boolean removeEntry(K object1, V object2) {
      return this.get().remove(object1, object2);
   }

   public V remove(K object) {
      return this.get().remove(object);
   }

   public V get(K object) {
      return this.get().get(object);
   }

   @Override
   public void validate() throws VelixLicenseException {
      this.ensureInitialized();
   }

   public V put(K object1, V object2) {
      return this.get().put(object1, object2);
   }

   public <T extends V> Optional<T> findByType(Class<T> class1) {
      ManagedCollection.requireMutable();

      for (Object var4 : this.values()) {
         if (var4.getClass() == class1) {
            return Optional.of((T)var4);
         }
      }

      return Optional.empty();
   }

   public void putAll(Map<? extends K, ? extends V> map) {
      this.get().putAll(map);
   }

   public void detach() {
      this.set(null);
   }

   public boolean containsValue(V object) {
      return this.get().containsValue(object);
   }

   public void clear() {
      this.get().clear();
   }

   @Override
   public void close() throws IllegalReflectionException {
      this.detach();
   }

   public boolean containsKey(K object) {
      return this.get().containsKey(object);
   }

   public void putAllByKey(Function<V, K> function, V... arr) {
      ManagedCollection.requireMutable();

      for (V var7 : arr) {
         this.put(function.apply(var7), var7);
      }
   }

   public Set<K> keySet() {
      return Collections.unmodifiableSet(this.get().keySet());
   }

   public void ensureInitialized() {
      this.set(!this.isNull() ? this.get() : new HashMap<>());
   }
}
