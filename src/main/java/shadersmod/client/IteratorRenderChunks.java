package shadersmod.client;

import java.util.Iterator;
import net.minecraft.client.renderer.ViewFrustum;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.util.BlockPos;
import optifine.BlockPosM;
import shadersmod.client.Iterator3d;

public class IteratorRenderChunks implements Iterator<RenderChunk> {
   private ViewFrustum viewFrustum;
   private Iterator3d Iterator3d;
   private BlockPosM posBlock = new BlockPosM(0, 0, 0);

   public IteratorRenderChunks(ViewFrustum viewfrustum, BlockPos blockpos, BlockPos blockpos1, int i, int j) {
      this.viewFrustum = viewfrustum;
      this.Iterator3d = new Iterator3d(blockpos, blockpos1, i, j);
   }

   public boolean hasNext() {
      return this.Iterator3d.hasNext();
   }

   public RenderChunk next() {
      BlockPos blockpos = this.Iterator3d.next();
      this.posBlock.setXyz(blockpos.getX() << 4, blockpos.getY() << 4, blockpos.getZ() << 4);
      RenderChunk renderchunk = this.viewFrustum.getRenderChunk(this.posBlock);
      return renderchunk;
   }

   public void remove() {
      throw new RuntimeException("Not implemented");
   }
}
