package shadersmod.client;

import java.util.ArrayList;
import java.util.HashSet;
import optifine.Config;
import optifine.MatchBlock;

public class BlockAlias {
   private int blockId;
   private MatchBlock[] matchBlocks;

   public BlockAlias(int i, MatchBlock[] amatchblock) {
      this.blockId = i;
      this.matchBlocks = amatchblock;
   }

   public int getBlockId() {
      return this.blockId;
   }

   public boolean matches(int i, int j) {
      for(int k = 0; k < this.matchBlocks.length; ++k) {
         MatchBlock matchblock = this.matchBlocks[k];
         if(matchblock.matches(i, j)) {
            return true;
         }
      }

      return false;
   }

   public int[] getMatchBlockIds() {
      HashSet hashset = new HashSet();

      for(int i = 0; i < this.matchBlocks.length; ++i) {
         MatchBlock matchblock = this.matchBlocks[i];
         int j = matchblock.getBlockId();
         hashset.add(Integer.valueOf(j));
      }

      Integer[] ainteger = (Integer[])hashset.toArray(new Integer[hashset.size()]);
      int[] aint = Config.toPrimitive(ainteger);
      return aint;
   }

   public MatchBlock[] getMatchBlocks(int i) {
      ArrayList arraylist = new ArrayList();

      for(int j = 0; j < this.matchBlocks.length; ++j) {
         MatchBlock matchblock = this.matchBlocks[j];
         if(matchblock.getBlockId() == i) {
            arraylist.add(matchblock);
         }
      }

      MatchBlock[] amatchblock = (MatchBlock[])((MatchBlock[])arraylist.toArray(new MatchBlock[arraylist.size()]));
      return amatchblock;
   }

   public String toString() {
      return "block." + this.blockId + "=" + Config.arrayToString((Object[])this.matchBlocks);
   }
}
