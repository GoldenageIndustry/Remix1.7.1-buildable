package me.remix.module.world;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import me.remix.alt.ProxyServerEntry;
import me.remix.client.RemixClientBootstrap;
import me.remix.event.EventHandler;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.module.render.enums.RenderHandMode;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.RotationUtils;
import me.remix.util.enumval.PhaseOrdinalLookup;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBed;
import net.minecraft.block.BlockDirectional;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.init.Blocks;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;
import xyz.vladymyr.velix.event.PositionPhasedEventListener;

public final class Fucker extends ToggleableModule {
   private boolean breakOpenInProgress;
   private final Setting dragonEggSetting;
   public BlockPos targetBlockPos;
   private final Setting bedSetting;
   private final Setting cakeSetting;
   private final Setting swingSetting;
   private final Setting rotateSetting;
   private final Setting breakOpenSetting;
   private final Setting rangeSetting;
   private final Setting teamsSetting;
   private final EnumFacing[] CHECK_FACINGS;
   private final Setting<RenderHandMode> actionModeSetting = new Setting<>("Fucker", this, RenderHandMode.USE);
   private final Setting openSetting;
   private final Map<Integer, String> teamColorNames;

   public Fucker() {
      super("Fucker", CategoryPanelState.create(ClientModuleCategory.PLAYER));
      this.rangeSetting = new Setting("Range", this, 4.3, 1.0, 6.0, 0.1);
      this.rotateSetting = new Setting("Rotate", this, true);
      this.swingSetting = new Setting("Swing", this, true);
      this.openSetting = new Setting("Open", this, true);
      this.breakOpenSetting = new Setting("BreakOpen", this, true);
      this.teamsSetting = new Setting("Teams", this, true);
      this.dragonEggSetting = new Setting("DragonEgg", this, false);
      this.cakeSetting = new Setting("Cake", this, true);
      this.bedSetting = new Setting("Bed", this, true);
      this.CHECK_FACINGS = new EnumFacing[]{EnumFacing.UP, EnumFacing.NORTH, EnumFacing.EAST, EnumFacing.SOUTH, EnumFacing.WEST};
      this.teamColorNames = new HashMap<>();
      this.teamColorNames.put(0, "black");
      this.teamColorNames.put(170, "darkblue");
      this.teamColorNames.put(43520, "darkgreen");
      ProxyServerEntry.f();
      this.teamColorNames.put(43690, "darkpurple");
      this.teamColorNames.put(11141120, "darkred");
      this.teamColorNames.put(11141290, "purple");
      this.teamColorNames.put(16755200, "gold");
      this.teamColorNames.put(11184810, "gray");
      this.teamColorNames.put(5592405, "darkgray");
      this.teamColorNames.put(5592575, "blue");
      this.teamColorNames.put(5635925, "limegreen");
      this.teamColorNames.put(5636095, "aqualightblue");
      this.teamColorNames.put(16733525, "red");
      this.teamColorNames.put(16733695, "purple");
      this.teamColorNames.put(16777045, "yellow");
   }

