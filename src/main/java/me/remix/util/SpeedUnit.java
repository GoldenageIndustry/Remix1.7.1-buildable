package me.remix.util;

import me.remix.ui.hud.element.WatermarkHudElement;

public enum SpeedUnit {
   ENUM_5(1.0F, "bpt"),
   ENUM_3(0.05F, "bps"),
   ENUM_2(0.05F, "ms"),
   ENUM_4(0.0138889F, "kmh"),
   ENUM_1(0.022352F, "mph");

   public final String displayName;
   private static final SpeedUnit[] VALUES = new SpeedUnit[]{ENUM_5, ENUM_3, ENUM_2, ENUM_4, ENUM_1};
   public final String suffix;
   private final String unitId;
   private final float conversionFactor;

   public double convertTo(double double1) {
      return double1 * this.conversionFactor;
   }

   public static SpeedUnit fromUnitId(String string) {
      SpeedUnit[] var2 = getValues();
      WatermarkHudElement.isVisible();

      for (SpeedUnit var5 : var2) {
         if (var5.unitId.equals(string)) {
            return var5;
         }
      }

      return null;
   }

   public String getUnitId() {
      return this.unitId;
   }

   public static SpeedUnit[] getValues() {
      return values();
   }

   public double convertFrom(double double1) {
      return double1 / this.conversionFactor;
   }

   @Override
   public final String toString() {
      return this.displayName;
   }

   SpeedUnit(float float3, String string4) {
      this.conversionFactor = float3;
      this.displayName = string4;
      this.suffix = this.displayName;
      this.unitId = string4;
   }
}
