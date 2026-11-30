package me.remix.ui;

import me.remix.util.RenderUtils;
import net.minecraft.util.ResourceLocation;

public final class IconClickRegion extends ClickRegion {
   private int height;
   private int width;
   private ResourceLocation iconTexture;

   public static int getRegionId() {
      return 67;
   }

   @Override
   public void setBounds(int integer1, int integer2) {
      double var3 = this.height / 4;
      double var5 = this.width / 4;
      RenderUtils.bindAndDrawTexture(this.iconTexture, (int)this.minX, (int)this.minY, this.width, this.height);
      this.setInside(integer1 >= this.minX - var5 && integer2 >= this.minY - var3 && integer1 <= this.minX + var5 && integer2 <= this.minY + var3);
   }

   public IconClickRegion(int integer1, float float2, float float3, int integer4, ResourceLocation vv, int integer6, int integer7) {
      super(integer1, float2, float3, float2, float3, integer4);
      this.width = integer6;
      this.height = integer7;
      this.iconTexture = vv;
   }
}
