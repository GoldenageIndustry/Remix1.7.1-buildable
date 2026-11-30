package xyz.vladymyr.velix.util;

public interface Logger {
   void logError(String var1, Object... var2);

   void logWarn(String var1, Object... var2);

   void logInfo(String var1, Object... var2);
}
