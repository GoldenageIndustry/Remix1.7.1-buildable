package me.remix.module.render;

import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.client.particle.DamageValueParticle;
import me.remix.event.EventHandler;
import me.remix.event.EventPriority;
import me.remix.event.holder.InputPacketHolder;
import me.remix.event.impl.Render2DEvent;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.module.render.enums.HudTheme;
import me.remix.network.packet.BlankPacketHolder;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.ui.hud.ArrayListHudRenderer;
import me.remix.ui.hud.ArrayListSortMode;
import me.remix.ui.hud.CompassHudElement;
import me.remix.ui.hud.Notification;
import me.remix.ui.hud.PotionHudRenderer;
import me.remix.ui.hud.SpeedometerHudRenderer;
import me.remix.ui.hud.StatsHudRenderer;
import me.remix.ui.hud.TargetHudElement;
import me.remix.ui.hud.element.ArrayListHudElement;
import me.remix.ui.hud.element.WatermarkHudElement;
import me.remix.util.enums.HudColorTheme;
import me.remix.util.enums.HudPosition;
import me.remix.util.enums.HudStyle;
import me.remix.util.enums.TrajectoryShapeMode;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class HudModule extends ToggleableModule {
   public final ArrayListHudRenderer arrayListRenderer;
   public final Setting potionEffectsSetting;
   public final Setting tpsSetting;
   public final WatermarkHudElement watermarkElement;
   private final CompassHudElement compassElement;
   public final Setting alphaSetting;
   public final Setting targetHudSetting;
   public final Setting serverSetting;
   public final StatsHudRenderer statsRenderer;
   public final Setting<HudTheme> arrayListThemeSetting;
   private final SpeedometerHudRenderer speedometerRenderer;
   public final Setting uidSetting;
   public final Setting speedSetting;
   private final PotionHudRenderer potionRenderer;
   public final Setting<HudStyle> hudStyleSetting = new Setting<>("HUD", this, HudStyle.AMBER);
   public final Setting modListSetting;
   public final Setting armorSetting;
   public final Setting fpsSetting;
   public final Setting damageIndicatorsSetting;
   public final Setting tabGuiSetting;
   public final ArrayListHudElement arrayListElement;
   private final UnicodeFontRenderer fontRenderer;
   private final TargetHudElement targetHudElement;
   private final UnicodeFontRenderer altFontRenderer;
   public final Setting compassSetting;
   public final Setting<HudColorTheme> hudColorThemeSetting;
   public final Setting coordinatesSetting;
   public final Setting<ArrayListSortMode> arrayListSortModeSetting;
   public final Setting notificationsSetting;
   public final Setting<HudPosition> hudPositionSetting;
   public final Setting compassModeSetting;

   @EventHandler(mc = BlankPacketHolder.class, afS = EventPriority.HIGHEST)
   public void onPacketReceive(BlankPacketHolder io) {
      SpeedometerHudRenderer.speedTrackingActive = true;
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class, afS = EventPriority.HIGHEST)
   public void onWorldLoad(UnusedMarkerInterfaceImpl lpt3) {
      this.speedometerRenderer.updateSpeed();
   }

   public HudModule() {
      super("Hud", new CategoryPanelState(ClientModuleCategory.RENDER).setVisible(false));
      this.arrayListThemeSetting = new Setting<>("Array", this, HudTheme.TRANSPARENT);
      this.hudPositionSetting = new Setting<>("Position", this, HudPosition.bottomRight);
      this.hudColorThemeSetting = new Setting<>("Color", this, HudColorTheme.RANDOM);
      this.arrayListSortModeSetting = new Setting<>("Sorting", this, ArrayListSortMode.red);
      this.compassModeSetting = new Setting("CompassMode", this, 2.0, 0.0, 3.0, 1.0);
      this.tabGuiSetting = new Setting("TabGui", this, true);
      this.modListSetting = new Setting("Modlist", this, true);
      this.potionEffectsSetting = new Setting("PotionEffects", this, true);
      this.damageIndicatorsSetting = new Setting("DamageIndicators", this, true);
      this.compassSetting = new Setting("Compass", this, false);
      this.targetHudSetting = new Setting("TargetHUD", this, true);
      this.coordinatesSetting = new Setting("Coordinates", this, true);
      this.serverSetting = new Setting("Server", this, true);
      TrajectoryShapeMode.getDecryptionKey();
      this.fpsSetting = new Setting("Fps", this, true);
      this.tpsSetting = new Setting("Tps", this, true);
      this.armorSetting = new Setting("Armor", this, true);
      this.uidSetting = new Setting("UID", this, true);
      this.alphaSetting = new Setting("Alpha", this, false);
      this.speedSetting = new Setting("Speed", this, true);
      this.notificationsSetting = new Setting("Notifications", this, true);
      this.compassElement = new CompassHudElement(this.compassModeSetting);
      this.targetHudElement = new TargetHudElement();
      this.fontRenderer = RemixClientSecurityBootstrap.fontManager.roboto19;
      this.watermarkElement = new WatermarkHudElement(this.hudColorThemeSetting, this.fontRenderer);
      this.statsRenderer = new StatsHudRenderer(
         this.coordinatesSetting, this.fpsSetting, this.tpsSetting, this.armorSetting, this.serverSetting, this.uidSetting, this.fontRenderer
      );
      this.arrayListRenderer = new ArrayListHudRenderer(
         this.arrayListThemeSetting,
         this.hudPositionSetting,
         this.tabGuiSetting,
         this.speedSetting,
         this.serverSetting,
         this.uidSetting,
         this.coordinatesSetting,
         this.fpsSetting,
         this.tpsSetting,
         this.hudColorThemeSetting,
         this.arrayListSortModeSetting,
         this.alphaSetting,
         this.fontRenderer
      );
      this.potionRenderer = new PotionHudRenderer(this.fontRenderer, this.serverSetting, this.uidSetting);
      this.speedometerRenderer = new SpeedometerHudRenderer(this.fontRenderer, this.serverSetting, this.uidSetting);
      this.altFontRenderer = RemixClientSecurityBootstrap.fontManager.roboto16Alt;
      this.arrayListElement = new ArrayListHudElement(this.hudStyleSetting, this.altFontRenderer);
   }

   @Override
   public String getSuffix() {
      return this.hudStyleSetting.getModeValue().getDisplayName();
   }

   public void spawnDamageParticle(Entity gL, float float2) {
      if (float2 != 0.0F) {
         float2 = Math.round(float2);
         if (float2 != 0.0F) {
            this.addDamageParticle(gL, Float.toString(Math.abs(float2)), float2 > 0.0F ? -11141291 : -43691);
         }
      }
   }

   @EventHandler(mc = InputPacketHolder.class)
   public void onInput(InputPacketHolder im) {
      if (this.tabGuiSetting.getBooleanValue()) {
         this.arrayListElement.setLastButtonState(im.getButtonCode());
      }
   }

   public void addDamageParticle(Entity gL, String string, int integer) {
      World var4 = gL.worldObj;
      double var5 = var4.rand.nextGaussian() * 0.02;
      double var7 = 0.5;
      double var9 = var4.rand.nextGaussian() * 0.02;
      DamageValueParticle var11 = new DamageValueParticle(string, integer, var4, gL.posX, gL.posY + gL.height, gL.posZ, var5, 0.5, var9);
      minecraft.effectRenderer.addEffect(var11);
   }

   @EventHandler(mc = Render2DEvent.class, afS = EventPriority.HIGHEST)
   public void onRender2D(Render2DEvent lpT2) {
      String var2 = TrajectoryShapeMode.getDecryptionKey();
      if (!minecraft.gameSettings.showDebugInfo) {
         ScaledResolution var3 = lpT2.getScaledResolution();
         if (this.coordinatesSetting.getBooleanValue()
            || this.fpsSetting.getBooleanValue()
            || this.tpsSetting.getBooleanValue()
            || this.serverSetting.getBooleanValue()
            || this.uidSetting.getBooleanValue()
            || this.armorSetting.getBooleanValue()) {
            this.statsRenderer.render(var3);
         }

         if (this.targetHudSetting.getBooleanValue()) {
            this.targetHudElement.render(var3);
         }

         if (this.compassSetting.getBooleanValue()) {
            this.compassElement.render(var3);
         }

         if (this.modListSetting.getBooleanValue()) {
            this.arrayListRenderer.render(var3);
         }

         if (this.potionEffectsSetting.getBooleanValue()) {
            this.potionRenderer.render(var3);
         }

         if (this.tabGuiSetting.getBooleanValue()) {
            this.arrayListElement.render(var3);
         }

         if (this.speedSetting.getBooleanValue()) {
            this.speedometerRenderer.render(var3);
         }

         label58: {
            if (this.notificationsSetting.getBooleanValue()) {
               float var4 = var3.getScaledHeight();

               for (Notification var6 : Notification.ACTIVE_NOTIFICATIONS) {
                  label51: {
                     if (!var6.isExpired(var3)) {
                        var6.render(var3, var4);
                        if (var2 != null) {
                           break label51;
                        }
                     }

                     Notification.ACTIVE_NOTIFICATIONS.remove(var6);
                  }

                  var4 -= var6.getLifespan() + 2;
                  if (var2 == null) {
                     break;
                  }
               }

               if (var2 != null) {
                  break label58;
               }
            }

            Notification.ACTIVE_NOTIFICATIONS.clear();
         }

         this.watermarkElement.render(var3);
      }

      remixClient.setIdentifierChecksum(this.hudColorThemeSetting.getModeValue().getColor(this));
   }
}
