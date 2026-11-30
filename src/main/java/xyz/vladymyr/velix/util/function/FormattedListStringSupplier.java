package xyz.vladymyr.velix.util.function;

import me.remix.client.RemixClientSecurityBootstrap;
import net.minecraft.util.ChatComponentStyle;

public final class FormattedListStringSupplier implements StringSupplier2 {
   private final String[] values;
   private final String secondValue;
   private static final String SUFFIX_TEMPLATE = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded(" = function(");
   private final String firstValue;
   private static final String PREFIX_TEMPLATE = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("var ");

   public FormattedListStringSupplier(String string1, String string2, String[] arr) {
      this.firstValue = string1;
      this.secondValue = string2;
      this.values = arr;
   }

   public String getJoinedValues() {
      return this.firstValue;
   }

   public String[] getValues() {
      return this.values;
   }

   public String getSecondValue() {
      return this.secondValue;
   }

   @Override
   public String getFirstValue() {
      StringBuilder var2 = new StringBuilder();
      for (int var3 = 0; var3 < this.values.length; var3++) {
         String var4 = this.values[var3];
         var2.append(var4);
         if (var3 != this.values.length - 1) {
            var2.append(",");
         }
      }

      return PREFIX_TEMPLATE + this.getJoinedValues() + SUFFIX_TEMPLATE + var2.toString() + ") {" + this.getSecondValue() + "};";
   }
}
