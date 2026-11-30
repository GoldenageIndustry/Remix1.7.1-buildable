package xyz.vladymyr.velix.util.function;

public final class BracketSegmentFunction implements IndexedFunction<String> {
   public String[] extractSegments(String string) {
      getSegmentLimit();
      String var3 = string.substring(string.indexOf("{") + 1);
      var3 = var3.substring(0, var3.indexOf("}") + 1);
      return var3.split(":");
   }

   public String[] apply(String object) {
      return this.extractSegments(object);
   }

   public static int getSegmentLimit() {
      return 50;
   }
}
