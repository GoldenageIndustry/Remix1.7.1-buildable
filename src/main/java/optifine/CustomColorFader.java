package optifine;

import net.minecraft.util.Vec3;
import optifine.Config;

public class CustomColorFader {
   private Vec3 color = null;
   private long timeUpdate = System.currentTimeMillis();

   public Vec3 getColor(double d0, double d1, double d2) {
      if(this.color == null) {
         this.color = new Vec3(d0, d1, d2);
         return this.color;
      } else {
         long i = System.currentTimeMillis();
         long j = i - this.timeUpdate;
         if(j == 0L) {
            return this.color;
         } else {
            this.timeUpdate = i;
            if(Math.abs(d0 - this.color.xCoord) < 0.004D && Math.abs(d1 - this.color.yCoord) < 0.004D && Math.abs(d2 - this.color.zCoord) < 0.004D) {
               return this.color;
            } else {
               double d3 = (double)j * 0.001D;
               d3 = Config.limit(d3, 0.0D, 1.0D);
               double d4 = d0 - this.color.xCoord;
               double d5 = d1 - this.color.yCoord;
               double d6 = d2 - this.color.zCoord;
               double d7 = this.color.xCoord + d4 * d3;
               double d8 = this.color.yCoord + d5 * d3;
               double d9 = this.color.zCoord + d6 * d3;
               this.color = new Vec3(d7, d8, d9);
               return this.color;
            }
         }
      }
   }
}