   @EventHandler(mc = PositionPhasedEventListener.class)
   public void onMotion(PositionPhasedEventListener hz) {
      ProxyServerEntry.f();
      EntityPlayerSP var3 = minecraft.thePlayer;
      WorldClient var4 = minecraft.theWorld;
      switch (PhaseOrdinalLookup.ORDINAL_LOOKUP[hz.getEventPhase().ordinal()]) {
         case 1:
            double var5 = (int)this.rangeSetting.getNumberValue();
            if (this.targetBlockPos != null) {
               Block var7 = var4.getBlockState(this.targetBlockPos).getBlock();
               if (!this.isTargetBlock(var7) || var3.getDistanceSq(this.targetBlockPos) > var5) {
                  this.targetBlockPos = null;
               }
            }

            double var21 = -var5;
            if (var21 < var5) {
               double var9 = var5;
               if (var9 > -var5) {
                  double var11 = -var5;
                  if (var11 < var5) {
                     double var13 = var3.posX + var21;
                     double var15 = var3.posY + var9;
                     double var17 = var3.posZ + var11;
                     BlockPos var19 = new BlockPos(var13, var15, var17);
                     Block var20 = var4.getBlockState(var19).getBlock();
                     if (this.isTargetBlock(var20)) {
                        this.targetBlockPos = var19;
                     }

                     var11++;
                  }

                  var9--;
               }

               var21++;
            }

            if (this.targetBlockPos == null) {
               break;
            }

            if (this.teamsSetting.getBooleanValue()) {
               BlockPos var23 = this.targetBlockPos.add(0, -1, 0);
               IBlockState var8 = minecraft.theWorld.getBlockState(var23);
               Block var32 = var8.getBlock();
               ScorePlayerTeam var10 = (ScorePlayerTeam)minecraft.thePlayer.getTeam();
               if (var10 != null && (var32 == Blocks.wool || var32 == Blocks.stained_hardened_clay)) {
                  for (Object var12 : var8.getProperties().entrySet()) {
                     Entry var41 = (Entry)var12;
                     Object var14 = var41.getKey();
                     if (var14 instanceof PropertyEnum) {
                        PropertyEnum var43 = (PropertyEnum)var14;
                        if (var43.getName().equals("color")) {
                           String var16 = FontRenderer.getFormatFromString(var10.getColorPrefix());
                           if (var16.length() >= 2) {
                              int var44 = minecraft.fontRendererObj.getColorCode(var16.charAt(1));
                              String var18 = this.teamColorNames.getOrDefault(var44, "white");
                              String var45 = var41.getValue().toString();
                              if (var18.contains(var45.toLowerCase())) {
                                 this.targetBlockPos = null;
                                 return;
                              }
                           }
                        }
                     }
                  }
               }
            }

            if (this.openSetting.getBooleanValue()) {
               IBlockState var24 = minecraft.theWorld.getBlockState(this.targetBlockPos);
               if (var24.getBlock() instanceof BlockBed) {
                  BlockPos var33 = this.targetBlockPos.offset(var24.getValue(BlockDirectional.FACING).getOpposite());
                  BlockPos var321 = this.findBreakableSupportBlock(this.targetBlockPos, var33);
               }

               BlockPos var28 = this.findBreakableSupportBlock(this.targetBlockPos);
               if (var28 != null) {
                  if (this.breakOpenSetting.getBooleanValue()) {
                     this.targetBlockPos = var28;
                     this.breakOpenInProgress = true;
                  }

                  this.targetBlockPos = null;
               }
            }

            if (this.targetBlockPos == null || !this.rotateSetting.getBooleanValue()) {
               break;
            }

            Block var25 = var4.getBlockState(this.targetBlockPos).getBlock();
            double var29 = (var25.getBlockBoundsMaxX() + var25.getBlockBoundsMinX()) / 2.0;
            double var35 = (var25.getBlockBoundsMaxY() + var25.getBlockBoundsMinY()) / 2.0;
            double var40 = (var25.getBlockBoundsMaxZ() + var25.getBlockBoundsMinZ()) / 2.0;
            float[] var42 = RotationUtils.getRotationsToVec(new Vec3(this.targetBlockPos).addVector(var29, var35, var40));
            hz.setCurrentY(var42[0]);
            hz.setCurrentX(var42[1]);
         case 2:
            BlockPos var26 = this.targetBlockPos;
            if (var26 != null) {
               RenderHandMode var30 = this.actionModeSetting.getModeValue();
               PlayerControllerMP var34 = minecraft.playerController;
               boolean var36 = false;
               if (var30 == RenderHandMode.BREAK || this.breakOpenInProgress) {
                  CivBreak var39 = RemixClientBootstrap.moduleManager.civBreak;
                  if (var39.isVisible()) {
                     var39.targetBlockPos = var26;
                  }

                  var36 = var34.clickBlock(var26, EnumFacing.UP);
                  this.breakOpenInProgress = false;
               }

               if (var30 == RenderHandMode.USE) {
                  var36 = var34.onPlayerRightClick(var3, var4, var3.getCurrentEquippedItem(), var26, EnumFacing.UP, new Vec3(var26).addVector(0.5, 0.5, 0.5));
               }

               if (var36) {
                  if (this.swingSetting.getBooleanValue()) {
                     var3.swingItem();
                  }

                  this.onRender(new C0APacketAnimation());
               }
            }
      }
   }

   @Override
   public String getSuffix() {
      return this.actionModeSetting.getModeValue().getDisplayName();
   }

   private boolean isTargetBlock(Block lG) {
      return this.dragonEggSetting.getBooleanValue() && lG == Blocks.dragon_egg
         || this.cakeSetting.getBooleanValue() && lG == Blocks.cake
         || this.bedSetting.getBooleanValue() && lG == Blocks.bed;
   }

   private BlockPos findBreakableSupportBlock(BlockPos... arr) {
      EntityPlayerSP var3 = minecraft.thePlayer;
      WorldClient var4 = minecraft.theWorld;
      double var5 = -1.0;
      ProxyServerEntry.f();
      BlockPos var7 = null;
      BlockPos[] var8 = arr;
      int var9 = var8.length;
      int var10 = 0;
      if (var10 < var9) {
         BlockPos var11 = var8[var10];
         EnumFacing[] var12 = this.CHECK_FACINGS;
         int var13 = var12.length;
         int var14 = 0;
         if (var14 < var13) {
            EnumFacing var15 = var12[var14];
            BlockPos var16 = var11.offset(var15);
            IBlockState var17 = var4.getBlockState(var16);
            Block var18 = var17.getBlock();
            if (!this.isTargetBlock(var18)) {
               if (!var18.getMaterial().isSolid()) {
                  return null;
               }

               double var19 = var18.getPlayerRelativeBlockHardness(var3, var4, var16);
               if (var19 > var5) {
                  var7 = var16;
               }
            }

            var14++;
         }

         var10++;
      }

      return var7;
   }
}
