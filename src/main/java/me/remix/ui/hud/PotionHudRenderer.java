package me.remix.ui.hud;

import java.util.Collection;
import me.remix.event.PacketHandler;
import me.remix.setting.Setting;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.ui.hud.element.WatermarkHudElement;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.resources.I18n;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;

public final class PotionHudRenderer implements PacketHandler {
   private final Setting potionHudEnabledSetting;
   private final Setting potionDurationEnabledSetting;
   private final UnicodeFontRenderer fontRenderer;

   private String formatPotionEffect(PotionEffect tO, Potion tJ) {
      WatermarkHudElement.isVisible();
      StringBuilder var4 = new StringBuilder(I18n.format(tJ.getName()));
      int var5 = tO.getAmplifier();
      switch (var5) {
         case 1:
            var4.append(" II");
            break;
         case 2:
            var4.append(" III");
            break;
         case 3:
            var4.append(" IV");
      }

      var4.append("§f: §7");
      var4.append(Potion.getDurationString(tO));
      return var4.toString();
   }

   public PotionHudRenderer(UnicodeFontRenderer da, Setting aA2, Setting aA3) {
      this.potionHudEnabledSetting = aA2;
      this.potionDurationEnabledSetting = aA3;
      this.fontRenderer = da;
   }

   @Override
   public void render(ScaledResolution qM) {
      float var3 = MINECRAFT.currentScreen instanceof GuiChat ? 36.5F : 24.0F;
      if (!this.potionHudEnabledSetting.getBooleanValue() && !this.potionDurationEnabledSetting.getBooleanValue()) {
         var3 -= 12.0F;
      }

      Collection var4 = MINECRAFT.thePlayer.getActivePotionEffects();
      if (!var4.isEmpty()) {
         Potion[] var5 = Potion.potionTypes;
         int var6 = qM.getScaledWidth();
         int var7 = qM.getScaledHeight() - 4;

         for (Object _obj_58 : var4) {
            PotionEffect var9 = (PotionEffect)_obj_58;
            Potion var10 = var5[var9.getPotionID()];
            String var11 = this.formatPotionEffect(var9, var10);
            this.fontRenderer.drawStringAt(var11, var6 - this.fontRenderer.getTextWidth(var11), var7 - var3, var10.getLiquidColor());
            var3 += 12.0F;
         }
      }
   }
}
