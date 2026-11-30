package shadersmod.common;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class SMCLog {
   private static final Logger LOGGER = LogManager.getLogger();
   private static final String PREFIX = "[Shaders] ";

   public static void severe(String s) {
      LOGGER.error("[Shaders] " + s);
   }

   public static void warning(String s) {
      LOGGER.warn("[Shaders] " + s);
   }

   public static void info(String s) {
      LOGGER.info("[Shaders] " + s);
   }

   public static void fine(String s) {
      LOGGER.debug("[Shaders] " + s);
   }

   public static void severe(String s, Object... aobject) {
      String s1 = String.format(s, aobject);
      LOGGER.error("[Shaders] " + s1);
   }

   public static void warning(String s, Object... aobject) {
      String s1 = String.format(s, aobject);
      LOGGER.warn("[Shaders] " + s1);
   }

   public static void info(String s, Object... aobject) {
      String s1 = String.format(s, aobject);
      LOGGER.info("[Shaders] " + s1);
   }

   public static void fine(String s, Object... aobject) {
      String s1 = String.format(s, aobject);
      LOGGER.debug("[Shaders] " + s1);
   }
}
