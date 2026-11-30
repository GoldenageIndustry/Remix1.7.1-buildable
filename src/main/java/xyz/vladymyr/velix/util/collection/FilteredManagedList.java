package xyz.vladymyr.velix.util.collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Predicate;
import xyz.vladymyr.velix.util.function.ResultSupplier2;

public final class FilteredManagedList<E> extends ManagedList<E> implements ResultSupplier2<ManagedList<E>> {
   private List<E> acceptedElements;
   private static int CHECKSUM_CONSTANT;
   private final Predicate<? super E> filterPredicate;
   private List<E> rejectedElements;
   private final ManagedList<E> delegateList;

   public static void validateModification(int integer) {
      CHECKSUM_CONSTANT = integer;
   }

   private boolean testAndRecord(E object) {
      return this.filterPredicate != null
         ? (
            this.filterPredicate.test(object)
               ? (this.acceptedElements != null ? this.acceptedElements.add(object) : true)
               : (this.rejectedElements != null ? !this.rejectedElements.add(object) : false)
         )
         : true;
   }

   public ManagedList<E> asReferencedValue() {
      return this.getDelegate();
   }

   public static int checksumConstant() {
      return 42;
   }

   public static int validateBulkModification() {
      return CHECKSUM_CONSTANT;
   }

   public ManagedList<E> getDelegate() {
      return this.delegateList;
   }

   public FilteredManagedList(ManagedList<E> agv, Predicate<? super E> predicate, boolean boolean3) {
      super(agv.getList());
      this.delegateList = agv;
      this.filterPredicate = predicate;
      if (boolean3) {
         this.acceptedElements = new ArrayList<>();
         this.rejectedElements = new ArrayList<>();
      }
   }

   @Override
   public boolean addAllAt(int integer, Collection<? extends E> collection) {
      validateBulkModification();

      for (Object var5 : collection) {
         if (!this.testAndRecord((E)var5)) {
            return false;
         }
      }

      return super.addAllAt(integer, collection);
   }

   @Override
   public boolean addAll(E... arr) {
      checksumConstant();
      boolean var3 = false;

      for (int var4 = 0; var4 < arr.length; var4++) {
         var3 = this.testAndRecord(arr[var4]);
         if (var3) {
            super.add(arr[var4]);
         }

         if (var4 == arr.length) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void addAt(int integer, E object) {
      if (this.testAndRecord(object)) {
         super.addAt(integer, object);
      }
   }

   public List<E> i() {
      return this.rejectedElements;
   }

   public Predicate<? super E> getFilterPredicate() {
      return this.filterPredicate;
   }

   public List<E> getAcceptedElements() {
      return this.acceptedElements;
   }

   @Override
   public boolean addAll(Collection<? extends E> collection) {
      validateBulkModification();

      for (Object var4 : collection) {
         if (!this.testAndRecord((E)var4)) {
            return false;
         }
      }

      return super.addAll(collection);
   }

   @Override
   public boolean add(E object) {
      return this.testAndRecord(object) ? super.add(object) : false;
   }
}
