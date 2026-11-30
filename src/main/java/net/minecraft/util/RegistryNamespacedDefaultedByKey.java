package net.minecraft.util;

import net.minecraft.util.RegistryNamespaced;
import org.apache.commons.lang3.Validate;

public class RegistryNamespacedDefaultedByKey<K, V> extends RegistryNamespaced<K, V> {
   private final K defaultValueKey;
   private V defaultValue;

   public RegistryNamespacedDefaultedByKey(K p_i46017_1_) {
      this.defaultValueKey = p_i46017_1_;
   }

   public void register(int id, K p_177775_2_, V p_177775_3_) {
      if(this.defaultValueKey.equals(p_177775_2_)) {
         this.defaultValue = p_177775_3_;
      }

      super.register(id, p_177775_2_, p_177775_3_);
   }

   public void validateKey() {
      Validate.notNull(this.defaultValueKey);
   }

   public V getObject(K name) {
      Object object = super.getObject(name);
      return (V)(object == null?this.defaultValue:object);
   }

   public V getObjectById(int id) {
      Object object = super.getObjectById(id);
      return (V)(object == null?this.defaultValue:object);
   }
}
