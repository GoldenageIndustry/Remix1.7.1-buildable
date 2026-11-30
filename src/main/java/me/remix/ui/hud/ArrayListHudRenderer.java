package me.remix.ui.hud;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import me.remix.event.PacketHandler;
import me.remix.module.ClientModule;
import me.remix.module.ModuleManager;
import me.remix.module.ToggleableModule;
import me.remix.module.render.HudEnumSwitchTable;
import me.remix.module.render.enums.HudTheme;
import me.remix.setting.Setting;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.ui.hud.element.WatermarkHudElement;
import me.remix.util.enums.HudColorTheme;
import me.remix.util.enums.HudPosition;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.MathHelper;

public final class ArrayListHudRenderer implements PacketHandler {
   private final Setting notificationsEnabledSetting;
   public int targetHudLineCount = 0;
   private final Setting coordinatesEnabledSetting;
   private final Setting<ArrayListSortMode> sortModeSetting;
   private final Setting arrayListInfoEnabledSetting;
   private final Setting<HudTheme> themeSetting;
   private final Setting<HudPosition> hudPositionSetting;
   private final Setting<HudColorTheme> colorThemeSetting;
   private final Setting bindsEnabledSetting;
   private UnicodeFontRenderer fontRenderer;
   private final Setting watermarkEnabledSetting;
   private final Setting topOffsetEnabledSetting;
   private final Setting pulseAnimationSetting;
   private final Setting targetHudEnabledSetting;

   private List<ClientModule> getVisibleEnabledModules() {
      WatermarkHudElement.shouldRender();
      ArrayList var2 = new ArrayList();

      for (ToggleableModule var4 : ModuleManager.MODULES) {
         if (var4.isVisible() && var4.isShownInArrayList()) {
            var2.add(var4);
         }
      }

      return var2;
   }

