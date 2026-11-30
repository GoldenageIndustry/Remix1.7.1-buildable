package me.remix.ui.font;

import java.awt.Font;
import java.io.InputStream;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

public class FontManager {
   public UnicodeFontRenderer roboto16;
   public UnicodeFontRenderer comfortaa24;
   public UnicodeFontRenderer roboto32;
   public UnicodeFontRenderer robotoBold14;
   public UnicodeFontRenderer roboto19;
   public UnicodeFontRenderer comfortaa18;
   public UnicodeFontRenderer roboto21;
   public UnicodeFontRenderer roboto16Alt;
   public UnicodeFontRenderer montserratMedium19;
   public UnicodeFontRenderer comfortaa16 = new UnicodeFontRenderer(this.loadFont(16, "comfortaa"), true, true);
   public UnicodeFontRenderer roboto18;

   public FontManager() {
      this.roboto16 = new UnicodeFontRenderer(this.loadFont(16, "roboto"), true, true);
      this.roboto16Alt = new UnicodeFontRenderer(this.loadFont(16, "roboto"), true, true);
      this.roboto18 = new UnicodeFontRenderer(this.loadFont(18, "roboto"), true, true);
      this.roboto19 = new UnicodeFontRenderer(this.loadFont(19, "roboto"), true, true);
      this.roboto21 = new UnicodeFontRenderer(this.loadFont(21, "roboto"), true, true);
      this.roboto32 = new UnicodeFontRenderer(this.loadFont(32, "roboto"), true, true);
      this.robotoBold14 = new UnicodeFontRenderer(this.loadFont(14, "roboto-bold"), true, true);
      this.comfortaa18 = new UnicodeFontRenderer(this.loadFont(18, "comfortaa"), true, true);
      this.comfortaa24 = new UnicodeFontRenderer(this.loadFont(24, "comfortaa"), true, true);
      this.montserratMedium19 = new UnicodeFontRenderer(this.loadFont(19, "Montserrat-Medium"), true, true);
   }

   private Font loadFont(int integer, String string) {
      try {
         InputStream var3 = Minecraft.getMinecraft().getResourceManager().getResource(new ResourceLocation("remix/fonts/" + string + ".ttf")).getInputStream();
         return Font.createFont(0, var3).deriveFont(0, integer);
      } catch (Exception var4) {
         var4.printStackTrace();
         return null;
      }
   }
}
