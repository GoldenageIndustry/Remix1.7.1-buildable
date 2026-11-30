package xyz.vladymyr.velix.http;

import net.minecraft.entity.Entity;
import xyz.vladymyr.velix.util.NamedValueEntry;

public class InvalidResourceIdentifierException extends IllegalArgumentException {
   private static Entity[] EMPTY_ENTITY_ARRAY;

   public InvalidResourceIdentifierException(NamedValueEntry aiv, Throwable throwable) {
      super(String.format("Resource [%s] must have a valid identifier:%s. ex:%s", aiv.getValue(), aiv.getName(), throwable));
      getEmptyEntityArray();
   }

   public static void setEmptyEntityArray(Entity[] arr) {
      EMPTY_ENTITY_ARRAY = arr;
   }

   public static Entity[] getEmptyEntityArray() {
      return EMPTY_ENTITY_ARRAY;
   }

   public InvalidResourceIdentifierException(NamedValueEntry aiv) {
      super(String.format("Resource [%s] must have a valid identifier:%s", aiv.getValue()));
      getEmptyEntityArray();
   }

   static {
      setEmptyEntityArray(null);
   }
}
