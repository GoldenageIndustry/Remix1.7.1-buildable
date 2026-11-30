package optifine;

import java.lang.reflect.Method;
import java.util.ArrayList;
import optifine.Config;
import optifine.Reflector;
import optifine.ReflectorClass;

public class ReflectorMethod {
   private ReflectorClass reflectorClass;
   private String targetMethodName;
   private Class[] targetMethodParameterTypes;
   private boolean checked;
   private Method targetMethod;

   public ReflectorMethod(ReflectorClass reflectorclass, String s) {
      this(reflectorclass, s, (Class[])null, false);
   }

   public ReflectorMethod(ReflectorClass reflectorclass, String s, Class[] aclass) {
      this(reflectorclass, s, aclass, false);
   }

   public ReflectorMethod(ReflectorClass reflectorclass, String s, Class[] aclass, boolean flag) {
      this.reflectorClass = null;
      this.targetMethodName = null;
      this.targetMethodParameterTypes = null;
      this.checked = false;
      this.targetMethod = null;
      this.reflectorClass = reflectorclass;
      this.targetMethodName = s;
      this.targetMethodParameterTypes = aclass;
      if(!flag) {
         Method method = this.getTargetMethod();
      }

   }

   public Method getTargetMethod() {
      if(this.checked) {
         return this.targetMethod;
      } else {
         this.checked = true;
         Class oclass = this.reflectorClass.getTargetClass();
         if(oclass == null) {
            return null;
         } else {
            try {
               if(this.targetMethodParameterTypes == null) {
                  Method[] amethod = getMethods(oclass, this.targetMethodName);
                  if(amethod.length <= 0) {
                     Config.log("(Reflector) Method not present: " + oclass.getName() + "." + this.targetMethodName);
                     return null;
                  }

                  if(amethod.length > 1) {
                     Config.warn("(Reflector) More than one method found: " + oclass.getName() + "." + this.targetMethodName);

                     for(int i = 0; i < amethod.length; ++i) {
                        Method method = amethod[i];
                        Config.warn("(Reflector)  - " + method);
                     }

                     return null;
                  }

                  this.targetMethod = amethod[0];
               } else {
                  this.targetMethod = getMethod(oclass, this.targetMethodName, this.targetMethodParameterTypes);
               }

               if(this.targetMethod == null) {
                  Config.log("(Reflector) Method not present: " + oclass.getName() + "." + this.targetMethodName);
                  return null;
               } else {
                  this.targetMethod.setAccessible(true);
                  return this.targetMethod;
               }
            } catch (Throwable throwable) {
               throwable.printStackTrace();
               return null;
            }
         }
      }
   }

   public boolean exists() {
      return this.checked?this.targetMethod != null:this.getTargetMethod() != null;
   }

   public Class getReturnType() {
      Method method = this.getTargetMethod();
      return method == null?null:method.getReturnType();
   }

   public void deactivate() {
      this.checked = true;
      this.targetMethod = null;
   }

   public static Method getMethod(Class oclass, String s, Class[] aclass) {
      Method[] amethod = oclass.getDeclaredMethods();

      for(int i = 0; i < amethod.length; ++i) {
         Method method = amethod[i];
         if(method.getName().equals(s)) {
            Class[] aclass1 = method.getParameterTypes();
            if(Reflector.matchesTypes(aclass, aclass1)) {
               return method;
            }
         }
      }

      return null;
   }

   public static Method[] getMethods(Class oclass, String s) {
      ArrayList arraylist = new ArrayList();
      Method[] amethod = oclass.getDeclaredMethods();

      for(int i = 0; i < amethod.length; ++i) {
         Method method = amethod[i];
         if(method.getName().equals(s)) {
            arraylist.add(method);
         }
      }

      Method[] amethod1 = (Method[])((Method[])arraylist.toArray(new Method[arraylist.size()]));
      return amethod1;
   }
}
