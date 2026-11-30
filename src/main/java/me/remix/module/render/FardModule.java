package me.remix.module.render;

import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.EventPhase;
import me.remix.event.impl.Render2DEvent;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.ui.hud.Notification;
import me.remix.util.MathUtils;
import me.remix.util.RenderUtils;
import me.remix.util.enums.TrajectoryShapeMode;
import me.remix.util.render.RenderPriority;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.ResourceLocation;

public final class FardModule extends ToggleableModule {
   private final UnicodeFontRenderer fontRenderer;
   private float verticalVelocity;
   private float x;
   private float horizontalVelocity;
   private final ResourceLocation poopTexture;
   private long lastFrameTime;
   private float y;
   private final String[] wordList;
   private final Setting textSetting = new Setting("Text", this, false);

   @Override
   public void initializeModule() {
      this.lastFrameTime = System.currentTimeMillis();
      Notification.register(new Notification(new String[]{"Stop this nonsense", "Fard XDDDDD"}, RenderPriority.HIGH, 4000));
      super.initializeModule();
   }

   public FardModule() {
      super("Fard", new CategoryPanelState(ClientModuleCategory.RENDER).setVisible(false));
      this.fontRenderer = RemixClientSecurityBootstrap.fontManager.roboto32;
      this.poopTexture = new ResourceLocation("remix/poop.png");
      this.wordList = new String[]{"Fard", "Shid", "Poop", "Penis"};
      this.horizontalVelocity = 500.0F;
      this.verticalVelocity = 500.0F;
   }

   @EventHandler(mc = Render2DEvent.class)
   public void onRender2D(Render2DEvent lpT2) {
      String var2 = TrajectoryShapeMode.getDecryptionKey();
      if (lpT2.getEventPhase() == EventPhase.ENUM_VALUES) {
         ScaledResolution var3 = lpT2.getScaledResolution();
         if (this.textSetting.getBooleanValue()) {
            int var4 = 0;

            while (var4 < 50) {
               String var5 = this.wordList[MathUtils.RANDOM.nextInt(this.wordList.length)];
               float var6 = MathUtils.nextFloat() * var3.getScaledWidth();
               float var7 = MathUtils.nextFloat() * var3.getScaledHeight();
               this.fontRenderer.drawStringWithShadow(var5, var6, var7, -1);
               var4++;
               if (var2 == null) {
                  break;
               }
            }
         }

         label33: {
            RenderUtils.drawScaledTexture(this.poopTexture, this.x, this.y, 190.0F, 190.0F);
            float var8 = (float)(System.currentTimeMillis() - this.lastFrameTime) / 1000.0F;
            this.x = this.x + this.horizontalVelocity * var8;
            this.y = this.y + this.verticalVelocity * var8;
            if (this.x >= var3.getScaledWidth() - 95) {
               this.horizontalVelocity = -500.0F;
               if (var2 != null) {
                  break label33;
               }
            }

            if (this.x < 0.0F) {
               this.horizontalVelocity = 500.0F;
            }
         }

         label28: {
            if (this.y >= var3.getScaledHeight() - 95) {
               this.verticalVelocity = -500.0F;
               if (var2 != null) {
                  break label28;
               }
            }

            if (this.y < 0.0F) {
               this.verticalVelocity = 500.0F;
            }
         }

         this.lastFrameTime = System.currentTimeMillis();
      }
   }
}
