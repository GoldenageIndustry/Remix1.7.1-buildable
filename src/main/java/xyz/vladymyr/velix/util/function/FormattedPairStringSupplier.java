package xyz.vladymyr.velix.util.function;

import me.remix.client.RemixClientSecurityBootstrap;

public final class FormattedPairStringSupplier implements StringSupplier2 {
   private static final String PREFIX_TEMPLATE = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("var ");
   private final String secondValue;
   private final String firstValue;
   private static final String SEPARATOR_TEMPLATE = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded(" = ");
   private static final String SUFFIX_TEMPLATE = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded(";");

   public String getValue() {
      return this.firstValue;
   }

   public String getSecondValue() {
      return this.secondValue;
   }

   public FormattedPairStringSupplier(String string1, String string2) {
      this.firstValue = string1;
      this.secondValue = string2;
   }

   @Override
   public String getFirstValue() {
      return PREFIX_TEMPLATE + this.getValue() + SEPARATOR_TEMPLATE + this.getSecondValue() + SUFFIX_TEMPLATE;
   }
}
