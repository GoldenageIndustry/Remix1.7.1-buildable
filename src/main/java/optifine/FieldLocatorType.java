package optifine;

import java.lang.reflect.Field;
import optifine.Config;
import optifine.IFieldLocator;
import optifine.ReflectorClass;

public class FieldLocatorType implements IFieldLocator {
   private ReflectorClass reflectorClass;
   private Class targetFieldType;
   private int targetFieldIndex;

   public FieldLocatorType(ReflectorClass reflectorclass, Class oclass) {
      this(reflectorclass, oclass, 0);
   }

   public FieldLocatorType(ReflectorClass reflectorclass, Class oclass, int i) {
      this.reflectorClass = null;
      this.targetFieldType = null;
      this.reflectorClass = reflectorclass;
      this.targetFieldType = oclass;
      this.targetFieldIndex = i;
   }

   public Field getField() {
      Class oclass = this.reflectorClass.getTargetClass();
      if(oclass == null) {
         return null;
      } else {
         try {
            Field[] afield = oclass.getDeclaredFields();
            int i = 0;

            for(int j = 0; j < afield.length; ++j) {
               Field field = afield[j];
               if(field.getType() == this.targetFieldType) {
                  if(i == this.targetFieldIndex) {
                     field.setAccessible(true);
                     return field;
                  }

                  ++i;
               }
            }

            Config.log("(Reflector) Field not present: " + oclass.getName() + ".(type: " + this.targetFieldType + ", index: " + this.targetFieldIndex + ")");
            return null;
         } catch (SecurityException securityexception) {
            securityexception.printStackTrace();
            return null;
         } catch (Throwable throwable) {
            throwable.printStackTrace();
            return null;
         }
      }
   }
}