   @Override
   public void render(ScaledResolution qM) {
      WatermarkHudElement.isVisible();
      List<ClientModule> var3 = this.getVisibleEnabledModules();
      var3.sort(this::compareModules);
      float var4 = this.fontRenderer.getFontHeight();
      float var5 = var4 + 4.0F;
      float var6 = qM.getScaledWidth();
      float var7 = qM.getScaledHeight();
      int var8 = -15592942;
      long var9 = Minecraft.getSystemTime();
      float var11 = 0.0F;
      boolean var12 = MINECRAFT.currentScreen instanceof GuiChat;
      float var13 = var12 ? 24.5F : 12.0F;
      HudPosition var14 = this.hudPositionSetting.getModeValue();
      switch (HudEnumSwitchTable.HUD_POSITION_TABLE[var14.ordinal()]) {
         case 1:
         default:
            break;
         case 2:
            var11 = var7 - var5;
            if (this.bindsEnabledSetting.getBooleanValue()) {
               var11 -= var13;
            }

            if (this.coordinatesEnabledSetting.getBooleanValue() || this.watermarkEnabledSetting.getBooleanValue()) {
               var11 -= var13;
            }
            break;
         case 3:
            var11 = MINECRAFT.gameSettings.ofShowFps ? 26.0F : 21.0F;
            if (this.topOffsetEnabledSetting.getBooleanValue()) {
               var11 += 85.0F;
            }
            break;
         case 4:
            boolean var15 = var3.size() > 1 && this.targetHudLineCount > 0;
            var11 = var7 - var5 - (!var15 ? 2 : MINECRAFT.fontRendererObj.FONT_HEIGHT + (var12 ? -8 : 4));
            if (this.arrayListInfoEnabledSetting.getBooleanValue()
               || this.targetHudEnabledSetting.getBooleanValue()
               || this.notificationsEnabledSetting.getBooleanValue()) {
               var11 -= var13;
            }

            if (var15) {
               var11 -= this.targetHudLineCount * MINECRAFT.fontRendererObj.FONT_HEIGHT + 4;
            }
      }

      int var32 = (int)System.currentTimeMillis() / 10;
      byte var16 = -10;

      for (int var17 = 0; var17 < var3.size(); var17++) {
         ClientModule var18 = var3.get(var17);
         int var19 = this.colorThemeSetting.getModeValue().getColor(var18);
         if (this.colorThemeSetting.getModeValue() == HudColorTheme.ORANGE) {
            var19 = HudColorTheme.getRainbowColor(3000.0, 120 * (var3.size() - 1 - var17)).getRGB();
         } else if (this.colorThemeSetting.getModeValue() == HudColorTheme.RED) {
            long var10000 = System.currentTimeMillis();
            var10000 %= 1000L;
            var19 = (var10000 > 500L ? var17 : var17 + 1) % 2 == 0 ? -43941 : -1;
         } else if (this.colorThemeSetting.getModeValue() == HudColorTheme.CATEGORY) {
            var19 = this.interpolateColor(new Color(255, 60, 234), new Color(27, 179, 255), Math.abs(var32) / 100.0).getRGB();
            var32 += var16;
         }

         if (this.pulseAnimationSetting.getBooleanValue()) {
            float var20 = 1.0F - MathHelper.abs(MathHelper.sin((float)var9 % 2000.0F / 2000.0F * 3.1415927F * 2.0F) * 0.35F);
            Color var21 = new Color(var19);
            var19 = new Color((int)(var21.getRed() * var20), (int)(var21.getGreen() * var20), (int)(var21.getBlue() * var20)).getRGB();
            long var41 = 3452730251278604933L;
            var9 -= 100L;
         }

         String var33 = var18.getFormattedDisplayName();
         float var34 = this.fontRenderer.getTextWidth(var33);
         float var23;
         float var22;
         switch (HudEnumSwitchTable.HUD_POSITION_TABLE[var14.ordinal()]) {
            case 1:
               var23 = var6 - var34;
               var22 = 1.0F;
               break;
            case 2:
               var23 = var6 - var34;
               var22 = 1.0F;
               break;
            case 3:
               var23 = 0.0F;
               var22 = -1.0F;
               break;
            case 4:
               var23 = 0.0F;
               var22 = -1.0F;
               break;
            default:
               var23 = var6 - var34;
               var22 = 1.0F;
         }

         HudTheme var24 = this.themeSetting.getModeValue();
         switch (HudEnumSwitchTable.HUD_STYLE_TABLE[var24.ordinal()]) {
            case 1:
               this.fontRenderer.drawStringAt(var33, var23 - 3.0F * var22, var11 + var5 / 2.0F - var4 / 2.0F, var19);
               break;
            case 2:
               this.fontRenderer.drawStringAt(var33, var23 - 3.0F * var22, var11 + var5 / 2.0F - var4 / 2.0F, -1);
               break;
            case 3:
               this.fontRenderer.drawStringAt(var33.replace("§7", "§8"), var23 - 3.0F * var22, var11 + var5 / 2.0F - var4 / 2.0F, Color.GRAY.getRGB());
               break;
            case 4:
            case 5:
               boolean var25 = false;
               float var26 = 0.0F;
               float var27 = var6;
               float var28 = 0.0F;
               float var29 = var23;
               switch (HudEnumSwitchTable.HUD_POSITION_TABLE[var14.ordinal()]) {
                  case 1:
                  default:
                     break;
                  case 2:
                     var26 = -var5 - 1.0F;
                     break;
                  case 3:
                     var27 = 0.0F;
                     var28 = 0.0F;
                     var29 += var34;
                     var25 = true;
                     break;
                  case 4:
                     var27 = 0.0F;
                     var28 = 0.0F;
                     var29 += var34;
                     var26 = -var5 - 1.0F;
                     var25 = true;
               }

               float var30 = var25 ? var29 + 7.0F : var29 - 7.0F;
               Gui.drawRect(var29 - 6.0F * var22, var11, var27, var11 + var5, var24 == HudTheme.WHITE ? var8 : 2013265920);
               Gui.drawRect(var29 - 7.0F * var22, var11, var29 - 6.0F * var22, var11 + var5, var19);
               if (var17 != var3.size() - 1) {
                  float var38 = var25
                     ? 0 + this.fontRenderer.getTextWidth(var3.get(var17 + 1).getFormattedDisplayName()) + 6
                     : qM.getScaledWidth() - this.fontRenderer.getTextWidth(var3.get(var17 + 1).getFormattedDisplayName()) - 6;
                  Gui.drawRect(var30, var11 + var5 + var26, var38, var11 + var5 + 1.0F + var26, var19);
               } else {
                  Gui.drawRect(var30, var11 + var5 + var26, var25 ? 0.0 : qM.getScaledWidth(), var11 + (var5 + 1.0F) + var26, var19);
               }

               this.fontRenderer.drawStringAt(var33, var23 - 3.0F * var22, var11 + var5 / 2.0F - var4 / 2.0F, var19);
               break;
            case 6:
               float var31 = 0.0F;
               switch (HudEnumSwitchTable.HUD_POSITION_TABLE[var14.ordinal()]) {
                  case 1:
                     var31 = var6;
                     break;
                  case 2:
                     var31 = var6;
                     break;
                  case 3:
                     var31 = 1.0F;
                     break;
                  case 4:
                     var31 = 1.0F;
                     break;
                  default:
                     var31 = 1.0F;
               }

               Gui.drawRect(var23 - 8.0F, var11, var31 + var34 + 5.0F, var11 + var5, 1426063360);
               Gui.drawRect(var31 - 1.0F, var11, var31, var11 + var5, var19);
               this.fontRenderer.drawStringAt(var33, var23 - 4.5F * var22, var11 + var5 / 2.0F - var4 / 2.0F, var19);
         }

         var11 += var14.apply(var5);
      }
   }

