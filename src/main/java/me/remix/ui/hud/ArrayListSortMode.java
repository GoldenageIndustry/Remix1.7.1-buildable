package me.remix.ui.hud;

import me.remix.module.ClientModule;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.util.RenderUtils;
import me.remix.util.enums.HudColorTheme;
import net.minecraft.util.StringUtils;
import xyz.vladymyr.velix.util.function.QuadFunction;
import xyz.vladymyr.velix.util.function.StringSupplier;

public enum ArrayListSortMode implements StringSupplier {
   green("Alphabet", ArrayListSortMode::compareAlphabet),
   red("Length", ArrayListSortMode::compareWidthDescending),
   alphabet("Inverse", ArrayListSortMode::compareWidthAscending),
   inverse("Red", ArrayListSortMode::compareRed),
   length("Green", ArrayListSortMode::compareGreen),
   blue("Blue", ArrayListSortMode::compareBlue);

   private String displayName;
   private static final ArrayListSortMode[] VALUES = new ArrayListSortMode[]{green, red, alphabet, inverse, length, blue};
   private QuadFunction<ClientModule, ClientModule, HudColorTheme, UnicodeFontRenderer, Integer> comparatorFunction;

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   private static Integer compareRed(ClientModule y1, ClientModule y2, HudColorTheme com8, UnicodeFontRenderer da) {
      int var4 = com8.getColor(y1);
      int var5 = com8.getColor(y2);
      float[] var6 = RenderUtils.unpackColor(var4);
      float[] var7 = RenderUtils.unpackColor(var5);
      float var8 = var6[0] - var6[1] - var6[2];
      float var9 = var7[0] - var7[1] - var7[2];
      return -Float.compare(var8, var9);
   }

   private static Integer compareGreen(ClientModule y1, ClientModule y2, HudColorTheme com8, UnicodeFontRenderer da) {
      int var4 = com8.getColor(y1);
      int var5 = com8.getColor(y2);
      float[] var6 = RenderUtils.unpackColor(var4);
      float[] var7 = RenderUtils.unpackColor(var5);
      float var8 = var6[1] - var6[0] - var6[2];
      float var9 = var7[1] - var7[0] - var7[2];
      return -Float.compare(var8, var9);
   }

   public int compare(ClientModule y1, ClientModule y2, HudColorTheme com8, UnicodeFontRenderer da) {
      return this.comparatorFunction.apply(y1, y2, com8, da);
   }

   private static Integer compareAlphabet(ClientModule y1, ClientModule y2, HudColorTheme com8, UnicodeFontRenderer da) {
      String var4 = StringUtils.stripControlCodes(y1.getFormattedDisplayName());
      String var5 = StringUtils.stripControlCodes(y2.getFormattedDisplayName());
      return var4.compareTo(var5);
   }

   private static Integer compareWidthDescending(ClientModule y1, ClientModule y2, HudColorTheme com8, UnicodeFontRenderer da) {
      float var4 = da.getTextWidth(y1.getFormattedDisplayName());
      float var5 = da.getTextWidth(y2.getFormattedDisplayName());
      return -Float.compare(var4, var5);
   }

   private static Integer compareWidthAscending(ClientModule y1, ClientModule y2, HudColorTheme com8, UnicodeFontRenderer da) {
      float var4 = da.getTextWidth(y1.getFormattedDisplayName());
      float var5 = da.getTextWidth(y2.getFormattedDisplayName());
      return Float.compare(var4, var5);
   }

   private static Integer compareBlue(ClientModule y1, ClientModule y2, HudColorTheme com8, UnicodeFontRenderer da) {
      int var4 = com8.getColor(y1);
      int var5 = com8.getColor(y2);
      float[] var6 = RenderUtils.unpackColor(var4);
      float[] var7 = RenderUtils.unpackColor(var5);
      float var8 = var6[2] - var6[0] - var6[1];
      float var9 = var7[2] - var7[0] - var7[1];
      return -Float.compare(var8, var9);
   }

   ArrayListSortMode(String string3, QuadFunction<ClientModule, ClientModule, HudColorTheme, UnicodeFontRenderer, Integer> adG) {
      this.comparatorFunction = adG;
      this.displayName = string3;
   }
}
