package me.remix.util.enums;

import java.awt.Color;
import java.util.function.Function;
import me.remix.module.ClientModule;
import xyz.vladymyr.velix.util.function.StringSupplier;

public enum HudColorTheme implements StringSupplier {
   RANDOM("Client", HudColorTheme::getClientColor),
   ASTOLFO("Red", HudColorTheme::getRedColor),
   PINK("Green", HudColorTheme::getGreenColor),
   CLIENT("Blue", HudColorTheme::getBlueColor),
   THEALTENING("Pink", HudColorTheme::getPinkColor),
   CANDYCANE("Orange", HudColorTheme::getOrangeColor),
   BLUE("TheAltening", HudColorTheme::getAlteningColor),
   RAINBOW("Random", ClientModule::a),
   ORANGE("Rainbow", HudColorTheme::getRainbowRgb),
   GREEN("Category", HudColorTheme::getCategoryColor),
   RED("CandyCane", HudColorTheme::getCandyCaneColor),
   CATEGORY("Astolfo", HudColorTheme::getAstolfoColor);

   private String displayName;
   private static final HudColorTheme[] VALUES = new HudColorTheme[]{
      RANDOM, ASTOLFO, PINK, CLIENT, THEALTENING, CANDYCANE, BLUE, RAINBOW, ORANGE, GREEN, RED, CATEGORY
   };
   private Function<ClientModule, Integer> colorFunction;

   private static Integer getGreenColor(ClientModule y) {
      return -11751600;
   }

   HudColorTheme(String string3, Function<ClientModule, Integer> function) {
      this.colorFunction = function;
      this.displayName = string3;
   }

   private static Integer getClientColor(ClientModule y) {
      return -13710223;
   }

   private static Integer getAlteningColor(ClientModule y) {
      return -12465804;
   }

   private static Integer getCandyCaneColor(ClientModule y) {
      return -43941;
   }

   private static Integer getCategoryColor(ClientModule y) {
      return y.getCategory().getColor();
   }

   public int getColor(ClientModule y) {
      return this.colorFunction.apply(y);
   }

   public static Color getRainbowColor(double double1, int integer) {
      HudStyle.isAmberTheme();
      float var4 = (float)((System.currentTimeMillis() + integer) % double1);
      var4 = (float)(var4 / double1);
      return Color.getHSBColor(var4, 0.6F, 0.75F);
   }

   private static Integer getPinkColor(ClientModule y) {
      return -618530;
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   private static Integer getRedColor(ClientModule y) {
      return -769226;
   }

   private static Integer getBlueColor(ClientModule y) {
      return -14575885;
   }

   private static Integer getAstolfoColor(ClientModule y) {
      return -5798145;
   }

   private static Integer getOrangeColor(ClientModule y) {
      return -30720;
   }

   private static Integer getRainbowRgb(ClientModule y) {
      return getRainbowColor(15000.0, 1).getRGB();
   }
}
