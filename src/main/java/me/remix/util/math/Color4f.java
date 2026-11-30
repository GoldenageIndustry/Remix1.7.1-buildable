package me.remix.util.math;

import java.awt.Color;
import java.io.Serializable;
import me.remix.util.vecmath.Tuple4d;
import me.remix.util.vecmath.Tuple4f;

public class Color4f extends Tuple4f implements Serializable {
   static final long serialVersionUID = 8577680141580006740L;

   public Color4f(Color4f eD) {
      super(eD);
   }

   public Color4f(Color color) {
      super(color.getRed() / 255.0F, color.getGreen() / 255.0F, color.getBlue() / 255.0F, color.getAlpha() / 255.0F);
   }

   public Color4f(Tuple4d ey) {
      super(ey);
   }

   public final Color get() {
      int var1 = Math.round(this.x * 255.0F);
      int var2 = Math.round(this.y * 255.0F);
      int var3 = Math.round(this.z * 255.0F);
      int var4 = Math.round(this.w * 255.0F);
      return new Color(var1, var2, var3, var4);
   }

   public Color4f() {
   }

   public Color4f(float[] arr) {
      super(arr);
   }

   public Color4f(float float1, float float2, float float3, float float4) {
      super(float1, float2, float3, float4);
   }

   public Color4f(Tuple4f eC) {
      super(eC);
   }

   public final void set(Color color) {
      this.x = color.getRed() / 255.0F;
      this.y = color.getGreen() / 255.0F;
      this.z = color.getBlue() / 255.0F;
      this.w = color.getAlpha() / 255.0F;
   }
}
