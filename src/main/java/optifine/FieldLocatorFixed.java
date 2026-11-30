package optifine;

import java.lang.reflect.Field;
import optifine.IFieldLocator;

public class FieldLocatorFixed implements IFieldLocator {
   private Field field;

   public FieldLocatorFixed(Field fieldx) {
      this.field = fieldx;
   }

   public Field getField() {
      return this.field;
   }
}
