package optifine;

import java.lang.reflect.Field;
import optifine.FieldLocatorFixed;
import optifine.FieldLocatorName;
import optifine.FieldLocatorType;
import optifine.IFieldLocator;
import optifine.Reflector;
import optifine.ReflectorClass;

public class ReflectorField {
   private IFieldLocator fieldLocator;
   private boolean checked;
   private Field targetField;

   public ReflectorField(ReflectorClass reflectorclass, String s) {
      this((IFieldLocator)(new FieldLocatorName(reflectorclass, s)));
   }

   public ReflectorField(ReflectorClass reflectorclass, String s, boolean flag) {
      this(new FieldLocatorName(reflectorclass, s), flag);
   }

   public ReflectorField(ReflectorClass reflectorclass, Class oclass) {
      this(reflectorclass, oclass, 0);
   }

   public ReflectorField(ReflectorClass reflectorclass, Class oclass, int i) {
      this((IFieldLocator)(new FieldLocatorType(reflectorclass, oclass, i)));
   }

   public ReflectorField(Field field) {
      this((IFieldLocator)(new FieldLocatorFixed(field)));
   }

   public ReflectorField(IFieldLocator ifieldlocator) {
      this(ifieldlocator, false);
   }

   public ReflectorField(IFieldLocator ifieldlocator, boolean flag) {
      this.fieldLocator = null;
      this.checked = false;
      this.targetField = null;
      this.fieldLocator = ifieldlocator;
      if(!flag) {
         this.getTargetField();
      }

   }

   public Field getTargetField() {
      if(this.checked) {
         return this.targetField;
      } else {
         this.checked = true;
         this.targetField = this.fieldLocator.getField();
         if(this.targetField != null) {
            this.targetField.setAccessible(true);
         }

         return this.targetField;
      }
   }

   public Object getValue() {
      return Reflector.getFieldValue((Object)null, this);
   }

   public void setValue(Object object) {
      Reflector.setFieldValue((Object)null, this, object);
   }

   public void setValue(Object object, Object object1) {
      Reflector.setFieldValue(object, this, object1);
   }

   public boolean exists() {
      return this.getTargetField() != null;
   }
}
