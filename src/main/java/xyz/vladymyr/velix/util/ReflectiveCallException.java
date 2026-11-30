package xyz.vladymyr.velix.util;

public class ReflectiveCallException extends ReflectiveOperationException {
   private static String detailMessage;

   public ReflectiveCallException(String string) {
      super(string);
   }

   public ReflectiveCallException(String string, Throwable throwable) {
      super(string, throwable);
   }

   public static String getDetailMessage() {
      return detailMessage;
   }

   public static void setDetailMessage(String string) {
      detailMessage = string;
   }
}
