package optifine;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import optifine.Reflector;
import optifine.ReflectorClass;
import optifine.ReflectorField;

public class ReflectorRaw {
   public static Field getField(Class oclass, Class oclass1) {
      try {
         Field[] afield = oclass.getDeclaredFields();

         for(int i = 0; i < afield.length; ++i) {
            Field field = afield[i];
            if(field.getType() == oclass1) {
               field.setAccessible(true);
               return field;
            }
         }

         return null;
      } catch (Exception var5) {
         return null;
      }
   }

   public static Field[] getFields(Class oclass, Class oclass1) {
      try {
         Field[] afield = oclass.getDeclaredFields();
         return getFields(afield, oclass1);
      } catch (Exception var3) {
         return null;
      }
   }

   public static Field[] getFields(Field[] afield, Class oclass) {
      try {
         ArrayList arraylist = new ArrayList();

         for(int i = 0; i < afield.length; ++i) {
            Field field = afield[i];
            if(field.getType() == oclass) {
               field.setAccessible(true);
               arraylist.add(field);
            }
         }

         Field[] afield1 = (Field[])((Field[])arraylist.toArray(new Field[arraylist.size()]));
         return afield1;
      } catch (Exception var5) {
         return null;
      }
   }

   public static Field[] getFieldsAfter(Class oclass, Field field, Class oclass1) {
      try {
         Field[] afield = oclass.getDeclaredFields();
         List list = Arrays.asList(afield);
         int i = list.indexOf(field);
         if(i < 0) {
            return new Field[0];
         } else {
            List list1 = list.subList(i + 1, list.size());
            Field[] afield1 = (Field[])((Field[])list1.toArray(new Field[list1.size()]));
            return getFields(afield1, oclass1);
         }
      } catch (Exception var8) {
         return null;
      }
   }

   public static Field[] getFields(Object object, Field[] afield, Class oclass, Object object1) {
      try {
         ArrayList arraylist = new ArrayList();

         for(int i = 0; i < afield.length; ++i) {
            Field field = afield[i];
            if(field.getType() == oclass) {
               boolean flag = Modifier.isStatic(field.getModifiers());
               if((object != null || flag) && (object == null || !flag)) {
                  field.setAccessible(true);
                  Object object2 = field.get(object);
                  if(object2 == object1) {
                     arraylist.add(field);
                  } else if(object2 != null && object1 != null && object2.equals(object1)) {
                     arraylist.add(field);
                  }
               }
            }
         }

         Field[] afield1 = (Field[])((Field[])arraylist.toArray(new Field[arraylist.size()]));
         return afield1;
      } catch (Exception var9) {
         return null;
      }
   }

   public static Field getField(Class oclass, Class oclass1, int i) {
      Field[] afield = getFields(oclass, oclass1);
      return i >= 0 && i < afield.length?afield[i]:null;
   }

   public static Field getFieldAfter(Class oclass, Field field, Class oclass1, int i) {
      Field[] afield = getFieldsAfter(oclass, field, oclass1);
      return i >= 0 && i < afield.length?afield[i]:null;
   }

   public static Object getFieldValue(Object object, Class oclass, Class oclass1) {
      ReflectorField reflectorfield = getReflectorField(oclass, oclass1);
      return reflectorfield == null?null:(!reflectorfield.exists()?null:Reflector.getFieldValue(object, reflectorfield));
   }

   public static Object getFieldValue(Object object, Class oclass, Class oclass1, int i) {
      ReflectorField reflectorfield = getReflectorField(oclass, oclass1, i);
      return reflectorfield == null?null:(!reflectorfield.exists()?null:Reflector.getFieldValue(object, reflectorfield));
   }

   public static boolean setFieldValue(Object object, Class oclass, Class oclass1, Object object1) {
      ReflectorField reflectorfield = getReflectorField(oclass, oclass1);
      return reflectorfield == null?false:(!reflectorfield.exists()?false:Reflector.setFieldValue(object, reflectorfield, object1));
   }

   public static boolean setFieldValue(Object object, Class oclass, Class oclass1, int i, Object object1) {
      ReflectorField reflectorfield = getReflectorField(oclass, oclass1, i);
      return reflectorfield == null?false:(!reflectorfield.exists()?false:Reflector.setFieldValue(object, reflectorfield, object1));
   }

   public static ReflectorField getReflectorField(Class oclass, Class oclass1) {
      Field field = getField(oclass, oclass1);
      if(field == null) {
         return null;
      } else {
         ReflectorClass reflectorclass = new ReflectorClass(oclass);
         return new ReflectorField(reflectorclass, field.getName());
      }
   }

   public static ReflectorField getReflectorField(Class oclass, Class oclass1, int i) {
      Field field = getField(oclass, oclass1, i);
      if(field == null) {
         return null;
      } else {
         ReflectorClass reflectorclass = new ReflectorClass(oclass);
         return new ReflectorField(reflectorclass, field.getName());
      }
   }
}
