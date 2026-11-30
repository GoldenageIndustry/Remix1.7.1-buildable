package me.remix.util;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;

public class CollisionUtils {
   private static final Minecraft mc = Minecraft.getMinecraft();

   public static boolean isCollidedHorizontally(EntityPlayer iu, double double2, double double3) {
      AxisAlignedBB var6 = iu.getEntityBoundingBox().expand(double2, double3, double2);
      String var10000 = "";
      List var7 = getCollisionBoxes(iu, var6);
      String var5 = var10000;

      for (Object _obj_25 : var7) {
         AxisAlignedBB var9 = (AxisAlignedBB)_obj_25;
         if (var6.minY <= var9.maxY) {
            return true;
         }

         if (var5 == null) {
            break;
         }
      }

      return false;
   }

   public static List<AxisAlignedBB> getCollisionBoxes(Entity gL, AxisAlignedBB uk) {
      ArrayList var3 = Lists.newArrayList();
      String var10000 = "";
      int var4 = MathHelper.floor_double(uk.minX);
      int var5 = MathHelper.floor_double(uk.maxX + 1.0);
      int var6 = MathHelper.floor_double(uk.minY);
      String var2 = var10000;
      int var7 = MathHelper.floor_double(uk.maxY + 1.0);
      int var8 = MathHelper.floor_double(uk.minZ);
      int var9 = MathHelper.floor_double(uk.maxZ + 1.0);
      int var10 = var4;

      while (var10 < var5) {
         int var11 = var8;

         while (var11 < var9) {
            if (mc.theWorld.isBlockLoaded(new BlockPos(var10, 64, var11))) {
               int var12 = var6 - 1;

               while (var12 < var7) {
                  BlockPos var13;
                  boolean var15;
                  label57: {
                     var13 = new BlockPos(var10, var12, var11);
                     boolean var14 = gL.isOutsideBorder();
                     var15 = mc.theWorld.isInsideBorder(mc.theWorld.getWorldBorder(), gL);
                     if (var14 && var15) {
                        gL.setOutsideBorder(false);
                        if (var2 != null) {
                           break label57;
                        }
                     }

                     if (!var14 && !var15) {
                        gL.setOutsideBorder(true);
                     }
                  }

                  IBlockState var16;
                  label51: {
                     if (!mc.theWorld.getWorldBorder().contains(var13) && var15) {
                        var16 = Blocks.stone.getDefaultState();
                        if (var2 != null) {
                           break label51;
                        }
                     }

                     var16 = mc.theWorld.getBlockState(var13);
                  }

                  var16.getBlock().addCollisionBoxesToList(mc.theWorld, var13, var16, uk, var3, gL);
                  var12++;
                  if (var2 == null) {
                     break;
                  }
               }
            }

            var11++;
            if (var2 == null) {
               break;
            }
         }

         var10++;
         if (var2 == null) {
            return var3;
         }
      }

      return var3;
   }
}
