package optifine;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class PlayerControllerOF extends PlayerControllerMP {
   private boolean acting = false;
   private BlockPos lastClickBlockPos = null;
   private Entity lastClickEntity = null;

   public PlayerControllerOF(Minecraft minecraft, NetHandlerPlayClient nethandlerplayclient) {
      super(minecraft, nethandlerplayclient);
   }

   public boolean clickBlock(BlockPos blockpos, EnumFacing enumfacing) {
      this.acting = true;
      this.lastClickBlockPos = blockpos;
      boolean flag = super.clickBlock(blockpos, enumfacing);
      this.acting = false;
      return flag;
   }

   public boolean onPlayerDamageBlock(BlockPos blockpos, EnumFacing enumfacing) {
      this.acting = true;
      this.lastClickBlockPos = blockpos;
      boolean flag = super.onPlayerDamageBlock(blockpos, enumfacing);
      this.acting = false;
      return flag;
   }

   public boolean sendUseItem(EntityPlayer entityplayer, World world, ItemStack itemstack) {
      this.acting = true;
      boolean flag = super.sendUseItem(entityplayer, world, itemstack);
      this.acting = false;
      return flag;
   }

   public boolean onPlayerRightClick(EntityPlayerSP entityplayersp, WorldClient worldclient, ItemStack itemstack, BlockPos blockpos, EnumFacing enumfacing, Vec3 vec3) {
      this.acting = true;
      this.lastClickBlockPos = blockpos;
      boolean flag = super.onPlayerRightClick(entityplayersp, worldclient, itemstack, blockpos, enumfacing, vec3);
      this.acting = false;
      return flag;
   }

   public boolean interactWithEntitySendPacket(EntityPlayer entityplayer, Entity entity) {
      this.lastClickEntity = entity;
      return super.interactWithEntitySendPacket(entityplayer, entity);
   }

   public boolean func_178894_a(EntityPlayer entityplayer, Entity entity, MovingObjectPosition movingobjectposition) {
      this.lastClickEntity = entity;
      return super.func_178894_a(entityplayer, entity, movingobjectposition);
   }

   public boolean isActing() {
      return this.acting;
   }

   public BlockPos getLastClickBlockPos() {
      return this.lastClickBlockPos;
   }

   public Entity getLastClickEntity() {
      return this.lastClickEntity;
   }
}
