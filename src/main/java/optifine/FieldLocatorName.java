package optifine;

import java.lang.reflect.Field;
import optifine.Config;
import optifine.IFieldLocator;
import optifine.ReflectorClass;

public class FieldLocatorName implements IFieldLocator {
   private ReflectorClass reflectorClass = null;
   private String targetFieldName = null;

   public FieldLocatorName(ReflectorClass reflectorclass, String s) {
      this.reflectorClass = reflectorclass;
      this.targetFieldName = s;
   }

   public Field getField() {
      Class oclass = this.reflectorClass.getTargetClass();
      if(oclass == null) {
         return null;
      } else {
         try {
            Field field = this.getDeclaredField(oclass, this.targetFieldName);
            field.setAccessible(true);
            return field;
         } catch (NoSuchFieldException var3) {
            Config.log("(Reflector) Field not present: " + oclass.getName() + "." + this.targetFieldName);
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

   private Field getDeclaredField(Class oclass, String s) throws NoSuchFieldException {
      Field[] afield = oclass.getDeclaredFields();

      for(int i = 0; i < afield.length; ++i) {
         Field field = afield[i];
         if(field.getName().equals(s)) {
            return field;
         }
      }

      if(oclass == Object.class) {
         throw new NoSuchFieldException(s);
      } else {
         return this.getDeclaredField(oclass.getSuperclass(), s);
      }
   }
}
