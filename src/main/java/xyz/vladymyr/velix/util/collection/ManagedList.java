package xyz.vladymyr.velix.util.collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import java.util.Optional;
import xyz.vladymyr.velix.auth.VelixLicenseException;
import xyz.vladymyr.velix.util.IllegalReflectionException;

public class ManagedList<E> extends ManagedCollection<E> {
   public Collection<E> get() {
      return this.getList();
   }

   public E getAt(int integer) {
      return this.getList().get(integer);
   }

   public void ensureBackingList() {
      this.setCollection(!this.isNull() ? this.getList() : new ArrayList<>());
   }

   public ManagedList() {
      super(new ArrayList<>());
      this.setList(this.getList());
   }

   public ListIterator<E> listIteratorAt(int integer) {
      return this.getList().listIterator(integer);
   }

   public ManagedList(List<E> list) {
      super(list);
      this.setList(list);
   }

   public Optional<E> getOptionalAt(int integer) {
      return Optional.ofNullable(this.getList().get(integer));
   }

   public <T extends E> Optional<T> findFirstByType(Class<T> class1) {
      ManagedCollection.requireMutable();

      for (Object var4 : this.getList()) {
         if (var4.getClass() == class1) {
            return Optional.of((T)var4);
         }
      }

      return Optional.empty();
   }

   @Override
   public void close() throws IllegalReflectionException {
      this.detach();
   }

   public int lastIndexOf(E object) {
      return this.getList().lastIndexOf(object);
   }

   @Override
   public void validate() throws VelixLicenseException {
      this.ensureBackingList();
   }

   public List<E> tZ() {
      return Collections.unmodifiableList(this.getList());
   }

   public List<E> setList(List<E> list) {
      return (List<E>)super.set(list);
   }

   public int indexOf(E object) {
      return this.getList().indexOf(object);
   }

   public List<E> getList() {
      return (List<E>)super.get();
   }

   public boolean addAllAt(int integer, Collection<? extends E> collection) {
      return this.getList().addAll(integer, collection);
   }

   public void addAt(int integer, E object) {
      this.getList().add(integer, object);
   }

   public ListIterator<E> listIterator() {
      return this.getList().listIterator();
   }

   public E removeAt(int integer) {
      return this.getList().remove(integer);
   }

   public void detach() {
      this.setCollection(null);
   }

   public E setAt(int integer, E object) {
      return this.getList().set(integer, object);
   }
}
