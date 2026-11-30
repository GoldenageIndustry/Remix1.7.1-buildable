package me.remix.ui.hud;

import me.remix.event.PacketHandler;
import me.remix.setting.Setting;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.ui.hud.element.WatermarkHudElement;
import me.remix.util.SpeedUnit;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.MathHelper;

public final class SpeedometerHudRenderer implements PacketHandler {
   public static SpeedUnit speedUnit = SpeedUnit.ENUM_3;
   public static final double IDLE_THRESHOLD_SECONDS = 3.0;
   private double speedChangeRatio;
   private long lastUpdateTime;
   private boolean wasTrackingActive;
   public static final boolean DEFAULT_AVERAGE_ENABLED = true;
   public static final boolean DEFAULT_HIDE_WHEN_IDLE = false;
   private double previousDistance;
   private final Setting compactHudEnabledSetting;
   private final Setting speedHudEnabledSetting;
   private boolean useInstantSpeed;
   private double displaySpeed = 0.0;
   public static boolean speedTrackingActive = false;
   private double speedDifference;
   public static final int DECIMAL_PLACES = 2;
   private double currentDistance;
   private UnicodeFontRenderer fontRenderer;
   public static final boolean DEFAULT_SHOW_UNIT = true;

   public static void setSpeedUnitById(String string) {
      setSpeedUnit(SpeedUnit.fromUnitId(string));
   }

   public SpeedometerHudRenderer(UnicodeFontRenderer da, Setting aA2, Setting aA3) {
      this.previousDistance = 0.0;
      this.speedChangeRatio = 0.0;
      this.speedDifference = 0.0;
      this.wasTrackingActive = false;
      this.lastUpdateTime = 0L;
      this.useInstantSpeed = true;
      this.currentDistance = 0.0;
      this.fontRenderer = da;
      this.speedHudEnabledSetting = aA2;
      this.compactHudEnabledSetting = aA3;
   }

   private boolean isIdle() {
      return this.lastUpdateTime != 0L && this.getSecondsSinceUpdate() <= 3.0F;
   }

   public static void setSpeedUnit(SpeedUnit coM7) {
      if (coM7 == null) {
         speedUnit = SpeedUnit.ENUM_3;
      } else {
         speedUnit = coM7;
      }
   }

   private float getSecondsSinceUpdate() {
      return (float)(Minecraft.getSystemTime() - this.lastUpdateTime) / 1000.0F;
   }

   @Override
   public void render(ScaledResolution qM) {
      boolean var2 = true;
      if (this.previousDistance != 0.0 && this.isIdle()) {
         boolean var101 = true;
      } else {
         boolean var4 = false;
      }

      String var4 = "%.2f";
      String var5 = " " + speedUnit.displayName;
      String var6 = var2 ? String.format(var4 + "%s", speedUnit.convertFrom(this.currentDistance), var5) : null;
      if (!this.useInstantSpeed) {
         String.format("%+.2f (%+.1f%%)", speedUnit.convertFrom(this.speedDifference), this.speedChangeRatio * 100.0);
      } else {
         String.format(var4, speedUnit.convertFrom(this.displaySpeed));
      }

      if (var2) {
         boolean var8 = this.compactHudEnabledSetting.getBooleanValue() || this.speedHudEnabledSetting.getBooleanValue();
         float var9 = MINECRAFT.currentScreen instanceof GuiChat ? (var8 ? 30.5F : 24.5F) : (var8 ? 18 : 7);
         int var10 = qM.getScaledWidth();
         int var11 = qM.getScaledHeight() - 4;
         this.fontRenderer.drawStringAt(var6, var10 - this.fontRenderer.getTextWidth(var6) - 3, var11 - var9, 14737632);
      }
   }

   public void updateSpeed() {
      WatermarkHudElement.shouldRender();
      EntityPlayerSP var2 = MINECRAFT.thePlayer;
      double var3 = var2.posX - var2.prevPosX;
      double var5 = var2.posZ - var2.prevPosZ;
      this.currentDistance = MathHelper.sqrt_double(var3 * var3 + var5 * var5);
      if ((this.isIdle() || speedTrackingActive) && (!var2.onGround || var2.movementInput.jump || var2.capabilities.isFlying)) {
         if (speedTrackingActive && !this.wasTrackingActive) {
            this.useInstantSpeed = this.previousDistance == 0.0;
            this.speedChangeRatio = this.currentDistance != 0.0 ? this.currentDistance / this.previousDistance - 1.0 : -1.0;
            this.speedDifference = this.currentDistance - this.previousDistance;
            this.lastUpdateTime = Minecraft.getSystemTime();
            this.previousDistance = this.currentDistance;
            this.displaySpeed = this.useInstantSpeed ? this.previousDistance : 0.0;
         }

         this.wasTrackingActive = speedTrackingActive;
      } else {
         this.wasTrackingActive = false;
         this.previousDistance = 0.0;
      }
   }
}
