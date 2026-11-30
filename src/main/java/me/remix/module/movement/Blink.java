package me.remix.module.movement;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import me.remix.client.RemixClientBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.EventPhase;
import me.remix.event.WeightedPhasedEventListener;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.Stopwatch;
import me.remix.util.enums.BlockUpdateStrategy;
import me.remix.util.movement.PlayerMovementCalculator;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C00PacketKeepAlive;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import xyz.vladymyr.velix.event.PositionPhasedEventListener;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class Blink extends ToggleableModule {
   private Queue<Packet> heldPacketQueue;
   private double[] lastPosition;
   private int maxTrailPoints;
   private final Setting disableOnDeathSetting;
   private final Setting maxDistanceSetting;
   private final Setting delaySetting;
   private List<double[]> trailPositions;
   private final Setting showEntitySetting;
   private Stopwatch intermittentStopwatch;
   private double lastPosZ;
   private double lastPosX;
   public EntityOtherPlayerMP blinkGhostPlayer;
   private final Setting intermittentSetting;
   public final Setting<BlockUpdateStrategy> onDamageStrategySetting;
   private double lastPosY;

   private void flushBlinkState() {
      if (minecraft.thePlayer != null && minecraft.theWorld != null) {
         boolean var1 = RemixClientBootstrap.moduleManager.freecam.isVisible();
         if (var1) {
            this.heldPacketQueue.clear();
         }

         this.releaseQueuedPackets(this.heldPacketQueue);
         this.trailPositions.clear();
         if (this.blinkGhostPlayer != null || minecraft.theWorld.getEntityByID(-1337) != null) {
            minecraft.theWorld.removeEntityFromWorld(-1337);
            this.blinkGhostPlayer = null;
         }
      }
   }

   private void captureBlinkState() {
      if (minecraft.thePlayer != null && minecraft.theWorld != null) {
         this.lastPosX = minecraft.thePlayer.posX;
         this.lastPosY = minecraft.thePlayer.posY;
         this.lastPosZ = minecraft.thePlayer.posZ;
         this.lastPosition = new double[]{this.lastPosX, this.lastPosY, this.lastPosZ};
         if (this.showEntitySetting.getBooleanValue()) {
            if (minecraft.theWorld.getEntityByID(-1337) != null) {
               minecraft.theWorld.removeEntityFromWorld(-1337);
            }

            this.blinkGhostPlayer = new EntityOtherPlayerMP(minecraft.theWorld, minecraft.thePlayer.getGameProfile());
            this.blinkGhostPlayer.clonePlayer(minecraft.thePlayer, true);
            this.blinkGhostPlayer.copyLocationAndAnglesFrom(minecraft.thePlayer);
            this.blinkGhostPlayer.rotationYawHead = minecraft.thePlayer.rotationYawHead;
            minecraft.theWorld.addEntityToWorld(-1337, this.blinkGhostPlayer);
         }
      }
   }

   private void releaseQueuedPackets(Queue<Packet> queue) {
      while (!this.heldPacketQueue.isEmpty()) {
         this.onKeyInput(queue.poll());
      }
   }

   @Override
   public String getSuffix() {
      return String.valueOf(this.heldPacketQueue.size());
   }

   public Blink() {
      super("Blink", new CategoryPanelState(ClientModuleCategory.HIDDEN).withScrollOffset(38));
      BlockUpdateStrategy.getOrdinalTable();
      this.intermittentSetting = new Setting("Intermittent", this, false);
      this.delaySetting = new Setting("Delay", this, 300.0, 50.0, 2000.0, 50.0);
      this.maxDistanceSetting = new Setting("MaxDistance", this, 50.0, 5.0, 200.0, 1.0);
      this.showEntitySetting = new Setting("ShowEntity", this, true);
      this.disableOnDeathSetting = new Setting("DisableOnDeath", this, true);
      this.onDamageStrategySetting = new Setting<>("OnDamage", this, BlockUpdateStrategy.STAY);
      this.blinkGhostPlayer = null;
      this.heldPacketQueue = new ConcurrentLinkedQueue<>();
      this.trailPositions = new ArrayList<>();
      this.intermittentStopwatch = new Stopwatch();
      this.maxTrailPoints = 1000;
   }

   @Override
   public void onToggle() {
      super.onToggle();
      this.flushBlinkState();
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onTick(UnusedMarkerInterfaceImpl lpt3) {
      if (this.disableOnDeathSetting.getBooleanValue()
         && minecraft.thePlayer != null
         && (minecraft.thePlayer.isDead || minecraft.thePlayer.getHealth() <= 0.0F)) {
         this.updateBlinkState(false, true);
      }

      if (this.intermittentSetting.getBooleanValue()) {
         long var2 = (long)this.delaySetting.getNumberValue();
         if (this.intermittentStopwatch.hasElapsedAndReset(var2)) {
            this.updateBlinkState(true, false);
            this.intermittentStopwatch.reset();
         }
      }
   }

   @EventHandler(mc = WeightedPhasedEventListener.class)
   public void onRender3D(WeightedPhasedEventListener hE) {
      GlStateManager.pushMatrix();
      BlockUpdateStrategy.getOrdinalTable();
      minecraft.entityRenderer.disableLightmap();
      GlStateManager.enableBlend();
      GlStateManager.disableTexture2D();
      GlStateManager.disableDepth();
      GlStateManager.depthMask(false);
      GlStateManager.blendFunc(770, 771);
      GlStateManager.color(1.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.translate(
         -minecraft.getRenderManager().getViewerPosY(), -minecraft.getRenderManager().getRenderPosY(), -minecraft.getRenderManager().getViewerPosZ()
      );
      GlStateManager.setFogStart(2.0F);
      GlStateManager.begin(3);

      for (double[] var4 : this.trailPositions) {
         GlStateManager.vertex3d(var4[0], var4[1], var4[2]);
      }

      GlStateManager.vertex3d(
         minecraft.getRenderManager().getViewerPosY(), minecraft.getRenderManager().getRenderPosY() - 1.722, minecraft.getRenderManager().getViewerPosZ()
      );
      GlStateManager.end();
      GlStateManager.depthMask(true);
      GlStateManager.enableDepth();
      GlStateManager.enableTexture2D();
      minecraft.entityRenderer.enableLightmap();
      GlStateManager.popMatrix();
   }

   private boolean shouldHoldPacket(Packet pS) {
      return pS instanceof C03PacketPlayer
         || pS instanceof C0BPacketEntityAction
         || pS instanceof C02PacketUseEntity
         || pS instanceof C08PacketPlayerBlockPlacement
         || pS instanceof C00PacketKeepAlive
         || pS instanceof C0APacketAnimation;
   }

   public void updateBlinkState(boolean boolean1, boolean boolean2) {
      if (boolean2) {
         this.toggle();
      } else if (boolean1) {
         this.flushBlinkState();
         this.captureBlinkState();
      }
   }

   @EventHandler(mc = PositionPhasedEventListener.class)
   public void onPositionUpdate(PositionPhasedEventListener hz) {
      if (hz.getEventPhase() == EventPhase.ENUM_VALUES) {
         if (this.heldPacketQueue.isEmpty()) {
            this.updateBlinkState(true, false);
         }

         if (minecraft.thePlayer.getDistance(this.lastPosX, this.lastPosY, this.lastPosZ) > this.maxDistanceSetting.getNumberValue()) {
            this.updateBlinkState(true, false);
         }

         double[] var3 = new double[]{minecraft.thePlayer.posX, minecraft.thePlayer.getEntityBoundingBox().minY, minecraft.thePlayer.posZ};
         double var4 = 0.0;

         for (int var6 = 0; var6 < this.lastPosition.length; var6++) {
            var4 += Math.pow(var3[var6] - this.lastPosition[var6], 2.0);
         }

         if (Math.sqrt(var4) > 0.5) {
            this.trailPositions.add(var3);
            this.lastPosition = var3;
            if (this.trailPositions.size() > this.maxTrailPoints) {
               this.trailPositions.remove(0);
            }
         }
      }
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacketEvent(DirectionalPacketEntry iq) {
      if (iq.getPacketDirection() == PacketDirection.SENT) {
         Packet var2 = iq.getPacket();
         if (this.shouldHoldPacket(var2)) {
            this.queueOutgoingPacket(var2);
            iq.toggle();
         }
      }
   }

   private void queueOutgoingPacket(Packet pS) {
      if (PlayerMovementCalculator.isEntityMoving(minecraft.thePlayer, 0.0)) {
         this.heldPacketQueue.add(pS);
      }
   }

   @Override
   public void initializeModule() {
      super.initializeModule();
      this.captureBlinkState();
   }
}
