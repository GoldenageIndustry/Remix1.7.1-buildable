package xyz.vladymyr.velix.crypto.json;

import java.util.List;
import xyz.vladymyr.velix.crypto.serialize.CompoundDelimiterSymbols;
import xyz.vladymyr.velix.crypto.serialize.DelimiterParser;
import xyz.vladymyr.velix.util.JsonParseNode;

public class CompoundDelimiterParser implements DelimiterParser<CompoundDelimiterSymbols, String> {
   private static int[] delimiterOrdinals;

   public static int[] getDelimiterOrdinals() {
      return delimiterOrdinals;
   }

   public String parseDelimiters(CompoundDelimiterSymbols akR) {
      new StringBuilder();
      getDelimiterOrdinals();
      List var4 = akR.getDelimiters();
      if (var4.isEmpty()) {
         return "";
      }

      JsonParseNode var6 = akR.getSymbols();
      Object var7 = null;
      return null;
   }

   public static void setDelimiterOrdinals(int[] arr) {
      delimiterOrdinals = arr;
   }
}
