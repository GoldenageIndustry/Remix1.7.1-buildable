package optifine;

import optifine.Config;
import optifine.ReflectorField;
import optifine.ReflectorMethod;

public class ReflectorClass {
   private String targetClassName;
   private boolean checked;
   private Class targetClass;

   public ReflectorClass(String s) {
      this(s, false);
   }

   public ReflectorClass(String s, boolean flag) {
      this.targetClassName = null;
      this.checked = false;
      this.targetClass = null;
      this.targetClassName = s;
      if(!flag) {
         Class oclass = this.getTargetClass();
      }

   }

   public ReflectorClass(Class oclass) {
      this.targetClassName = null;
      this.checked = false;
      this.targetClass = null;
      this.targetClass = oclass;
      this.targetClassName = oclass.getName();
      this.checked = true;
   }

   public Class getTargetClass() {
      if(this.checked) {
         return this.targetClass;
      } else {
         this.checked = true;

         try {
            this.targetClass = Class.forName(this.targetClassName);
         } catch (ClassNotFoundException var2) {
            Config.log("(Reflector) Class not present: " + this.targetClassName);
         } catch (Throwable throwable) {
            throwable.printStackTrace();
         }

         return this.targetClass;
      }
   }

   public boolean exists() {
      return this.getTargetClass() != null;
   }

   public String getTargetClassName() {
      return this.targetClassName;
   }

   public boolean isInstance(Object object) {
      return this.getTargetClass() == null?false:this.getTargetClass().isInstance(object);
   }

   public ReflectorField makeField(String s) {
      return new ReflectorField(this, s);
   }

   public ReflectorMethod makeMethod(String s) {
      return new ReflectorMethod(this, s);
   }

   public ReflectorMethod makeMethod(String s, Class[] aclass) {
      return new ReflectorMethod(this, s, aclass);
   }

   public ReflectorMethod makeMethod(String s, Class[] aclass, boolean flag) {
      return new ReflectorMethod(this, s, aclass, flag);
   }
}
