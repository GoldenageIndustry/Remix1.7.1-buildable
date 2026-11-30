package xyz.vladymyr.velix.util.collection;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Optional;
import xyz.vladymyr.velix.auth.VelixLicenseException;
import xyz.vladymyr.velix.util.IllegalReflectionException;

public abstract class ManagedCollection<E> extends ReferencedValue<Collection<E>> {
   private static String description;

   public Collection<E> setCollection(Collection<E> collection) {
      return this.set(collection);
   }

   public boolean isNull() {
      return this.get() == null;
   }

   public boolean isEmpty() {
      return this.get().isEmpty();
   }

   public ManagedCollection(Collection<E> collection) {
      super(collection);
   }

   public boolean remove(E object) {
      return this.get().remove(object);
   }

   public Object[] toObjectArray() {
      return this.get().toArray();
   }

   public <E> E[] toArray(E[] arr) {
      return this.get().toArray(arr);
   }

   public boolean addAll(E... arr) {
      return Collections.addAll(this.get(), arr);
   }

   public boolean retainAll(Collection<?> collection) {
      return this.get().retainAll(collection);
   }

   public boolean add(E object) {
      return this.get().add(object);
   }

   public void clear() {
      this.get().clear();
   }

   public boolean removeAll(Collection<?> collection) {
      return this.get().removeAll(collection);
   }

   @Override
   public void close() throws IllegalReflectionException {
   }

   public Iterator<E> iterator() {
      return this.get().iterator();
   }

   public Collection<E> unmodifiableView() {
      return Collections.unmodifiableCollection(this.get());
   }

   public static void setDescription(String string) {
      description = string;
   }

   public boolean addAll(Collection<? extends E> collection) {
      return this.get().addAll(collection);
   }

   public static String requireMutable() {
      return description;
   }

   @Override
   public void validate() throws VelixLicenseException {
   }

   public int size() {
      return this.get().size();
   }

   public Optional<E> findByType(Class<? extends E> class1) {
      requireMutable();

      for (Object var4 : this.get()) {
         if (var4.getClass() == class1) {
            return Optional.of((E)var4);
         }
      }

      return Optional.empty();
   }

   public boolean containsAll(Collection<?> collection) {
      return this.get().containsAll(collection);
   }
}
