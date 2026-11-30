package optifine;

import java.lang.reflect.Field;
import java.util.ArrayList;
import net.minecraft.world.chunk.Chunk;
import optifine.Config;

public class ChunkUtils {
   private static Field fieldHasEntities = null;
   private static boolean fieldHasEntitiesMissing = false;

   public static boolean hasEntities(Chunk chunk) {
      if(fieldHasEntities == null) {
         if(fieldHasEntitiesMissing) {
            return true;
         }

         fieldHasEntities = findFieldHasEntities(chunk);
         if(fieldHasEntities == null) {
            fieldHasEntitiesMissing = true;
            return true;
         }
      }

      try {
         return fieldHasEntities.getBoolean(chunk);
      } catch (Exception exception) {
         Config.warn("Error calling Chunk.hasEntities");
         Config.warn(exception.getClass().getName() + " " + exception.getMessage());
         fieldHasEntitiesMissing = true;
         return true;
      }
   }

   private static Field findFieldHasEntities(Chunk chunk) {
      try {
         ArrayList arraylist = new ArrayList();
         ArrayList arraylist1 = new ArrayList();
         Field[] afield = Chunk.class.getDeclaredFields();

         for(int i = 0; i < afield.length; ++i) {
            Field field = afield[i];
            if(field.getType() == Boolean.TYPE) {
               field.setAccessible(true);
               arraylist.add(field);
               arraylist1.add(field.get(chunk));
            }
         }

         chunk.setHasEntities(false);
         ArrayList arraylist2 = new ArrayList();

         for(Field field1 : (Iterable<Field>)(Iterable<?>)arraylist) {
            arraylist2.add(field1.get(chunk));
         }

         chunk.setHasEntities(true);
         ArrayList arraylist3 = new ArrayList();

         for(Field field2 : (Iterable<Field>)(Iterable<?>)arraylist) {
            arraylist3.add(field2.get(chunk));
         }

         ArrayList arraylist4 = new ArrayList();

         for(int j = 0; j < arraylist.size(); ++j) {
            Field field3 = (Field)arraylist.get(j);
            Boolean obool = (Boolean)arraylist2.get(j);
            Boolean obool1 = (Boolean)arraylist3.get(j);
            if(!obool.booleanValue() && obool1.booleanValue()) {
               arraylist4.add(field3);
               Boolean obool2 = (Boolean)arraylist1.get(j);
               field3.set(chunk, obool2);
            }
         }

         if(arraylist4.size() == 1) {
            Field field4 = (Field)arraylist4.get(0);
            return field4;
         }
      } catch (Exception exception) {
         Config.warn(exception.getClass().getName() + " " + exception.getMessage());
      }

      Config.warn("Error finding Chunk.hasEntities");
      return null;
   }
}
