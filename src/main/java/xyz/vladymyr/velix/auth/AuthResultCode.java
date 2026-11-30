package xyz.vladymyr.velix.auth;

public enum AuthResultCode {
   FAILED9("E"),
   FAILED3("A"),
   SUCCESS("S"),
   SUCCESS4("B"),
   DOESNT_MATTER("S"),
   FAILED("F"),
   SUCCESS6("S"),
   SUCCESS2("C"),
   FAILED7("S"),
   FAILED5("S"),
   SUCCESS8("D");

   String code;
   private static final AuthResultCode[] VALUES = new AuthResultCode[]{
      FAILED9, FAILED3, SUCCESS, SUCCESS4, DOESNT_MATTER, FAILED, SUCCESS6, SUCCESS2, FAILED7, FAILED5, SUCCESS8
   };

   @Override
   public String toString() {
      return this.code;
   }

   AuthResultCode(String string3) {
      this.code = string3;
   }
}
