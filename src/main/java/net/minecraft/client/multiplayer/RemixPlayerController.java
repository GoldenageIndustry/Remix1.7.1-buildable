package net.minecraft.client.multiplayer;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class RemixPlayerController extends PlayerControllerMP {
   private boolean blockBreaking = false;

   public RemixPlayerController(Minecraft mT, NetHandlerPlayClient ry) {
      super(mT, ry);
   }

   @Override
   public boolean onPlayerRightClick(EntityPlayerSP aK, WorldClient aS, ItemStack nZ, BlockPos xw, EnumFacing jr, Vec3 xu) {
      this.blockBreaking = true;
      boolean var7 = super.onPlayerRightClick(aK, aS, nZ, xw, jr, xu);
      this.blockBreaking = false;
      return var7;
   }

   public boolean isBlockBreaking() {
      return this.blockBreaking;
   }

   @Override
   public boolean sendUseItem(EntityPlayer iu, World xd, ItemStack nZ) {
      this.blockBreaking = true;
      boolean var4 = super.sendUseItem(iu, xd, nZ);
      this.blockBreaking = false;
      return var4;
   }

   @Override
   public boolean onPlayerDamageBlock(BlockPos xw, EnumFacing jr) {
      this.blockBreaking = true;
      boolean var3 = super.onPlayerDamageBlock(xw, jr);
      this.blockBreaking = false;
      return var3;
   }

   @Override
   public boolean clickBlock(BlockPos xw, EnumFacing jr) {
      this.blockBreaking = true;
      boolean var3 = super.clickBlock(xw, jr);
      this.blockBreaking = false;
      return var3;
   }
}
