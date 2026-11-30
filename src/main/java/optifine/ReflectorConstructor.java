package optifine;

import java.lang.reflect.Constructor;
import optifine.Config;
import optifine.Reflector;
import optifine.ReflectorClass;

public class ReflectorConstructor {
   private ReflectorClass reflectorClass = null;
   private Class[] parameterTypes = null;
   private boolean checked = false;
   private Constructor targetConstructor = null;

   public ReflectorConstructor(ReflectorClass reflectorclass, Class[] aclass) {
      this.reflectorClass = reflectorclass;
      this.parameterTypes = aclass;
      Constructor constructor = this.getTargetConstructor();
   }

   public Constructor getTargetConstructor() {
      if(this.checked) {
         return this.targetConstructor;
      } else {
         this.checked = true;
         Class oclass = this.reflectorClass.getTargetClass();
         if(oclass == null) {
            return null;
         } else {
            try {
               this.targetConstructor = findConstructor(oclass, this.parameterTypes);
               if(this.targetConstructor == null) {
                  Config.dbg("(Reflector) Constructor not present: " + oclass.getName() + ", params: " + Config.arrayToString((Object[])this.parameterTypes));
               }

               if(this.targetConstructor != null) {
                  this.targetConstructor.setAccessible(true);
               }
            } catch (Throwable throwable) {
               throwable.printStackTrace();
            }

            return this.targetConstructor;
         }
      }
   }

   private static Constructor findConstructor(Class oclass, Class[] aclass) {
      Constructor[] aconstructor = oclass.getDeclaredConstructors();

      for(int i = 0; i < aconstructor.length; ++i) {
         Constructor constructor = aconstructor[i];
         Class[] aclass1 = constructor.getParameterTypes();
         if(Reflector.matchesTypes(aclass, aclass1)) {
            return constructor;
         }
      }

      return null;
   }

   public boolean exists() {
      return this.checked?this.targetConstructor != null:this.getTargetConstructor() != null;
   }

   public void deactivate() {
      this.checked = true;
      this.targetConstructor = null;
   }
}
