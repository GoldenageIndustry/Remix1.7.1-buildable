package optifine;

public class CacheLocalByte {
   private int maxX = 18;
   private int maxY = 128;
   private int maxZ = 18;
   private int offsetX = 0;
   private int offsetY = 0;
   private int offsetZ = 0;
   private byte[][][] cache = (byte[][][])null;
   private byte[] lastZs = null;
   private int lastDz = 0;

   public CacheLocalByte(int i, int j, int k) {
      this.maxX = i;
      this.maxY = j;
      this.maxZ = k;
      this.cache = new byte[i][j][k];
      this.resetCache();
   }

   public void resetCache() {
      for(int i = 0; i < this.maxX; ++i) {
         byte[][] abyte = this.cache[i];

         for(int j = 0; j < this.maxY; ++j) {
            byte[] abyte1 = abyte[j];

            for(int k = 0; k < this.maxZ; ++k) {
               abyte1[k] = -1;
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

   public byte get(int i, int j, int k) {
      try {
         this.lastZs = this.cache[i - this.offsetX][j - this.offsetY];
         this.lastDz = k - this.offsetZ;
         return this.lastZs[this.lastDz];
      } catch (ArrayIndexOutOfBoundsException arrayindexoutofboundsexception) {
         arrayindexoutofboundsexception.printStackTrace();
         return (byte)-1;
      }
   }

   public void setLast(byte b0) {
      try {
         this.lastZs[this.lastDz] = b0;
      } catch (Exception exception) {
         exception.printStackTrace();
      }

   }
}
