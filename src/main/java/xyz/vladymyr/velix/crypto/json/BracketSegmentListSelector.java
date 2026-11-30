package xyz.vladymyr.velix.crypto.json;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import xyz.vladymyr.velix.util.function.AbstractListSelector;
import xyz.vladymyr.velix.util.function.BracketSegmentFunction;
import xyz.vladymyr.velix.util.function.StringContentPredicate;

public final class BracketSegmentListSelector extends AbstractListSelector<String> {
   public BracketSegmentListSelector() {
      super(new StringContentPredicate(), new BracketSegmentFunction());
   }

   public List selectMatching(String object) {
      return this.selectBracketSegments(object);
   }

   public List<String> selectBracketSegments(String string) {
      if (this.getPredicate().testObject(string)) {
         return Collections.emptyList();
      }

      String[] var3 = this.getIndexedFunction().apply(string);
      int var4 = 0;

      for (int var5 = var3.length; var4 < var5; var4++) {
         String var6 = var3[var4];
         if (!this.getPredicate().testObject(var6) && !var6.matches("^[a-fA-F0-9]{32}$")) {
            return Collections.emptyList();
         }
      }

      return Arrays.asList(var3);
   }
}
