package optifine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.init.Blocks;

public class ListQuadsOverlay {
   private List<BakedQuad> listQuads = new ArrayList();
   private List<IBlockState> listBlockStates = new ArrayList();
   private List<BakedQuad> listQuadsSingle = Arrays.<BakedQuad>asList(new BakedQuad[1]);

   public void addQuad(BakedQuad bakedquad, IBlockState iblockstate) {
      this.listQuads.add(bakedquad);
      this.listBlockStates.add(iblockstate);
   }

   public int size() {
      return this.listQuads.size();
   }

   public BakedQuad getQuad(int i) {
      return (BakedQuad)this.listQuads.get(i);
   }

   public IBlockState getBlockState(int i) {
      return i >= 0 && i < this.listBlockStates.size()?(IBlockState)this.listBlockStates.get(i):Blocks.air.getDefaultState();
   }

   public List<BakedQuad> getListQuadsSingle(BakedQuad bakedquad) {
      this.listQuadsSingle.set(0, bakedquad);
      return this.listQuadsSingle;
   }

   public void clear() {
      this.listQuads.clear();
      this.listBlockStates.clear();
   }
}
