package me.remix.module.render;

import java.util.Map;
import me.remix.client.RemixClientBootstrap;
import me.remix.command.CommandManager;
import me.remix.event.EventHandler;
import me.remix.event.PhasedEventPriorityListener;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.ui.hud.Notification;
import me.remix.util.enums.TrajectoryShapeMode;
import me.remix.util.render.RenderPriority;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.SimpleReloadableResourceManager;
import net.minecraft.potion.Potion;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.CachedChunkResourceManager;
import org.lwjgl.input.Keyboard;
import shadersmod.client.Shaders;
import xyz.vladymyr.velix.event.FloatPairToggleableEntityHolder;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class CameraModule extends ToggleableModule {
   public final Setting bobbingXSetting;
   public final Setting nbtViewerSetting;
   public float lockedPitch;
   public float lockedYaw;
   public ResourceLocation capeTexture;
   public final Setting lockF5Setting;
   public final Setting bobbingSetting;
   private float targetLeanAngle;
   public final Setting capeSetting;
   public final Setting noHurtCamSetting;
   public final Setting scoreboardOffsetSetting;
   public final Setting selectionBoxSetting;
   public final Setting noLimitSetting;
   public final Setting viewClipSetting;
   public final Setting noScoreboardSetting;
   public final Setting bobbingYSetting;
   private float leanAngle;
   public final Setting noFovSetting;
   private Map resourceDomainManagers;
   public final Setting blurAmountSetting;
   public final Setting noHandSetting;
   public final Setting noBlindnessSetting;
   private final Setting leanSetting;
   private boolean perspectiveLocked;
   public final Setting motionBlurSetting = new Setting("MotionBlur", this, false);
   public final Setting drugsSetting;
   public final Setting noBurnEffectSetting;

   @Override
   public void initializeModule() {
      super.initializeModule();
      if (minecraft.ingameGUI != null
         && this.motionBlurSetting.getBooleanValue()
         && minecraft.theWorld != null
         && RemixClientBootstrap.commandManager != null
         && (minecraft.gameSettings.ofFastRender || !Shaders.packNameNone.equals(Shaders.currentshadername))) {
         CommandManager.logError("For motion blur to work you must have fast render off and no shaders!");
         Notification.register(new Notification(new String[]{"Turn off!", "Fast render off and no shaders for motion blur!"}, RenderPriority.HIGH, 4000));
      }
   }

   @EventHandler(mc = PhasedEventPriorityListener.class)
   public void onCameraTransform(PhasedEventPriorityListener hD) {
      if (this.leanSetting.getBooleanValue()) {
         GlStateManager.rotate(this.leanAngle, 0.0F, 0.0F, 1.0F);
         GlStateManager.translate(-this.leanAngle / 40.0F, 0.0F, 0.0F);
      }
   }

   @EventHandler(mc = FloatPairToggleableEntityHolder.class)
   public void onPerspectiveUpdate(FloatPairToggleableEntityHolder ii) {
      String var2 = TrajectoryShapeMode.getDecryptionKey();
      if (this.lockF5Setting.getBooleanValue()) {
         if (minecraft.gameSettings.thirdPersonView > 0) {
            if (!this.perspectiveLocked) {
               this.lockedYaw = ii.firstValue;
               this.lockedPitch = ii.secondValue;
               this.perspectiveLocked = true;
            }

            ii.firstValue = this.lockedYaw;
            ii.secondValue = this.lockedPitch;
            if (var2 != null) {
               return;
            }
         }

         this.perspectiveLocked = false;
      }
   }

   @Override
   public void onToggle() {
      super.onToggle();
      if (this.perspectiveLocked) {
         minecraft.thePlayer.rotationYaw = this.lockedYaw + 180.0F;
         minecraft.thePlayer.rotationPitch = this.lockedPitch;
         this.perspectiveLocked = false;
      }
   }

   public CameraModule() {
      super("Camera", new CategoryPanelState(ClientModuleCategory.RENDER).setVisible(false));
      this.blurAmountSetting = new Setting("BlurAmount", this, 2.0, 0.0, 7.0, 1.0);
      this.viewClipSetting = new Setting("ViewClip", this, true);
      this.leanSetting = new Setting("Lean", this, false);
      this.lockF5Setting = new Setting("LockF5", this, false);
      this.drugsSetting = new Setting("Drugs", this, false);
      this.selectionBoxSetting = new Setting("SelectionBox", this, true);
      this.bobbingSetting = new Setting("Bobbing", this, false);
      this.bobbingXSetting = new Setting("BobbingX", this, 4.0, 4.0, 12.0, 1.0);
      this.bobbingYSetting = new Setting("BobbingY", this, 4.0, 4.0, 12.0, 1.0);
      this.noScoreboardSetting = new Setting("NoScoreboard", this, false);
      this.scoreboardOffsetSetting = new Setting("Scoreboard Offset", this, 0.0, -200.0, 200.0, 1.0);
      this.noBurnEffectSetting = new Setting("NoBurnEffect", this, true);
      this.noBlindnessSetting = new Setting("NoBlindness", this, false);
      this.noLimitSetting = new Setting("NoLimit", this, false);
      this.noHurtCamSetting = new Setting("NoHurtCam", this, false);
      this.noHandSetting = new Setting("NoHand", this, false);
      this.noFovSetting = new Setting("NoFov", this, false);
      this.capeSetting = new Setting("Cape", this, false);
      this.nbtViewerSetting = new Setting("NBTViewer", this, false);
      this.capeTexture = new ResourceLocation("remix/cape.png");
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      String var2 = TrajectoryShapeMode.getDecryptionKey();
      if (this.noBlindnessSetting.getBooleanValue() && minecraft.thePlayer.isPotionActive(Potion.blindness)) {
         minecraft.thePlayer.removePotionEffect(Potion.blindness.getId());
      }

      this.lockF5Setting.getBooleanValue();
      if (this.leanSetting.getBooleanValue()) {
         label77: {
            boolean var3 = Keyboard.isKeyDown(203);
            boolean var4 = Keyboard.isKeyDown(205);
            if (var3) {
               this.targetLeanAngle = this.targetLeanAngle - (this.targetLeanAngle > -30.0F ? 3 : 0);
               if (var2 != null) {
                  break label77;
               }
            }

            if (var4) {
               this.targetLeanAngle = this.targetLeanAngle + (this.targetLeanAngle < 30.0F ? 3 : 0);
               if (var2 != null) {
                  break label77;
               }
            }

            this.targetLeanAngle = this.targetLeanAngle + (this.targetLeanAngle > 0.0F ? -3 : (this.targetLeanAngle < 0.0F ? 3 : 0));
         }

         this.leanAngle = this.leanAngle + (this.targetLeanAngle - this.leanAngle) / 10.0F;
      }

      if (this.motionBlurSetting.getBooleanValue()) {
         if (!minecraft.entityRenderer.isShaderActive() && minecraft.theWorld != null && !minecraft.gameSettings.ofFastRender) {
            minecraft.entityRenderer.loadShader(new ResourceLocation("motionblur", "motionblur"));
         }

         if (this.resourceDomainManagers == null) {
            this.resourceDomainManagers = ((SimpleReloadableResourceManager)minecraft.mcResourceManager).domainResourceManagers;
         }

         if (this.resourceDomainManagers.containsKey("motionblur")) {
            return;
         }

         this.resourceDomainManagers.put("motionblur", new CachedChunkResourceManager(this));
         if (var2 != null) {
            return;
         }
      }

      if (minecraft.entityRenderer.theShaderGroup != null && minecraft.entityRenderer.theShaderGroup.getShaderGroupName().equals("motionblur:motionblur")) {
         minecraft.entityRenderer.theShaderGroup.deleteShaderGroup();
         minecraft.entityRenderer.theShaderGroup = null;
      }
   }
}
