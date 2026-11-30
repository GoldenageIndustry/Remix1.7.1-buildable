package optifine;

import net.minecraft.block.state.BlockStateBase;
import optifine.Config;
import optifine.Matches;

public class MatchBlock {
   private int blockId = -1;
   private int[] metadatas = null;

   public MatchBlock(int i) {
      this.blockId = i;
   }

   public MatchBlock(int i, int j) {
      this.blockId = i;
      if(j >= 0 && j <= 15) {
         this.metadatas = new int[]{j};
      }

   }

   public MatchBlock(int i, int[] aint) {
      this.blockId = i;
      this.metadatas = aint;
   }

   public int getBlockId() {
      return this.blockId;
   }

   public int[] getMetadatas() {
      return this.metadatas;
   }

   public boolean matches(BlockStateBase blockstatebase) {
      return blockstatebase.getBlockId() != this.blockId?false:Matches.metadata(blockstatebase.getMetadata(), this.metadatas);
   }

   public boolean matches(int i, int j) {
      return i != this.blockId?false:Matches.metadata(j, this.metadatas);
   }

   public void addMetadata(int i) {
      if(this.metadatas != null) {
         if(i >= 0 && i <= 15) {
            for(int j = 0; j < this.metadatas.length; ++j) {
               if(this.metadatas[j] == i) {
                  return;
               }
            }

            this.metadatas = Config.addIntToArray(this.metadatas, i);
         }
      }
   }

   public String toString() {
      return "" + this.blockId + ":" + Config.arrayToString(this.metadatas);
   }
}
