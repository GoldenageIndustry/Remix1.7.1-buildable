package me.remix.module.world;

import me.remix.alt.ProxyServerEntry;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.impl.Render2DEvent;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.ui.font.UnicodeFontRenderer;
import net.minecraft.block.Block;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C07PacketPlayerDigging.Action;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class CivBreak extends ToggleableModule {
   public BlockPos targetBlockPos;
   private boolean withinRange;
   private final Setting stopDestroyBlockSetting;
   private final Setting rangeSetting = new Setting("Range", this, 4.3, 1.0, 6.0, 0.1);
   private final Setting finishInRangeSetting = new Setting("FinishInRange", this, false);
   private final Setting breakInRangeSetting = new Setting("BreakInRange", this, false);

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      ProxyServerEntry.isInitialized();
      PlayerControllerMP var3 = minecraft.playerController;
      if (minecraft.gameSettings.keyBindAttack.pressed && minecraft.objectMouseOver.typeOfHit == MovingObjectType.BLOCK) {
         this.targetBlockPos = var3.currentBlock;
         this.withinRange = true;
      }

      BlockPos var4 = this.targetBlockPos;
      if (var4 != null) {
         EntityPlayerSP var5 = minecraft.thePlayer;
         WorldClient var6 = minecraft.theWorld;
         Block var7 = var6.getBlockState(var4).getBlock();
         this.withinRange = var5.getDistance(var4.getX(), var4.getY(), var4.getZ()) <= this.rangeSetting.getNumberValue();
         if (var7.getMaterial().isSolid()) {
            if (this.breakInRangeSetting.getBooleanValue() && !this.withinRange) {
               return;
            }

            boolean var8 = var3.curBlockDamageMP + var7.getPlayerRelativeBlockHardness(var5, var6, var4) >= 1.0F;
            if (!var8 || this.withinRange || !this.finishInRangeSetting.getBooleanValue()) {
               var3.clickBlock(var4, var5.getHorizontalFacing());
               if (this.stopDestroyBlockSetting.getBooleanValue()) {
                  this.onKeyInput(new C07PacketPlayerDigging(Action.STOP_DESTROY_BLOCK, var4, var5.getHorizontalFacing()));
               }

               var5.swingItem();
            }
         }

         this.withinRange = false;
      }
   }

   public CivBreak() {
      super("CivBreak", CategoryPanelState.create(ClientModuleCategory.PLAYER));
      this.stopDestroyBlockSetting = new Setting("StopDestroyBlock", this, false);
      this.setDisplayName("Civ Break");
   }

   @EventHandler(mc = Render2DEvent.class)
   public void onRender2D(Render2DEvent lpT2) {
      BlockPos var2 = this.targetBlockPos;
      if (var2 != null) {
         WorldClient var3 = minecraft.theWorld;
         EntityPlayerSP var4 = minecraft.thePlayer;
         Block var5 = var3.getBlockState(var2).getBlock();
         if (var5.getMaterial().isSolid()) {
            PlayerControllerMP var6 = minecraft.playerController;
            float var7 = 200.0F;
            float var8 = 10.0F;
            float var9 = lpT2.getScaledWidth() / 2.0F - 100.0F;
            float var10 = lpT2.getScaledHeight() / 2.0F - 5.0F - 30.0F;
            float var11 = Math.min(var6.curBlockDamageMP + var5.getPlayerRelativeBlockHardness(var4, var3, var2), 1.0F);
            String var12 = (int)(var11 * 100.0F) + "%";
            UnicodeFontRenderer var13 = RemixClientSecurityBootstrap.fontManager.roboto19;
            var13.drawStringWithShadow(var12, var9 + 100.0F, var10, -1);
         }
      }
   }

   @Override
   public void onToggle() {
      this.withinRange = false;
      this.targetBlockPos = null;
      super.onToggle();
   }
}