   public ArrayListHudRenderer(
      Setting<HudTheme> aA1,
      Setting<HudPosition> aA2,
      Setting aA3,
      Setting aA4,
      Setting aA5,
      Setting aA6,
      Setting aA7,
      Setting aA8,
      Setting aA9,
      Setting<HudColorTheme> aA10,
      Setting<ArrayListSortMode> aA11,
      Setting aA12,
      UnicodeFontRenderer da
   ) {
      this.themeSetting = aA1;
      this.hudPositionSetting = aA2;
      this.topOffsetEnabledSetting = aA3;
      this.bindsEnabledSetting = aA4;
      this.watermarkEnabledSetting = aA5;
      this.coordinatesEnabledSetting = aA6;
      this.arrayListInfoEnabledSetting = aA7;
      this.targetHudEnabledSetting = aA8;
      this.notificationsEnabledSetting = aA9;
      this.sortModeSetting = aA11;
      this.colorThemeSetting = aA10;
      this.pulseAnimationSetting = aA12;
      this.fontRenderer = da;
   }

   private int compareModules(ClientModule y1, ClientModule y2) {
      return this.sortModeSetting.getModeValue().compare(y1, y2, this.colorThemeSetting.getModeValue(), this.fontRenderer);
   }

   private Color interpolateColor(Color color1, Color color2, double double3) {
      if (double3 > 1.0) {
         double var5 = double3 % 1.0;
         int var7 = (int)double3;
         double3 = var7 % 2 == 0 ? var5 : 1.0 - var5;
      }

      double var10 = 1.0 - double3;
      int var11 = (int)(color1.getRed() * var10 + color2.getRed() * double3);
      int var8 = (int)(color1.getGreen() * var10 + color2.getGreen() * double3);
      int var9 = (int)(color1.getBlue() * var10 + color2.getBlue() * double3);
      return new Color(var11, var8, var9);
   }
}
