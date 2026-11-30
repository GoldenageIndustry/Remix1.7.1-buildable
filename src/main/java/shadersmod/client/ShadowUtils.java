package shadersmod.client;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.ViewFrustum;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.entity.Entity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import shadersmod.client.IteratorRenderChunks;
import shadersmod.client.Shaders;

public class ShadowUtils {
   public static Iterator<RenderChunk> makeShadowChunkIterator(WorldClient worldclient, double d0, Entity entity, int i, ViewFrustum viewfrustum) {
      float f = Shaders.getShadowRenderDistance();
      if(f > 0.0F && f < (float)((i - 1) * 16)) {
         int j = MathHelper.ceiling_float_int(f / 16.0F) + 1;
         float f6 = worldclient.getCelestialAngleRadians((float)d0);
         float f1 = Shaders.sunPathRotation * 0.017453292F;
         float f2 = f6 > 1.5707964F && f6 < 4.712389F?f6 + 3.1415927F:f6;
         float f3 = -MathHelper.sin(f2);
         float f4 = MathHelper.cos(f2) * MathHelper.cos(f1);
         float f5 = -MathHelper.cos(f2) * MathHelper.sin(f1);
         BlockPos blockpos = new BlockPos(MathHelper.floor_double(entity.posX) >> 4, MathHelper.floor_double(entity.posY) >> 4, MathHelper.floor_double(entity.posZ) >> 4);
         BlockPos blockpos1 = blockpos.add((double)(-f3 * (float)j), (double)(-f4 * (float)j), (double)(-f5 * (float)j));
         BlockPos blockpos2 = blockpos.add((double)(f3 * (float)i), (double)(f4 * (float)i), (double)(f5 * (float)i));
         IteratorRenderChunks iteratorrenderchunks = new IteratorRenderChunks(viewfrustum, blockpos1, blockpos2, j, j);
         return iteratorrenderchunks;
      } else {
         List list = Arrays.asList(viewfrustum.renderChunks);
         Iterator iterator = list.iterator();
         return iterator;
      }
   }
}
