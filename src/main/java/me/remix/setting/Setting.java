package me.remix.setting;

import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.module.ClientModule;
import xyz.vladymyr.velix.util.function.StringSupplier;

public final class Setting<S> {
   private double numberValue;
   private double minValue;
   private double maxValue;
   private double minimum;
   private S modeValue;
   private String name;
   private SettingType settingType;
   private ClientModule owner;
   private boolean booleanValue;
   private static boolean debugFlag;

   public void setOwner(ClientModule y) {
      this.owner = y;
   }

   public static boolean isStaticDebugEnabled() {
      return false;
   }

   public boolean isNumber() {
      return this.settingType.equals(SettingType.NUMBER);
   }

   public Setting(String string, ClientModule y, double double3, double double4, double double5, double double6) {
      this.name = string;
      this.owner = y;
      this.numberValue = double3;
      this.minimum = double4;
      isStaticDebugEnabled();
      this.maxValue = double5;
      this.minValue = double6;
      this.settingType = SettingType.NUMBER;
      RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      RemixClientBootstrap.settingManager.registerSetting(this);
   }

   public boolean isBoolean() {
      return this.settingType.equals(SettingType.BOOLEAN);
   }

   public boolean getBooleanValue() {
      return this.booleanValue;
   }

   public boolean isSelection() {
      return this.settingType.equals(SettingType.SELECTION);
   }

   public void setValue(S object) {
      this.modeValue = object;
   }

   public S getModeValue() {
      return this.modeValue;
   }

   public Setting(String string, ClientModule y, boolean boolean3) {
      isDebugEnabled();
      this.name = string;
      this.owner = y;
      this.booleanValue = boolean3;
      this.settingType = SettingType.BOOLEAN;
      RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      RemixClientBootstrap.settingManager.registerSetting(this);
   }

   public double getMinValue() {
      return this.minValue;
   }

   public int getSelectedModeIndex() {
      isStaticDebugEnabled();
      StringSupplier[] var2 = this.getModeConstants();

      for (int var3 = 0; var3 < var2.length + 1; var3++) {
         if (var2[var3] == this.getModeValue()) {
            return var3;
         }
      }

      return 0;
   }

   public void setNumberValue(double double1) {
      isStaticDebugEnabled();
      double var4 = double1;
      if (double1 > this.maxValue) {
         var4 = this.maxValue;
      } else if (double1 < this.minimum) {
         var4 = this.minimum;
      }

      this.numberValue = var4;
   }

   public double getMinimum() {
      return this.maxValue;
   }

   public Setting(String string, ClientModule y, S object) {
      this.name = string;
      this.owner = y;
      this.modeValue = object;
      this.settingType = SettingType.SELECTION;
      RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      RemixClientBootstrap.settingManager.registerSetting(this);
   }

   public String getName() {
      return this.name;
   }

   public void setDebugFlag(boolean boolean1) {
      this.booleanValue = boolean1;
   }

   public StringSupplier[] getModeConstants() {
      return (StringSupplier[])((Enum)this.modeValue).getDeclaringClass().getEnumConstants();
   }

   public double getNumberValue() {
      return this.numberValue;
   }

   public S getModeByName(String string) {
      StringSupplier[] var3 = this.getModeConstants();
      int var4 = var3.length;
      isDebugEnabled();

      for (int var5 = 0; var5 < var4; var5++) {
         StringSupplier var6 = var3[var5];
         if (var6.getDisplayName().equalsIgnoreCase(string)) {
            return (S)var6;
         }
      }

      return null;
   }

   public static void setBooleanValue(boolean boolean1) {
      debugFlag = boolean1;
   }

   public SettingType getSettingType() {
      return this.settingType;
   }

   public double getMaxValue() {
      return this.minimum;
   }

   public static boolean isDebugEnabled() {
      return debugFlag;
   }

   public void setModeByName(String string) {
      Object var2 = this.getModeByName(string);
      if (var2 != null) {
         this.modeValue = (S)var2;
      }
   }

   public ClientModule getOwner() {
      return this.owner;
   }
}
