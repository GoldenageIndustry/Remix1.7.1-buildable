package optifine;

import java.util.HashMap;
import java.util.Map;

public class TimedEvent {
   private static Map<String, Long> mapEventTimes = new HashMap();

   public static boolean isActive(String s, long i) {
      synchronized(mapEventTimes) {
         long j = System.currentTimeMillis();
         Long olong = (Long)mapEventTimes.get(s);
         if(olong == null) {
            olong = new Long(j);
            mapEventTimes.put(s, olong);
         }

         long k = olong.longValue();
         if(j < k + i) {
            return false;
         } else {
            mapEventTimes.put(s, new Long(j));
            return true;
         }
      }
   }
}
