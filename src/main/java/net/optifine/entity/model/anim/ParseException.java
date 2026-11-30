package net.optifine.entity.model.anim;

public class ParseException extends Exception {
   public ParseException(String s, Throwable throwable) {
      super(s, throwable);
   }

   public ParseException(String s) {
      super(s);
   }
}
