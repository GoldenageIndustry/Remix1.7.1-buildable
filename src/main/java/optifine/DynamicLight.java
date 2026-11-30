package optifine;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import optifine.Config;
import optifine.DynamicLights;

public class DynamicLight {
   private Entity entity = null;
   private double offsetY = 0.0D;
   private double lastPosX = -2.147483648E9D;
   private double lastPosY = -2.147483648E9D;
   private double lastPosZ = -2.147483648E9D;
   private int lastLightLevel = 0;
   private boolean underwater = false;
   private long timeCheckMs = 0L;
   private Set<BlockPos> setLitChunkPos = new HashSet();
   private BlockPos.MutableBlockPos blockPosMutable = new BlockPos.MutableBlockPos();

   public DynamicLight(Entity entityx) {
      this.entity = entityx;
      this.offsetY = (double)entityx.getEyeHeight();
   }

   public void update(RenderGlobal renderglobal) {
      if(Config.isDynamicLightsFast()) {
         long i = System.currentTimeMillis();
         if(i < this.timeCheckMs + 500L) {
            return;
         }

         this.timeCheckMs = i;
      }

      double d6 = this.entity.posX - 0.5D;
      double d0 = this.entity.posY - 0.5D + this.offsetY;
      double d1 = this.entity.posZ - 0.5D;
      int j = DynamicLights.getLightLevel(this.entity);
      double d2 = d6 - this.lastPosX;
      double d3 = d0 - this.lastPosY;
      double d4 = d1 - this.lastPosZ;
      double d5 = 0.1D;
      if(Math.abs(d2) > d5 || Math.abs(d3) > d5 || Math.abs(d4) > d5 || this.lastLightLevel != j) {
         this.lastPosX = d6;
         this.lastPosY = d0;
         this.lastPosZ = d1;
         this.lastLightLevel = j;
         this.underwater = false;
         WorldClient worldclient = renderglobal.getWorld();
         if(worldclient != null) {
            this.blockPosMutable.func_181079_c(MathHelper.floor_double(d6), MathHelper.floor_double(d0), MathHelper.floor_double(d1));
            IBlockState iblockstate = worldclient.getBlockState(this.blockPosMutable);
            Block block = iblockstate.getBlock();
            this.underwater = block == Blocks.water;
         }

         HashSet hashset = new HashSet();
         if(j > 0) {
            EnumFacing enumfacing2 = (MathHelper.floor_double(d6) & 15) >= 8?EnumFacing.EAST:EnumFacing.WEST;
            EnumFacing enumfacing = (MathHelper.floor_double(d0) & 15) >= 8?EnumFacing.UP:EnumFacing.DOWN;
            EnumFacing enumfacing1 = (MathHelper.floor_double(d1) & 15) >= 8?EnumFacing.SOUTH:EnumFacing.NORTH;
            BlockPos blockpos = new BlockPos(d6, d0, d1);
            RenderChunk renderchunk = renderglobal.getRenderChunk(blockpos);
            RenderChunk renderchunk1 = renderglobal.getRenderChunk(renderchunk, enumfacing2);
            RenderChunk renderchunk2 = renderglobal.getRenderChunk(renderchunk, enumfacing1);
            RenderChunk renderchunk3 = renderglobal.getRenderChunk(renderchunk1, enumfacing1);
            RenderChunk renderchunk4 = renderglobal.getRenderChunk(renderchunk, enumfacing);
            RenderChunk renderchunk5 = renderglobal.getRenderChunk(renderchunk4, enumfacing2);
            RenderChunk renderchunk6 = renderglobal.getRenderChunk(renderchunk4, enumfacing1);
            RenderChunk renderchunk7 = renderglobal.getRenderChunk(renderchunk5, enumfacing1);
            this.updateChunkLight(renderchunk, this.setLitChunkPos, hashset);
            this.updateChunkLight(renderchunk1, this.setLitChunkPos, hashset);
            this.updateChunkLight(renderchunk2, this.setLitChunkPos, hashset);
            this.updateChunkLight(renderchunk3, this.setLitChunkPos, hashset);
            this.updateChunkLight(renderchunk4, this.setLitChunkPos, hashset);
            this.updateChunkLight(renderchunk5, this.setLitChunkPos, hashset);
            this.updateChunkLight(renderchunk6, this.setLitChunkPos, hashset);
            this.updateChunkLight(renderchunk7, this.setLitChunkPos, hashset);
         }

         this.updateLitChunks(renderglobal);
         this.setLitChunkPos = hashset;
      }
   }

   private void updateChunkLight(RenderChunk renderchunk, Set<BlockPos> set, Set<BlockPos> set1) {
      if(renderchunk != null) {
         CompiledChunk compiledchunk = renderchunk.getCompiledChunk();
         if(compiledchunk != null && !compiledchunk.isEmpty()) {
            renderchunk.setNeedsUpdate(true);
         }

         BlockPos blockpos = renderchunk.getPosition();
         if(set != null) {
            set.remove(blockpos);
         }

         if(set1 != null) {
            set1.add(blockpos);
         }

      }
   }

   public void updateLitChunks(RenderGlobal renderglobal) {
      for(BlockPos blockpos : this.setLitChunkPos) {
         RenderChunk renderchunk = renderglobal.getRenderChunk(blockpos);
         this.updateChunkLight(renderchunk, (Set<BlockPos>)null, (Set<BlockPos>)null);
      }

   }

   public Entity getEntity() {
      return this.entity;
   }

   public double getLastPosX() {
      return this.lastPosX;
   }

   public double getLastPosY() {
      return this.lastPosY;
   }

   public double getLastPosZ() {
      return this.lastPosZ;
   }

   public int getLastLightLevel() {
      return this.lastLightLevel;
   }

   public boolean isUnderwater() {
      return this.underwater;
   }

   public double getOffsetY() {
      return this.offsetY;
   }

   public String toString() {
      return "Entity: " + this.entity + ", offsetY: " + this.offsetY;
   }
}
