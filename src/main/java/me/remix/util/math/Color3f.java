package me.remix.util.math;

import java.awt.Color;
import java.io.Serializable;
import me.remix.util.vecmath.Tuple3d;
import me.remix.util.vecmath.Tuple3f;

public class Color3f extends Tuple3f implements Serializable {
   static final long serialVersionUID = -1861792981817493659L;

   public final void set(Color color) {
      this.x = color.getRed() / 255.0F;
      this.y = color.getGreen() / 255.0F;
      this.z = color.getBlue() / 255.0F;
   }

   public Color3f() {
   }

   public Color3f(Color color) {
      super(color.getRed() / 255.0F, color.getGreen() / 255.0F, color.getBlue() / 255.0F);
   }

   public Color3f(float[] arr) {
      super(arr);
   }

   public Color3f(Color3f eq) {
      super(eq);
   }

   public Color3f(float float1, float float2, float float3) {
      super(float1, float2, float3);
   }

   public final Color get() {
      int var1 = Math.round(this.x * 255.0F);
      int var2 = Math.round(this.y * 255.0F);
      int var3 = Math.round(this.z * 255.0F);
      return new Color(var1, var2, var3);
   }

   public Color3f(Tuple3d em) {
      super(em);
   }

   public Color3f(Tuple3f ep) {
      super(ep);
   }
}
