package optifine;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import optifine.Config;
import optifine.IFieldLocator;

public class FieldLocatorTypes implements IFieldLocator {
   private Field field = null;

   public FieldLocatorTypes(Class oclass, Class[] aclass, Class oclass1, Class[] aclass1, String s) {
      Field[] afield = oclass.getDeclaredFields();
      ArrayList arraylist = new ArrayList();

      for(int i = 0; i < afield.length; ++i) {
         Field fieldx = afield[i];
         arraylist.add(fieldx.getType());
      }

      ArrayList arraylist1 = new ArrayList();
      arraylist1.addAll(Arrays.asList(aclass));
      arraylist1.add(oclass1);
      arraylist1.addAll(Arrays.asList(aclass1));
      int l = Collections.indexOfSubList(arraylist, arraylist1);
      if(l < 0) {
         Config.warn("Field not found: " + s);
      } else {
         int j = Collections.indexOfSubList(arraylist.subList(l + 1, arraylist.size()), arraylist1);
         if(j >= 0) {
            Config.warn("More than one match found for field: " + s);
         } else {
            int k = l + aclass.length;
            this.field = afield[k];
         }
      }
   }

   public Field getField() {
      return this.field;
   }
}
