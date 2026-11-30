package net.minecraft.util;

import net.minecraft.util.RegistrySimple;

public class RegistryDefaulted<K, V> extends RegistrySimple<K, V> {
   private final V defaultObject;

   public RegistryDefaulted(V defaultObjectIn) {
      this.defaultObject = defaultObjectIn;
   }

   public V getObject(K name) {
      Object object = super.getObject(name);
      return (V)(object == null?this.defaultObject:object);
   }
}
