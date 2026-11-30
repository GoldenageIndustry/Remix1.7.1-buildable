package me.remix.module.player;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import me.remix.client.RemixClientBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.module.combat.KillAura;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.RayCastUtils;
import me.remix.util.RotationUtils;
import me.remix.util.Stopwatch;
import me.remix.util.enums.EventPhaseOrdinalTable;
import net.minecraft.block.BlockChest;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.network.play.server.S01PacketJoinGame;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import org.lwjgl.input.Keyboard;
import xyz.vladymyr.velix.event.PositionPhasedEventListener;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class ChestAura extends ToggleableModule {
   private final Setting delaySetting;
   public TileEntityChest openedChest;
   public final Stopwatch openDelayStopwatch;
   private final Setting clickToOpenSetting;
   public final List<TileEntityChest> openedChests = Lists.newArrayList();
   public TileEntityChest targetChest;
   private final Setting rangeSetting;
   public final Setting throughWallsSetting;
   public final Setting hideChestSetting;
   private GuiScreen previousScreen;

   @EventHandler(mc = PositionPhasedEventListener.class)
   public void onPositionPhase(PositionPhasedEventListener hz) {
      switch (EventPhaseOrdinalTable.PHASE_ORDINALS[hz.getEventPhase().ordinal()]) {
         case 1:
            KillAura var3 = RemixClientBootstrap.moduleManager.killAura;
            Scaffold var4 = RemixClientBootstrap.moduleManager.scaffold;
            if (this.openDelayStopwatch.hasElapsed((long)this.delaySetting.getNumberValue())
               && (!this.clickToOpenSetting.getBooleanValue() || minecraft.gameSettings.keyBindTogglePerspective.pressed)
               && minecraft.currentScreen == null
               && (!var3.isVisible() || var3.targetEntity == null)
               && !var4.isVisible()) {
               List<TileEntityChest> var9 = this.findNearbyChests(this.rangeSetting.getNumberValue());
               if (!var9.isEmpty()) {
                  var9.sort(ChestAura::compareChestDistance);
                  this.targetChest = var9.get(0);
                  BlockPos var10 = this.targetChest.getPos();
                  float[] var11 = new float[]{minecraft.thePlayer.rotationYaw, minecraft.thePlayer.rotationPitch};
                  float[] var12 = RotationUtils.getRotationsTowards(new Vec3(var10).addVector(0.5, 0.5, 0.5), var11, 0.0F);
                  hz.setCurrentY(var12[0]);
                  hz.setCurrentX(var12[1]);
               } else {
                  this.targetChest = null;
               }
            }
            break;
         case 2:
            if (this.targetChest != null) {
               BlockPos var5 = this.targetChest.getPos();
               float[] var6 = new float[]{minecraft.thePlayer.rotationYaw, minecraft.thePlayer.rotationPitch};
               float[] var7 = RotationUtils.getRotationsTowards(new Vec3(var5).addVector(0.5, 0.5, 0.5), var6, 0.0F);
               MovingObjectPosition var8 = RayCastUtils.rayTraceBlocks(this.rangeSetting.getNumberValue(), minecraft.timer.renderPartialTicks, var7);
               if (var8 != null
                  && minecraft.theWorld.getBlockState(var8.getBlockPos()).getBlock() instanceof BlockChest
                  && minecraft.playerController
                     .onPlayerRightClick(
                        minecraft.thePlayer, minecraft.theWorld, minecraft.thePlayer.getCurrentEquippedItem(), var8.getBlockPos(), var8.sideHit, var8.hitVec
                     )) {
                  minecraft.thePlayer.swingItem();
                  this.openedChest = this.targetChest;
                  this.targetChest = null;
                  this.openDelayStopwatch.reset();
               }
            }
      }
   }

   public ChestAura() {
      super("ChestAura", CategoryPanelState.create(ClientModuleCategory.EXPLOIT));
      this.openDelayStopwatch = new Stopwatch();
      this.delaySetting = new Setting("Delay", this, 150.0, 0.0, 1000.0, 50.0);
      this.rangeSetting = new Setting("Range", this, 4.0, 1.0, 6.0, 0.1);
      this.hideChestSetting = new Setting("HideChest", this, true);
      this.throughWallsSetting = new Setting("ThroughWalls", this, true);
      this.clickToOpenSetting = new Setting("Click to open", this, false);
      this.setDisplayName("Chest Aura");
   }

   private static int compareChestDistance(TileEntityChest uC1, TileEntityChest uC2) {
      BlockPos var2 = uC1.getPos();
      BlockPos var3 = uC2.getPos();
      double var4 = minecraft.thePlayer.getDistanceSq(var2.getX(), var2.getY(), var2.getZ());
      double var6 = minecraft.thePlayer.getDistanceSq(var3.getX(), var3.getY(), var3.getZ());
      return Double.compare(var4, var6);
   }

   private List<TileEntityChest> findNearbyChests(double double1) {
      ArrayList var4 = Lists.newArrayList();
      for (TileEntity var6 : minecraft.theWorld.tickableTileEntities) {
         if (var6 instanceof TileEntityChest) {
            BlockPos var7 = var6.getPos();
            if (!this.openedChests.contains(var6) && minecraft.thePlayer.getDistanceSq(var7.getX(), var7.getY(), var7.getZ()) <= double1 * double1) {
               var4.add((TileEntityChest)var6);
            }
         }
      }

      return var4;
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onScreenUpdate(UnusedMarkerInterfaceImpl lpt3) {
      if (minecraft.currentScreen instanceof GuiChest && this.targetChest != null) {
         KeyBinding[] var3 = new KeyBinding[]{
            minecraft.gameSettings.keyBindBack,
            minecraft.gameSettings.keyBindSneak,
            minecraft.gameSettings.keyBindLeft,
            minecraft.gameSettings.keyBindRight,
            minecraft.gameSettings.keyBindJump
         };

         for (KeyBinding var7 : var3) {
            KeyBinding.setKeyBindState(var7.getKeyCode(), Keyboard.isKeyDown(var7.getKeyCode()));
         }
      }
   }

   @Override
   public void onToggle() {
      this.targetChest = null;
      super.onToggle();
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacket(DirectionalPacketEntry iq) {
      if (iq.getPacketDirection() == PacketDirection.RECEIVED && iq.getPacket() instanceof S01PacketJoinGame && !this.openedChests.isEmpty()) {
         this.openedChests.clear();
      }
   }
}
