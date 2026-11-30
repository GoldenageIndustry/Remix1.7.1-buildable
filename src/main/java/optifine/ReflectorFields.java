package optifine;

import optifine.ReflectorClass;
import optifine.ReflectorField;

public class ReflectorFields {
   private ReflectorClass reflectorClass;
   private Class fieldType;
   private int fieldCount;
   private ReflectorField[] reflectorFields;

   public ReflectorFields(ReflectorClass reflectorclass, Class oclass, int i) {
      this.reflectorClass = reflectorclass;
      this.fieldType = oclass;
      if(reflectorclass.exists()) {
         if(oclass != null) {
            this.reflectorFields = new ReflectorField[i];

            for(int j = 0; j < this.reflectorFields.length; ++j) {
               this.reflectorFields[j] = new ReflectorField(reflectorclass, oclass, j);
            }

         }
      }
   }

   public ReflectorClass getReflectorClass() {
      return this.reflectorClass;
   }

   public Class getFieldType() {
      return this.fieldType;
   }

   public int getFieldCount() {
      return this.fieldCount;
   }

   public ReflectorField getReflectorField(int i) {
      return i >= 0 && i < this.reflectorFields.length?this.reflectorFields[i]:null;
   }
}
