package xyz.vladymyr.velix.util;

import xyz.vladymyr.velix.auth.LazyAuthResultCodeObject;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedList;

public class LazyNamedObject<T> extends NamedObject<T> {
   private T cachedValue;
   private boolean initialized;
   public static final ManagedList<LazyAuthResultCodeObject> TRACKED_LAZY_VALUES = ManagedCollectionFactory.createManagedList();

   @Override
   public T cy() {
      if (this.initialized) {
         return this.cachedValue;
      }

      this.initialized = true;
      if (this instanceof LazyAuthResultCodeObject) {
         TRACKED_LAZY_VALUES.add((LazyAuthResultCodeObject)this);
      }

      return (T)super.cy();
   }

   public LazyNamedObject(T object1, T object2, String string) {
      super(object1, string);
      this.cachedValue = object2;
   }
}
