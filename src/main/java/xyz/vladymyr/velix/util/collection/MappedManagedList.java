package xyz.vladymyr.velix.util.collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;
import xyz.vladymyr.velix.util.function.ResultSupplier2;

public class MappedManagedList<A, B> extends ManagedList<B> implements ResultSupplier2<ManagedList<B>> {
   private Function<B, A> outboundMapper;
   private ManagedList<B> delegateList;
   private Function<A, B> inboundMapper;

   public ManagedList<B> asReferencedValue() {
      return this.getDelegate();
   }

   public List<A> toExternalList() {
      ArrayList var1 = new ArrayList();
      this.getList().stream().forEach(object -> this.collectExternalMapped(var1, object));
      return var1;
   }

   private void collectMapped(List list, Object object) {
      list.add(this.toInternal((A)object));
   }

   public boolean addAllMappedAt(int integer, Collection<? extends A> collection) {
      FilteredManagedList.validateBulkModification();
      ArrayList var4 = new ArrayList();
      collection.stream().forEach(object -> this.collectInboundMapped(var4, object));
      return super.addAllAt(integer, var4);
   }

   public MappedManagedList(ManagedList<B> agv, Function<A, B> function2, Function<B, A> function3) {
      super(agv.getList());
      FilteredManagedList.checksumConstant();
      this.delegateList = agv;
      this.inboundMapper = function2;
      this.outboundMapper = function3;
   }

   public void addMappedAt(int integer, A object) {
      super.addAt(integer, this.toInternal(object));
   }

   private void collectInboundMapped(List list, Object object) {
      list.add(this.toInternal((A)object));
   }

   public boolean addMapped(A object) {
      return this.add(this.toInternal(object));
   }

   private void collectExternalMapped(List list, Object object) {
      list.add(this.toExternal((B)object));
   }

   private B toInternal(A object) {
      if (this.inboundMapper == null) {
         throw new NullPointerException("The function that converts given element into another can't be null.");
      } else {
         return this.inboundMapper.apply(object);
      }
   }

   public boolean addAllMapped(Collection<? extends A> collection) {
      ArrayList var2 = new ArrayList();
      collection.stream().forEach(object -> this.collectMapped(var2, object));
      return super.addAll(var2);
   }

   private A toExternal(B object) {
      if (this.outboundMapper == null) {
         throw new NullPointerException("The function that converts given element into another can't be null.");
      } else {
         return this.outboundMapper.apply(object);
      }
   }

   public Function<A, B> getOutboundMapper() {
      return this.inboundMapper;
   }

   public void addMappedElements(A... arr) {
      FilteredManagedList.validateBulkModification();

      for (Object var6 : arr) {
         super.add(this.toInternal((A)var6));
      }
   }

   public Function<A, B> getInboundMapper() {
      return this.inboundMapper;
   }

   public ManagedList<B> getDelegate() {
      return this.delegateList;
   }
}
