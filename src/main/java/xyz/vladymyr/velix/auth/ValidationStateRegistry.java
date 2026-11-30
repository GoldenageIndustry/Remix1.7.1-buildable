package xyz.vladymyr.velix.auth;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import xyz.vladymyr.velix.util.net.AbstractPacketHandlerRegistry;
import xyz.vladymyr.velix.util.net.PacketId;

public final class ValidationStateRegistry extends AbstractPacketHandlerRegistry {
   public ValidationState getByPacketId(int integer) {
      ValidationState.getEnumName();
      Map var3 = this.getHandlerMap();

      for (Object _obj_14 : var3.entrySet()) {
         Entry var5 = (Entry)_obj_14;
         if (((PacketId)var5.getKey()).getPacketId() == integer) {
            return (ValidationState)var5.getValue();
         }
      }

      return null;
   }

   public ValidationState getByClassHash(Class<?> class1) {
      ValidationState.getEnumName();
      Map var3 = this.getHandlerMap();

      for (Object _obj_27 : var3.entrySet()) {
         Entry var5 = (Entry)_obj_27;
         if (((PacketId)var5.getKey()).getPacketId() == class1.hashCode()) {
            return (ValidationState)var5.getValue();
         }
      }

      return null;
   }

   public ValidationState getByExceptionClass(Class<? extends Exception> class1) {
      ValidationState.getEnumName();
      Map var3 = this.getHandlerMap();

      for (Object _obj_40 : var3.entrySet()) {
         Entry var5 = (Entry)_obj_40;
         if (((ValidationState)var5.getValue()).getExceptionClass() == class1) {
            return (ValidationState)var5.getValue();
         }
      }

      return null;
   }

   public ValidationStateRegistry() {
      super(new HashMap<>());
      ValidationState.getEnumName();
      ValidationState[] var2 = ValidationState.values();

      for (int var3 = 0; var3 < var2.length; var3++) {
         ValidationState var4 = var2[var3];
         this.getHandlerMap().put(var4::getExceptionHashCode, var4);
      }
   }
}
