package me.remix.ui.hud;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.module.render.HudModule;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.util.PriorityOrdinalMap;
import me.remix.util.RenderUtils;
import me.remix.util.Stopwatch;
import me.remix.util.animation.SmoothVectorAnimation;
import me.remix.util.render.RenderPriority;
import me.remix.util.vecmath.Vector2f;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.ScaledResolution;

public final class Notification {
   private final String[] lines;
   private final Stopwatch lifespanStopwatch;
   private SmoothVectorAnimation slideAnimation;
   private final int lifespanMs;
   private int totalHeight;
   private final Minecraft minecraft;
   private final RenderPriority renderPriority;
   public static final List<Notification> ACTIVE_NOTIFICATIONS = new CopyOnWriteArrayList<>();

   public Stopwatch getStopwatch() {
      return this.lifespanStopwatch;
   }

   public int getLifespan() {
      return this.totalHeight;
   }

   public void setSlideAnimation(SmoothVectorAnimation bL) {
      this.slideAnimation = bL;
   }

   public String[] getLines() {
      return this.lines;
   }

   public void render(ScaledResolution qM, float float2) {
      this.slideAnimation
         .setTargetValue(new Vector2f(this.lifespanStopwatch.hasElapsed(this.lifespanMs) ? qM.getScaledWidth() : qM.getScaledWidth() - 200, float2));
      float var4 = this.slideAnimation.getAnimatedY();
      float var5 = this.slideAnimation.getAnimatedX();
      UnicodeFontRenderer var6 = RemixClientSecurityBootstrap.fontManager.roboto32;
      Gui.drawRect(var4, var5 - this.totalHeight, var4 + 200.0F, var5, 2013265920);
      switch (PriorityOrdinalMap.ORDINAL_LOOKUP[this.getRenderPriority().ordinal()]) {
         case 1:
            Gui.drawRect(var4, var5 - this.totalHeight, var4 + 8.0F, var5, -52433);
            Gui.drawRect(var4, var5 - this.totalHeight, var4 + 6.0F, var5, -3333341);
            RenderUtils.drawQuadOutline(var4, var5 - this.totalHeight, var4 + 200.0F, var5);
            var6.drawStringAt(var6.trimString("!", 200), var4 + 1.0F, var5 - this.totalHeight + 2.0F, -1);
            break;
         case 2:
            Gui.drawRect(var4, var5 - this.totalHeight, var4 + 8.0F, var5, -1442500);
            Gui.drawRect(var4, var5 - this.totalHeight, var4 + 6.0F, var5, -4206552);
            RenderUtils.drawQuadOutline(var4, var5 - this.totalHeight, var4 + 200.0F, var5);
            var6.drawStringAt(var6.trimString("?", 200), var4, var5 - this.totalHeight + 2.0F, -1);
            break;
         case 3:
            Gui.drawRect(var4, var5 - this.totalHeight, var4 + 8.0F, var5, -13710223);
            Gui.drawRect(var4, var5 - this.totalHeight, var4 + 6.0F, var5, -14176672);
            RenderUtils.drawQuadOutline(var4, var5 - this.totalHeight, var4 + 200.0F, var5);
      }

      float var7 = var5;
      UnicodeFontRenderer var8 = RemixClientSecurityBootstrap.fontManager.roboto21;
      if (this.lines.length >= 1) {
         var8.drawStringAt(var8.trimString(this.lines[0], 200), var4 + 12.0F, var7 - this.totalHeight + 2.0F, -1);
         var7 += var8.getAscent();
      }

      int var9 = 1;

      for (int var10 = this.lines.length; var9 < var10; var9++) {
         String var11 = this.lines[var9];
         var8 = RemixClientSecurityBootstrap.fontManager.roboto19;
         var8.drawStringAt("§7" + var8.trimString(var11, 200), var4 + 12.0F, var7 - this.totalHeight + 2.0F, -1);
         var7 += var8.getAscent();
      }
   }

   public Notification(String[] arr, RenderPriority cOm7, int integer) {
      this.lines = arr;
      RenderPriority.isInitialized();
      this.renderPriority = cOm7;
      this.lifespanMs = integer;
      this.minecraft = Minecraft.getMinecraft();
      this.lifespanStopwatch = new Stopwatch();
      ScaledResolution var5 = new ScaledResolution(this.minecraft, this.minecraft.displayWidth, this.minecraft.displayHeight);
      UnicodeFontRenderer var6 = RemixClientSecurityBootstrap.fontManager.roboto19;

      for (int var7 = 0; var7 < arr.length; var7++) {
         if (var7 == 0) {
            this.totalHeight = (int)(this.totalHeight + RemixClientSecurityBootstrap.fontManager.roboto21.getAscent());
         } else {
            this.totalHeight = (int)(this.totalHeight + var6.getAscent());
         }
      }

      this.totalHeight += 4;
      float var11 = var5.getScaledHeight();
      boolean var8 = this.minecraft.currentScreen instanceof GuiChat;
      var11 -= var8 ? 24.5F : 12.0F;
      HudModule var9 = RemixClientBootstrap.moduleManager.hud;
      StatsHudRenderer var10 = var9.statsRenderer;
      if (var10.serverAddressSetting.getBooleanValue() || var10.sessionAlgorithmSetting.getBooleanValue()) {
         var11 -= var6.getAscent();
      }

      this.slideAnimation = new SmoothVectorAnimation(
         10.0F,
         new Vector2f(var5.getScaledWidth(), var11 - this.totalHeight * ACTIVE_NOTIFICATIONS.size()),
         new Vector2f(var5.getScaledWidth(), var11 - this.totalHeight * ACTIVE_NOTIFICATIONS.size())
      );
   }

   public RenderPriority getRenderPriority() {
      return this.renderPriority;
   }

   public long getRemainingTime() {
      return this.lifespanMs;
   }

   public void setLifespan(int integer) {
      this.totalHeight = integer;
   }

   public SmoothVectorAnimation getSlideAnimation() {
      return this.slideAnimation;
   }

   public boolean isExpired(ScaledResolution qM) {
      return this.lifespanStopwatch.hasElapsed(this.lifespanMs) && this.slideAnimation.hasReachedY(qM.getScaledWidth());
   }

   public static void register(Notification bq) {
      ACTIVE_NOTIFICATIONS.add(bq);
   }
}
