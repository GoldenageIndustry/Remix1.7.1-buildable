package optifine;

public class CacheLocal {
   private int maxX = 18;
   private int maxY = 128;
   private int maxZ = 18;
   private int offsetX = 0;
   private int offsetY = 0;
   private int offsetZ = 0;
   private int[][][] cache = (int[][][])null;
   private int[] lastZs = null;
   private int lastDz = 0;

   public CacheLocal(int i, int j, int k) {
      this.maxX = i;
      this.maxY = j;
      this.maxZ = k;
      this.cache = new int[i][j][k];
      this.resetCache();
   }

   public void resetCache() {
      for(int i = 0; i < this.maxX; ++i) {
         int[][] aint = this.cache[i];

         for(int j = 0; j < this.maxY; ++j) {
            int[] aint1 = aint[j];

            for(int k = 0; k < this.maxZ; ++k) {
               aint1[k] = -1;
            }
         }
      }

   }

   public void setOffset(int i, int j, int k) {
      this.offsetX = i;
      this.offsetY = j;
      this.offsetZ = k;
      this.resetCache();
   }

   public int get(int i, int j, int k) {
      try {
         this.lastZs = this.cache[i - this.offsetX][j - this.offsetY];
         this.lastDz = k - this.offsetZ;
         return this.lastZs[this.lastDz];
      } catch (ArrayIndexOutOfBoundsException arrayindexoutofboundsexception) {
         arrayindexoutofboundsexception.printStackTrace();
         return -1;
      }
   }

   public void setLast(int i) {
      try {
         this.lastZs[this.lastDz] = i;
      } catch (Exception exception) {
         exception.printStackTrace();
      }

   }
}
