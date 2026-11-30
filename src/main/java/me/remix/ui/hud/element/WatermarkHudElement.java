package me.remix.ui.hud.element;

import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.event.PacketHandler;
import me.remix.setting.Setting;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.util.enums.HudColorTheme;
import net.minecraft.client.gui.ScaledResolution;

public final class WatermarkHudElement implements PacketHandler {
   private final UnicodeFontRenderer fontRenderer;
   public String titleText = RemixClientBootstrap.DECRYPTED_CLIENT_NAME.charAt(0) + "§7" + RemixClientBootstrap.DECRYPTED_CLIENT_NAME.substring(1) + " v1.7.1";
   public String displayText;
   private final Setting<HudColorTheme> colorThemeSetting;
   private static boolean initialized;

   public static boolean shouldRender() {
      return initialized;
   }

   @Override
   public void render(ScaledResolution qM) {
      HudColorTheme var10000 = this.colorThemeSetting.getModeValue();
      RemixClientBootstrap var10001 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      int var2 = var10000.getColor(RemixClientBootstrap.moduleManager.hud);
      this.fontRenderer.drawStringAt(this.titleText, 5.0, MINECRAFT.gameSettings.ofShowFps ? 11.0 : 6.0, var2);
   }

   public static void setInitialized(boolean boolean1) {
      initialized = boolean1;
   }

   public static boolean isVisible() {
      return true;
   }

   public WatermarkHudElement(Setting<HudColorTheme> aA, UnicodeFontRenderer da) {
      this.colorThemeSetting = aA;
      this.fontRenderer = da;
      this.displayText = this.titleText;
   }

   static {
      setInitialized(false);
   }
}
