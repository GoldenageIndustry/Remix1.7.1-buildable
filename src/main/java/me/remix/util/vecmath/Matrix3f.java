package me.remix.util.vecmath;

import java.io.Serializable;
import me.remix.util.math.VecMathHash;
import me.remix.util.math.VecMathI18n;
import me.remix.util.math.vec.Vector3f;
import net.optifine.OptiFineConfigurationException;

public class Matrix3f implements Serializable, Cloneable {
   public float m01;
   public float m00;
   public float m12;
   private static final double EPSILON = 1.0E-8;
   public float m22;
   public float m20;
   public float m21;
   static final long serialVersionUID = 329697160112089834L;
   public float m11;
   public float m10;
   public float m02;

   public final void transpose() {
      float var1 = this.m10;
      this.m10 = this.m01;
      this.m01 = var1;
      var1 = this.m20;
      this.m20 = this.m02;
      this.m02 = var1;
      var1 = this.m21;
      this.m21 = this.m12;
      this.m12 = var1;
   }

   public final void rotZ(float float1) {
      float var2 = (float)Math.sin(float1);
      float var3 = (float)Math.cos(float1);
      this.m00 = var3;
      this.m01 = -var2;
      this.m02 = 0.0F;
      this.m10 = var2;
      this.m11 = var3;
      this.m12 = 0.0F;
      this.m20 = 0.0F;
      this.m21 = 0.0F;
      this.m22 = 1.0F;
   }

   public Matrix3f() {
      this.m00 = 0.0F;
      this.m01 = 0.0F;
      this.m02 = 0.0F;
      this.m10 = 0.0F;
      this.m11 = 0.0F;
      this.m12 = 0.0F;
      this.m20 = 0.0F;
      this.m21 = 0.0F;
      this.m22 = 0.0F;
   }

   public final void identity() {
      this.m00 = 0.0F;
      this.m01 = 0.0F;
      this.m02 = 0.0F;
      this.m10 = 0.0F;
      this.m11 = 0.0F;
      this.m12 = 0.0F;
      this.m20 = 0.0F;
      this.m21 = 0.0F;
      this.m22 = 0.0F;
   }

   public boolean epsilonEquals(Matrix3f cW, float float2) {
      boolean var3 = true;
      if (Math.abs(this.m00 - cW.m00) > float2) {
         var3 = false;
      }

      if (Math.abs(this.m01 - cW.m01) > float2) {
         var3 = false;
      }

      if (Math.abs(this.m02 - cW.m02) > float2) {
         var3 = false;
      }

      if (Math.abs(this.m10 - cW.m10) > float2) {
         var3 = false;
      }

      if (Math.abs(this.m11 - cW.m11) > float2) {
         var3 = false;
      }

      if (Math.abs(this.m12 - cW.m12) > float2) {
         var3 = false;
      }

      if (Math.abs(this.m20 - cW.m20) > float2) {
         var3 = false;
      }

      if (Math.abs(this.m21 - cW.m21) > float2) {
         var3 = false;
      }

      if (Math.abs(this.m22 - cW.m22) > float2) {
         var3 = false;
      }

      return var3;
   }

   public final void m_do(int integer, float[] arr) {
      switch (integer) {
         case 0:
            this.m00 = arr[0];
            this.m10 = arr[1];
            this.m20 = arr[2];
            break;
         case 1:
            this.m01 = arr[0];
            this.m11 = arr[1];
            this.m21 = arr[2];
            break;
         case 2:
            this.m02 = arr[0];
            this.m12 = arr[1];
            this.m22 = arr[2];
            break;
         default:
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix3f9"));
      }
   }

   public final void mul(Matrix3f cW1, Matrix3f cW2) {
      if (this != cW1 && this != cW2) {
         this.m00 = cW1.m00 * cW2.m00 + cW1.m10 * cW2.m01 + cW1.m20 * cW2.m02;
         this.m01 = cW1.m00 * cW2.m10 + cW1.m10 * cW2.m11 + cW1.m20 * cW2.m12;
         this.m02 = cW1.m00 * cW2.m20 + cW1.m10 * cW2.m21 + cW1.m20 * cW2.m22;
         this.m10 = cW1.m01 * cW2.m00 + cW1.m11 * cW2.m01 + cW1.m21 * cW2.m02;
         this.m11 = cW1.m01 * cW2.m10 + cW1.m11 * cW2.m11 + cW1.m21 * cW2.m12;
         this.m12 = cW1.m01 * cW2.m20 + cW1.m11 * cW2.m21 + cW1.m21 * cW2.m22;
         this.m20 = cW1.m02 * cW2.m00 + cW1.m12 * cW2.m01 + cW1.m22 * cW2.m02;
         this.m21 = cW1.m02 * cW2.m10 + cW1.m12 * cW2.m11 + cW1.m22 * cW2.m12;
         this.m22 = cW1.m02 * cW2.m20 + cW1.m12 * cW2.m21 + cW1.m22 * cW2.m22;
      } else {
         float var4 = cW1.m00 * cW2.m00 + cW1.m10 * cW2.m01 + cW1.m20 * cW2.m02;
         float var5 = cW1.m00 * cW2.m10 + cW1.m10 * cW2.m11 + cW1.m20 * cW2.m12;
         float var6 = cW1.m00 * cW2.m20 + cW1.m10 * cW2.m21 + cW1.m20 * cW2.m22;
         float var7 = cW1.m01 * cW2.m00 + cW1.m11 * cW2.m01 + cW1.m21 * cW2.m02;
         float var8 = cW1.m01 * cW2.m10 + cW1.m11 * cW2.m11 + cW1.m21 * cW2.m12;
         float var9 = cW1.m01 * cW2.m20 + cW1.m11 * cW2.m21 + cW1.m21 * cW2.m22;
         float var10 = cW1.m02 * cW2.m00 + cW1.m12 * cW2.m01 + cW1.m22 * cW2.m02;
         float var11 = cW1.m02 * cW2.m10 + cW1.m12 * cW2.m11 + cW1.m22 * cW2.m12;
         float var12 = cW1.m02 * cW2.m20 + cW1.m12 * cW2.m21 + cW1.m22 * cW2.m22;
         this.m00 = var4;
         this.m01 = var5;
         this.m02 = var6;
         this.m10 = var7;
         this.m11 = var8;
         this.m12 = var9;
         this.m20 = var10;
         this.m21 = var11;
         this.m22 = var12;
      }
   }

   public final float getM00() {
      return this.m12;
   }

   public final float determinantFloat() {
      double[] var1 = new double[9];
      double[] var2 = new double[3];
      this.luBackSubstitute(var2, var1);
      return (float)Matrix3d.getArrayElement(var2);
   }

   public Matrix3f(Matrix3f cW) {
      this.m00 = cW.m00;
      this.m01 = cW.m01;
      this.m02 = cW.m02;
      this.m10 = cW.m10;
      this.m11 = cW.m11;
      this.m12 = cW.m12;
      this.m20 = cW.m20;
      this.m21 = cW.m21;
      this.m22 = cW.m22;
   }

   public final void invert() {
      double[] var1 = new double[9];
      double[] var2 = new double[3];
      this.luBackSubstitute(var2, var1);
      this.m00 = (float)var1[0];
      this.m01 = (float)var1[1];
      this.m02 = (float)var1[2];
      this.m10 = (float)var1[3];
      this.m11 = (float)var1[4];
      this.m12 = (float)var1[5];
      this.m20 = (float)var1[6];
      this.m21 = (float)var1[7];
      this.m22 = (float)var1[8];
   }

   public final void mulTransposeBoth(Matrix3f cW1, Matrix3f cW2) {
      if (this != cW1 && this != cW2) {
         this.m00 = cW1.m00 * cW2.m00 + cW1.m01 * cW2.m10 + cW1.m02 * cW2.m20;
         this.m01 = cW1.m00 * cW2.m01 + cW1.m01 * cW2.m11 + cW1.m02 * cW2.m21;
         this.m02 = cW1.m00 * cW2.m02 + cW1.m01 * cW2.m12 + cW1.m02 * cW2.m22;
         this.m10 = cW1.m10 * cW2.m00 + cW1.m11 * cW2.m10 + cW1.m12 * cW2.m20;
         this.m11 = cW1.m10 * cW2.m01 + cW1.m11 * cW2.m11 + cW1.m12 * cW2.m21;
         this.m12 = cW1.m10 * cW2.m02 + cW1.m11 * cW2.m12 + cW1.m12 * cW2.m22;
         this.m20 = cW1.m20 * cW2.m00 + cW1.m21 * cW2.m10 + cW1.m22 * cW2.m20;
         this.m21 = cW1.m20 * cW2.m01 + cW1.m21 * cW2.m11 + cW1.m22 * cW2.m21;
         this.m22 = cW1.m20 * cW2.m02 + cW1.m21 * cW2.m12 + cW1.m22 * cW2.m22;
      } else {
         float var4 = cW1.m00 * cW2.m00 + cW1.m01 * cW2.m10 + cW1.m02 * cW2.m20;
         float var5 = cW1.m00 * cW2.m01 + cW1.m01 * cW2.m11 + cW1.m02 * cW2.m21;
         float var6 = cW1.m00 * cW2.m02 + cW1.m01 * cW2.m12 + cW1.m02 * cW2.m22;
         float var7 = cW1.m10 * cW2.m00 + cW1.m11 * cW2.m10 + cW1.m12 * cW2.m20;
         float var8 = cW1.m10 * cW2.m01 + cW1.m11 * cW2.m11 + cW1.m12 * cW2.m21;
         float var9 = cW1.m10 * cW2.m02 + cW1.m11 * cW2.m12 + cW1.m12 * cW2.m22;
         float var10 = cW1.m20 * cW2.m00 + cW1.m21 * cW2.m10 + cW1.m22 * cW2.m20;
         float var11 = cW1.m20 * cW2.m01 + cW1.m21 * cW2.m11 + cW1.m22 * cW2.m21;
         float var12 = cW1.m20 * cW2.m02 + cW1.m21 * cW2.m12 + cW1.m22 * cW2.m22;
         this.m00 = var4;
         this.m01 = var5;
         this.m02 = var6;
         this.m10 = var7;
         this.m11 = var8;
         this.m12 = var9;
         this.m20 = var10;
         this.m21 = var11;
         this.m22 = var12;
      }
   }

   public final void setRotation(AxisAngle4d cR) {
      Tuple3f.getAxisNames();
      double var3 = Math.sqrt(cR.x * cR.x + cR.y * cR.y + cR.z * cR.z);
      if (var3 < 1.0E-8) {
         this.m00 = 1.0F;
         this.m01 = 0.0F;
         this.m02 = 0.0F;
         this.m10 = 0.0F;
         this.m11 = 1.0F;
         this.m12 = 0.0F;
         this.m20 = 0.0F;
         this.m21 = 0.0F;
         this.m22 = 1.0F;
      } else {
         var3 = 1.0 / var3;
         double var5 = cR.x * var3;
         double var7 = cR.y * var3;
         double var9 = cR.z * var3;
         double var11 = Math.sin(cR.angle);
         double var13 = Math.cos(cR.angle);
         double var15 = 1.0 - var13;
         double var17 = var5 * var9;
         double var19 = var5 * var7;
         double var21 = var7 * var9;
         this.m00 = (float)(var15 * var5 * var5 + var13);
         this.m01 = (float)(var15 * var19 - var11 * var9);
         this.m02 = (float)(var15 * var17 + var11 * var7);
         this.m10 = (float)(var15 * var19 + var11 * var9);
         this.m11 = (float)(var15 * var7 * var7 + var13);
         this.m12 = (float)(var15 * var21 - var11 * var5);
         this.m20 = (float)(var15 * var17 - var11 * var7);
         this.m21 = (float)(var15 * var21 + var11 * var5);
         this.m22 = (float)(var15 * var9 * var9 + var13);
      }
   }

   public final void setRow(int integer, Vector3f et) {
      switch (integer) {
         case 0:
            this.m00 = et.x;
            this.m01 = et.y;
            this.m02 = et.z;
            break;
         case 1:
            this.m10 = et.x;
            this.m11 = et.y;
            this.m12 = et.z;
            break;
         case 2:
            this.m20 = et.x;
            this.m21 = et.y;
            this.m22 = et.z;
            break;
         default:
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix3f6"));
      }
   }

   static boolean luDecompose(double[] var0, int[] var1) {
      double[] var3 = new double[3];
      Tuple3f.getAxisNames();
      int var6 = 0;
      int var7 = 0;
      int var4 = 3;

      while (var4-- != 0) {
         double var8 = 0.0;
         int var5 = 3;

         while (var5-- != 0) {
            double var10 = var0[var6++];
            var10 = Math.abs(var10);
            if (var10 > var8) {
               var8 = var10;
            }
         }

         if (var8 == 0.0) {
            return false;
         }

         var3[var7++] = 1.0 / var8;
      }

      byte var19 = 0;

      for (int var18 = 0; var18 < 3; var18++) {
         for (int var20 = 0; var20 < var18; var20++) {
            int var9 = var19 + 3 * var20 + var18;
            double var12 = var0[var9];
            int var24 = var20;
            int var30 = var19 + 3 * var20;

            for (int var11 = var19 + var18; var24-- != 0; var11 += 3) {
               var12 -= var0[var30] * var0[var11];
               var30++;
            }

            var0[var9] = var12;
         }

         double var14 = 0.0;
         var7 = -1;

         for (int var21 = var18; var21 < 3; var21++) {
            int var27 = var19 + 3 * var21 + var18;
            double var35 = var0[var27];
            int var25 = var18;
            int var31 = var19 + 3 * var21;

            for (int var33 = var19 + var18; var25-- != 0; var33 += 3) {
               var35 -= var0[var31] * var0[var33];
               var31++;
            }

            var0[var27] = var35;
            double var16;
            if ((var16 = var3[var21] * Math.abs(var35)) >= var14) {
               var14 = var16;
               var7 = var21;
            }
         }

         if (var7 < 0) {
            throw new RuntimeException(VecMathI18n.getMessage("Matrix3f13"));
         }

         if (var18 != var7) {
            int var26 = 3;
            int var32 = var19 + 3 * var7;
            int var34 = var19 + 3 * var18;

            while (var26-- != 0) {
               double var36 = var0[var32];
               var0[var32++] = var0[var34];
               var0[var34++] = var36;
            }

            var3[var7] = var3[var18];
         }

         var1[var18] = var7;
         if (var0[var19 + 3 * var18 + var18] == 0.0) {
            return false;
         }

         if (var18 != 2) {
            double var37 = 1.0 / var0[var19 + 3 * var18 + var18];
            int var28 = var19 + 3 * (var18 + 1) + var18;

            for (int var22 = 2 - var18; var22-- != 0; var28 += 3) {
               var0[var28] *= var37;
            }
         }
      }

      return true;
   }

   public final void add(Matrix3f cW1, Matrix3f cW2) {
      this.m00 = cW1.m00 - cW2.m00;
      this.m01 = cW1.m01 - cW2.m01;
      this.m02 = cW1.m02 - cW2.m02;
      this.m10 = cW1.m10 - cW2.m10;
      this.m11 = cW1.m11 - cW2.m11;
      this.m12 = cW1.m12 - cW2.m12;
      this.m20 = cW1.m20 - cW2.m20;
      this.m21 = cW1.m21 - cW2.m21;
      this.m22 = cW1.m22 - cW2.m22;
   }

   public final void m_int(Matrix3f cW1, Matrix3f cW2) {
      this.m00 = cW1.m00 + cW2.m00;
      this.m01 = cW1.m01 + cW2.m01;
      this.m02 = cW1.m02 + cW2.m02;
      this.m10 = cW1.m10 + cW2.m10;
      this.m11 = cW1.m11 + cW2.m11;
      this.m12 = cW1.m12 + cW2.m12;
      this.m20 = cW1.m20 + cW2.m20;
      this.m21 = cW1.m21 + cW2.m21;
      this.m22 = cW1.m22 + cW2.m22;
   }

   public final void set(Tuple3f ep) {
      float var2 = this.m00 * ep.x + this.m01 * ep.y + this.m02 * ep.z;
      float var3 = this.m10 * ep.x + this.m11 * ep.y + this.m12 * ep.z;
      float var4 = this.m20 * ep.x + this.m21 * ep.y + this.m22 * ep.z;
      ep.set(var2, var3, var4);
   }

   @Override
   public Object clone() {
      Object var1 = null;

      try {
         return (Matrix3f)super.clone();
      } catch (CloneNotSupportedException var3) {
         throw new InternalError();
      }
   }

   public final void set(AxisAngle4f cS) {
      Tuple3f.getAxisNames();
      float var3 = (float)Math.sqrt(cS.x * cS.x + cS.y * cS.y + cS.z * cS.z);
      if (var3 < 1.0E-8) {
         this.m00 = 1.0F;
         this.m01 = 0.0F;
         this.m02 = 0.0F;
         this.m10 = 0.0F;
         this.m11 = 1.0F;
         this.m12 = 0.0F;
         this.m20 = 0.0F;
         this.m21 = 0.0F;
         this.m22 = 1.0F;
      } else {
         var3 = 1.0F / var3;
         float var4 = cS.x * var3;
         float var5 = cS.y * var3;
         float var6 = cS.z * var3;
         float var7 = (float)Math.sin(cS.angle);
         float var8 = (float)Math.cos(cS.angle);
         float var9 = 1.0F - var8;
         float var10 = var4 * var6;
         float var11 = var4 * var5;
         float var12 = var5 * var6;
         this.m00 = var9 * var4 * var4 + var8;
         this.m01 = var9 * var11 - var7 * var6;
         this.m02 = var9 * var10 + var7 * var5;
         this.m10 = var9 * var11 + var7 * var6;
         this.m11 = var9 * var5 * var5 + var8;
         this.m12 = var9 * var12 - var7 * var4;
         this.m20 = var9 * var10 - var7 * var5;
         this.m21 = var9 * var12 + var7 * var4;
         this.m22 = var9 * var6 * var6 + var8;
      }
   }

   public final void m_int(Matrix3f cW) {
      float var2 = this.m00 * cW.m00 + this.m01 * cW.m10 + this.m02 * cW.m20;
      float var3 = this.m00 * cW.m01 + this.m01 * cW.m11 + this.m02 * cW.m21;
      float var4 = this.m00 * cW.m02 + this.m01 * cW.m12 + this.m02 * cW.m22;
      float var5 = this.m10 * cW.m00 + this.m11 * cW.m10 + this.m12 * cW.m20;
      float var6 = this.m10 * cW.m01 + this.m11 * cW.m11 + this.m12 * cW.m21;
      float var7 = this.m10 * cW.m02 + this.m11 * cW.m12 + this.m12 * cW.m22;
      float var8 = this.m20 * cW.m00 + this.m21 * cW.m10 + this.m22 * cW.m20;
      float var9 = this.m20 * cW.m01 + this.m21 * cW.m11 + this.m22 * cW.m21;
      float var10 = this.m20 * cW.m02 + this.m21 * cW.m12 + this.m22 * cW.m22;
      this.m00 = var2;
      this.m01 = var3;
      this.m02 = var4;
      this.m10 = var5;
      this.m11 = var6;
      this.m12 = var7;
      this.m20 = var8;
      this.m21 = var9;
      this.m22 = var10;
   }

   public final void m_byte(float float1) {
      float var2 = (float)Math.sin(float1);
      float var3 = (float)Math.cos(float1);
      this.m00 = var3;
      this.m01 = 0.0F;
      this.m02 = var2;
      this.m10 = 0.0F;
      this.m11 = 1.0F;
      this.m12 = 0.0F;
      this.m20 = -var2;
      this.m21 = 0.0F;
      this.m22 = var3;
   }

   public final void setZero(Matrix3f cW) {
      float var2 = 1.0F / (float)Math.sqrt(cW.m00 * cW.m00 + cW.m10 * cW.m10 + cW.m20 * cW.m20);
      this.m00 = cW.m00 * var2;
      this.m10 = cW.m10 * var2;
      this.m20 = cW.m20 * var2;
      var2 = 1.0F / (float)Math.sqrt(cW.m01 * cW.m01 + cW.m11 * cW.m11 + cW.m21 * cW.m21);
      this.m01 = cW.m01 * var2;
      this.m11 = cW.m11 * var2;
      this.m21 = cW.m21 * var2;
      this.m02 = this.m10 * this.m21 - this.m11 * this.m20;
      this.m12 = this.m01 * this.m20 - this.m00 * this.m21;
      this.m22 = this.m00 * this.m11 - this.m01 * this.m10;
   }

   public final void m_if(int integer, float[] arr) {
      if (integer == 0) {
         arr[0] = this.m00;
         arr[1] = this.m10;
         arr[2] = this.m20;
      } else if (integer == 1) {
         arr[0] = this.m01;
         arr[1] = this.m11;
         arr[2] = this.m21;
      } else {
         if (integer != 2) {
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix3f3"));
         }

         arr[0] = this.m02;
         arr[1] = this.m12;
         arr[2] = this.m22;
      }
   }

   public final void mulTransposeRight(Matrix3f cW1, Matrix3f cW2) {
      if (this != cW1 && this != cW2) {
         this.m00 = cW1.m00 * cW2.m00 + cW1.m10 * cW2.m10 + cW1.m20 * cW2.m20;
         this.m01 = cW1.m00 * cW2.m01 + cW1.m10 * cW2.m11 + cW1.m20 * cW2.m21;
         this.m02 = cW1.m00 * cW2.m02 + cW1.m10 * cW2.m12 + cW1.m20 * cW2.m22;
         this.m10 = cW1.m01 * cW2.m00 + cW1.m11 * cW2.m10 + cW1.m21 * cW2.m20;
         this.m11 = cW1.m01 * cW2.m01 + cW1.m11 * cW2.m11 + cW1.m21 * cW2.m21;
         this.m12 = cW1.m01 * cW2.m02 + cW1.m11 * cW2.m12 + cW1.m21 * cW2.m22;
         this.m20 = cW1.m02 * cW2.m00 + cW1.m12 * cW2.m10 + cW1.m22 * cW2.m20;
         this.m21 = cW1.m02 * cW2.m01 + cW1.m12 * cW2.m11 + cW1.m22 * cW2.m21;
         this.m22 = cW1.m02 * cW2.m02 + cW1.m12 * cW2.m12 + cW1.m22 * cW2.m22;
      } else {
         float var4 = cW1.m00 * cW2.m00 + cW1.m10 * cW2.m10 + cW1.m20 * cW2.m20;
         float var5 = cW1.m00 * cW2.m01 + cW1.m10 * cW2.m11 + cW1.m20 * cW2.m21;
         float var6 = cW1.m00 * cW2.m02 + cW1.m10 * cW2.m12 + cW1.m20 * cW2.m22;
         float var7 = cW1.m01 * cW2.m00 + cW1.m11 * cW2.m10 + cW1.m21 * cW2.m20;
         float var8 = cW1.m01 * cW2.m01 + cW1.m11 * cW2.m11 + cW1.m21 * cW2.m21;
         float var9 = cW1.m01 * cW2.m02 + cW1.m11 * cW2.m12 + cW1.m21 * cW2.m22;
         float var10 = cW1.m02 * cW2.m00 + cW1.m12 * cW2.m10 + cW1.m22 * cW2.m20;
         float var11 = cW1.m02 * cW2.m01 + cW1.m12 * cW2.m11 + cW1.m22 * cW2.m21;
         float var12 = cW1.m02 * cW2.m02 + cW1.m12 * cW2.m12 + cW1.m22 * cW2.m22;
         this.m00 = var4;
         this.m01 = var5;
         this.m02 = var6;
         this.m10 = var7;
         this.m11 = var8;
         this.m12 = var9;
         this.m20 = var10;
         this.m21 = var11;
         this.m22 = var12;
      }
   }

   public final void negate(Matrix3f cW) {
      this.invert(cW);
   }

   static void luDecomposition(double[] arr1, int[] arr, double[] arr3) {
      Tuple3f.getAxisNames();
      byte var9 = 0;

      for (int var8 = 0; var8 < 3; var8++) {
         int var10 = var8;
         int var5 = -1;

         for (int var4 = 0; var4 < 3; var4++) {
            int var6 = arr[var9 + var4];
            double var12 = arr3[var10 + 3 * var6];
            arr3[var10 + 3 * var6] = arr3[var10 + 3 * var4];
            if (var5 >= 0) {
               int var11 = var4 * 3;

               for (int var7 = var5; var7 <= var4 - 1; var7++) {
                  var12 -= arr1[var11 + var7] * arr3[var10 + 3 * var7];
               }
            } else if (var12 != 0.0) {
               var5 = var4;
            }

            arr3[var10 + 3 * var4] = var12;
         }

         int var14 = 6;
         arr3[var10 + 6] = arr3[var10 + 6] / arr1[var14 + 2];
         var14 -= 3;
         arr3[var10 + 3] = (arr3[var10 + 3] - arr1[var14 + 2] * arr3[var10 + 6]) / arr1[var14 + 1];
         var14 -= 3;
         arr3[var10 + 0] = (arr3[var10 + 0] - arr1[var14 + 1] * arr3[var10 + 3] - arr1[var14 + 2] * arr3[var10 + 6]) / arr1[var14 + 0];
      }
   }

   public final void reset() {
      this.m00 = 1.0F;
      this.m01 = 0.0F;
      this.m02 = 0.0F;
      this.m10 = 0.0F;
      this.m11 = 1.0F;
      this.m12 = 0.0F;
      this.m20 = 0.0F;
      this.m21 = 0.0F;
      this.m22 = 1.0F;
   }

   public boolean equals(Matrix3f cW) {
      try {
         return this.m00 == cW.m00
            && this.m01 == cW.m01
            && this.m02 == cW.m02
            && this.m10 == cW.m10
            && this.m11 == cW.m11
            && this.m12 == cW.m12
            && this.m20 == cW.m20
            && this.m21 == cW.m21
            && this.m22 == cW.m22;
      } catch (NullPointerException var3) {
         return false;
      }
   }

   public final void m_if(int integer, Vector3f et) {
      if (integer == 0) {
         et.x = this.m00;
         et.y = this.m10;
         et.z = this.m20;
      } else if (integer == 1) {
         et.x = this.m01;
         et.y = this.m11;
         et.z = this.m21;
      } else {
         if (integer != 2) {
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix3f3"));
         }

         et.x = this.m02;
         et.y = this.m12;
         et.z = this.m22;
      }
   }

   public final void mulTransposeLeft(Matrix3f cW1, Matrix3f cW2) {
      if (this != cW1 && this != cW2) {
         this.m00 = cW1.m00 * cW2.m00 + cW1.m01 * cW2.m01 + cW1.m02 * cW2.m02;
         this.m01 = cW1.m00 * cW2.m10 + cW1.m01 * cW2.m11 + cW1.m02 * cW2.m12;
         this.m02 = cW1.m00 * cW2.m20 + cW1.m01 * cW2.m21 + cW1.m02 * cW2.m22;
         this.m10 = cW1.m10 * cW2.m00 + cW1.m11 * cW2.m01 + cW1.m12 * cW2.m02;
         this.m11 = cW1.m10 * cW2.m10 + cW1.m11 * cW2.m11 + cW1.m12 * cW2.m12;
         this.m12 = cW1.m10 * cW2.m20 + cW1.m11 * cW2.m21 + cW1.m12 * cW2.m22;
         this.m20 = cW1.m20 * cW2.m00 + cW1.m21 * cW2.m01 + cW1.m22 * cW2.m02;
         this.m21 = cW1.m20 * cW2.m10 + cW1.m21 * cW2.m11 + cW1.m22 * cW2.m12;
         this.m22 = cW1.m20 * cW2.m20 + cW1.m21 * cW2.m21 + cW1.m22 * cW2.m22;
      } else {
         float var4 = cW1.m00 * cW2.m00 + cW1.m01 * cW2.m01 + cW1.m02 * cW2.m02;
         float var5 = cW1.m00 * cW2.m10 + cW1.m01 * cW2.m11 + cW1.m02 * cW2.m12;
         float var6 = cW1.m00 * cW2.m20 + cW1.m01 * cW2.m21 + cW1.m02 * cW2.m22;
         float var7 = cW1.m10 * cW2.m00 + cW1.m11 * cW2.m01 + cW1.m12 * cW2.m02;
         float var8 = cW1.m10 * cW2.m10 + cW1.m11 * cW2.m11 + cW1.m12 * cW2.m12;
         float var9 = cW1.m10 * cW2.m20 + cW1.m11 * cW2.m21 + cW1.m12 * cW2.m22;
         float var10 = cW1.m20 * cW2.m00 + cW1.m21 * cW2.m01 + cW1.m22 * cW2.m02;
         float var11 = cW1.m20 * cW2.m10 + cW1.m21 * cW2.m11 + cW1.m22 * cW2.m12;
         float var12 = cW1.m20 * cW2.m20 + cW1.m21 * cW2.m21 + cW1.m22 * cW2.m22;
         this.m00 = var4;
         this.m01 = var5;
         this.m02 = var6;
         this.m10 = var7;
         this.m11 = var8;
         this.m12 = var9;
         this.m20 = var10;
         this.m21 = var11;
         this.m22 = var12;
      }
   }

   public final void setElement(int integer1, int integer2, float float3) {
      switch (integer1) {
         case 0:
            switch (integer2) {
               case 0:
                  this.m00 = float3;
                  return;
               case 1:
                  this.m01 = float3;
                  return;
               case 2:
                  this.m02 = float3;
                  return;
               default:
                  throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix3f0"));
            }
         case 1:
            switch (integer2) {
               case 0:
                  this.m10 = float3;
                  return;
               case 1:
                  this.m11 = float3;
                  return;
               case 2:
                  this.m12 = float3;
                  return;
               default:
                  throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix3f0"));
            }
         case 2:
            switch (integer2) {
               case 0:
                  this.m20 = float3;
                  return;
               case 1:
                  this.m21 = float3;
                  return;
               case 2:
                  this.m22 = float3;
                  return;
               default:
                  throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix3f0"));
            }
         default:
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix3f0"));
      }
   }

   public final float getElement(int integer1, int integer2) {
      switch (integer1) {
         case 0:
            switch (integer2) {
               case 0:
                  return this.m00;
               case 1:
                  return this.m01;
               case 2:
                  return this.m02;
               default:
                  throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix3f5"));
            }
         case 1:
            switch (integer2) {
               case 0:
                  return this.m10;
               case 1:
                  return this.m11;
               case 2:
                  return this.m12;
               default:
                  throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix3f5"));
            }
         case 2:
            switch (integer2) {
               case 0:
                  return this.m20;
               case 1:
                  return this.m21;
               case 2:
                  return this.m22;
            }
         default:
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix3f5"));
      }
   }

   void luBackSubstitute(double[] arr1, double[] arr2) {
      double[] var3 = new double[]{this.m00, this.m01, this.m02, this.m10, this.m11, this.m12, this.m20, this.m21, this.m22};
      Matrix3d.eigenDecompose(var3, arr1, arr2);
   }

   public final void setRow(int integer, float[] arr) {
      switch (integer) {
         case 0:
            this.m00 = arr[0];
            this.m01 = arr[1];
            this.m02 = arr[2];
            break;
         case 1:
            this.m10 = arr[0];
            this.m11 = arr[1];
            this.m12 = arr[2];
            break;
         case 2:
            this.m20 = arr[0];
            this.m21 = arr[1];
            this.m22 = arr[2];
            break;
         default:
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix3f6"));
      }
   }

   public final void setIdentity() {
      this.m00 = -this.m00;
      this.m01 = -this.m01;
      this.m02 = -this.m02;
      this.m10 = -this.m10;
      this.m11 = -this.m11;
      this.m12 = -this.m12;
      this.m20 = -this.m20;
      this.m21 = -this.m21;
      this.m22 = -this.m22;
   }

   @Override
   public boolean equals(Object object) {
      try {
         Matrix3f var2 = (Matrix3f)object;
         return this.m00 == var2.m00
            && this.m01 == var2.m01
            && this.m02 == var2.m02
            && this.m10 == var2.m10
            && this.m11 == var2.m11
            && this.m12 == var2.m12
            && this.m20 == var2.m20
            && this.m21 == var2.m21
            && this.m22 == var2.m22;
      } catch (ClassCastException var3) {
         return false;
      } catch (NullPointerException var4) {
         return false;
      }
   }

   public final void m_for(int integer, Vector3f et) {
      switch (integer) {
         case 0:
            this.m00 = et.x;
            this.m10 = et.y;
            this.m20 = et.z;
            break;
         case 1:
            this.m01 = et.x;
            this.m11 = et.y;
            this.m21 = et.z;
            break;
         case 2:
            this.m02 = et.x;
            this.m12 = et.y;
            this.m22 = et.z;
            break;
         default:
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix3f9"));
      }
   }

   public final void m_long(float float1) {
      this.m02 = float1;
   }

   public Matrix3f(Matrix3d cV) {
      this.m00 = (float)cV.m00;
      this.m01 = (float)cV.m01;
      this.m02 = (float)cV.m02;
      this.m10 = (float)cV.m10;
      this.m11 = (float)cV.m11;
      this.m12 = (float)cV.m12;
      this.m20 = (float)cV.m20_old;
      this.m21 = (float)cV.m20;
      this.m22 = (float)cV.m22;
   }

   public final void add(Matrix3f cW) {
      double[] var2 = new double[9];
      double[] var3 = new double[9];
      double[] var4 = new double[3];
      var2[0] = cW.m00;
      var2[1] = cW.m01;
      var2[2] = cW.m02;
      var2[3] = cW.m10;
      var2[4] = cW.m11;
      var2[5] = cW.m12;
      var2[6] = cW.m20;
      var2[7] = cW.m21;
      var2[8] = cW.m22;
      Matrix3d.eigenDecompose(var2, var4, var3);
      this.m00 = (float)var3[0];
      this.m01 = (float)var3[1];
      this.m02 = (float)var3[2];
      this.m10 = (float)var3[3];
      this.m11 = (float)var3[4];
      this.m12 = (float)var3[5];
      this.m20 = (float)var3[6];
      this.m21 = (float)var3[7];
      this.m22 = (float)var3[8];
   }

   public final float getM01() {
      return this.m20;
   }

   public final void m_new(float float1) {
      double[] var2 = new double[9];
      double[] var3 = new double[3];
      this.luBackSubstitute(var3, var2);
      this.m00 = (float)(var2[0] * float1);
      this.m01 = (float)(var2[1] * float1);
      this.m02 = (float)(var2[2] * float1);
      this.m10 = (float)(var2[3] * float1);
      this.m11 = (float)(var2[4] * float1);
      this.m12 = (float)(var2[5] * float1);
      this.m20 = (float)(var2[6] * float1);
      this.m21 = (float)(var2[7] * float1);
      this.m22 = (float)(var2[8] * float1);
   }

   public final float getM12() {
      return this.m11;
   }

   public final void rotY(float float1) {
      this.m00 = float1;
      this.m01 = 0.0F;
      this.m02 = 0.0F;
      this.m10 = 0.0F;
      this.m11 = float1;
      this.m12 = 0.0F;
      this.m20 = 0.0F;
      this.m21 = 0.0F;
      this.m22 = float1;
   }

   public final void m_this(float float1) {
      this.m20 = float1;
   }

   public final void setColumn(int integer, float float2, float float3, float float4) {
      switch (integer) {
         case 0:
            this.m00 = float2;
            this.m01 = float3;
            this.m02 = float4;
            break;
         case 1:
            this.m10 = float2;
            this.m11 = float3;
            this.m12 = float4;
            break;
         case 2:
            this.m20 = float2;
            this.m21 = float3;
            this.m22 = float4;
            break;
         default:
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix3f6"));
      }
   }

   @Override
   public int hashCode() {
      long var1 = 1L;
      var1 = VecMathHash.hash(var1, this.m00);
      var1 = VecMathHash.hash(var1, this.m01);
      var1 = VecMathHash.hash(var1, this.m02);
      var1 = VecMathHash.hash(var1, this.m10);
      var1 = VecMathHash.hash(var1, this.m11);
      var1 = VecMathHash.hash(var1, this.m12);
      var1 = VecMathHash.hash(var1, this.m20);
      var1 = VecMathHash.hash(var1, this.m21);
      var1 = VecMathHash.hash(var1, this.m22);
      return VecMathHash.toInt(var1);
   }

   public final float getM20() {
      return this.m00;
   }

   public final void transpose(Matrix3f cW) {
      if (this != cW) {
         this.m00 = cW.m00;
         this.m01 = cW.m10;
         this.m02 = cW.m20;
         this.m10 = cW.m01;
         this.m11 = cW.m11;
         this.m12 = cW.m21;
         this.m20 = cW.m02;
         this.m21 = cW.m12;
         this.m22 = cW.m22;
      } else {
         this.transpose();
      }
   }

   public Matrix3f(float[] arr) {
      this.m00 = arr[0];
      this.m01 = arr[1];
      this.m02 = arr[2];
      this.m10 = arr[3];
      this.m11 = arr[4];
      this.m12 = arr[5];
      this.m20 = arr[6];
      this.m21 = arr[7];
      this.m22 = arr[8];
   }

   public final void m_break(float float1) {
      this.m12 = float1;
   }

   public Matrix3f(float float1, float float2, float float3, float float4, float float5, float float6, float float7, float float8, float float9) {
      this.m00 = float1;
      this.m01 = float2;
      this.m02 = float3;
      this.m10 = float4;
      this.m11 = float5;
      this.m12 = float6;
      this.m20 = float7;
      this.m21 = float8;
      this.m22 = float9;
   }

   public final float getM21() {
      return this.m22;
   }

   public final void normalize() {
      float var1 = 1.0F / (float)Math.sqrt(this.m00 * this.m00 + this.m10 * this.m10 + this.m20 * this.m20);
      this.m00 *= var1;
      this.m10 *= var1;
      this.m20 *= var1;
      var1 = 1.0F / (float)Math.sqrt(this.m01 * this.m01 + this.m11 * this.m11 + this.m21 * this.m21);
      this.m01 *= var1;
      this.m11 *= var1;
      this.m21 *= var1;
      this.m02 = this.m10 * this.m21 - this.m11 * this.m20;
      this.m12 = this.m01 * this.m20 - this.m00 * this.m21;
      this.m22 = this.m00 * this.m11 - this.m01 * this.m10;
   }

   public final void setRow(int integer, float float2, float float3, float float4) {
      switch (integer) {
         case 0:
            this.m00 = float2;
            this.m10 = float3;
            this.m20 = float4;
            break;
         case 1:
            this.m01 = float2;
            this.m11 = float3;
            this.m21 = float4;
            break;
         case 2:
            this.m02 = float2;
            this.m12 = float3;
            this.m22 = float4;
            break;
         default:
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix3f9"));
      }
   }

   private final void invert(Matrix3f cW) {
      Tuple3f.getAxisNames();
      double[] var3 = new double[9];
      double[] var4 = new double[9];
      int[] var5 = new int[3];
      var3[0] = cW.m00;
      var3[1] = cW.m01;
      var3[2] = cW.m02;
      var3[3] = cW.m10;
      var3[4] = cW.m11;
      var3[5] = cW.m12;
      var3[6] = cW.m20;
      var3[7] = cW.m21;
      var3[8] = cW.m22;
      if (!luDecompose(var3, var5)) {
         throw new OptiFineConfigurationException(VecMathI18n.getMessage("Matrix3f12"));
      }

      for (int var6 = 0; var6 < 9; var6++) {
         var4[var6] = 0.0;
      }

      var4[0] = 1.0;
      var4[4] = 1.0;
      var4[8] = 1.0;
      luDecomposition(var3, var5, var4);
      this.m00 = (float)var4[0];
      this.m01 = (float)var4[1];
      this.m02 = (float)var4[2];
      this.m10 = (float)var4[3];
      this.m11 = (float)var4[4];
      this.m12 = (float)var4[5];
      this.m20 = (float)var4[6];
      this.m21 = (float)var4[7];
      this.m22 = (float)var4[8];
   }

   public final void setIdentityScale(float float1) {
      float var2 = (float)Math.sin(float1);
      float var3 = (float)Math.cos(float1);
      this.m00 = 1.0F;
      this.m01 = 0.0F;
      this.m02 = 0.0F;
      this.m10 = 0.0F;
      this.m11 = var3;
      this.m12 = -var2;
      this.m20 = 0.0F;
      this.m21 = var2;
      this.m22 = var3;
   }

   public final float determinant() {
      return this.m00 * (this.m11 * this.m22 - this.m12 * this.m21)
         + this.m01 * (this.m12 * this.m20 - this.m10 * this.m22)
         + this.m02 * (this.m10 * this.m21 - this.m11 * this.m20);
   }

   public final float getM22() {
      return this.m02;
   }

   public final float getM02() {
      return this.m01;
   }

   public final void rotX(float float1) {
      this.m00 = float1;
   }

   public final float getM10() {
      return this.m10;
   }

   public final void setColumn(int integer, Vector3f et) {
      if (integer == 0) {
         et.x = this.m00;
         et.y = this.m01;
         et.z = this.m02;
      } else if (integer == 1) {
         et.x = this.m10;
         et.y = this.m11;
         et.z = this.m12;
      } else {
         if (integer != 2) {
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix3f1"));
         }

         et.x = this.m20;
         et.y = this.m21;
         et.z = this.m22;
      }
   }

   public final void set(Matrix3f cW) {
      double[] var2 = new double[9];
      double[] var3 = new double[9];
      double[] var4 = new double[3];
      var2[0] = this.m00 * cW.m00 + this.m01 * cW.m10 + this.m02 * cW.m20;
      var2[1] = this.m00 * cW.m01 + this.m01 * cW.m11 + this.m02 * cW.m21;
      var2[2] = this.m00 * cW.m02 + this.m01 * cW.m12 + this.m02 * cW.m22;
      var2[3] = this.m10 * cW.m00 + this.m11 * cW.m10 + this.m12 * cW.m20;
      var2[4] = this.m10 * cW.m01 + this.m11 * cW.m11 + this.m12 * cW.m21;
      var2[5] = this.m10 * cW.m02 + this.m11 * cW.m12 + this.m12 * cW.m22;
      var2[6] = this.m20 * cW.m00 + this.m21 * cW.m10 + this.m22 * cW.m20;
      var2[7] = this.m20 * cW.m01 + this.m21 * cW.m11 + this.m22 * cW.m21;
      var2[8] = this.m20 * cW.m02 + this.m21 * cW.m12 + this.m22 * cW.m22;
      Matrix3d.eigenDecompose(var2, var4, var3);
      this.m00 = (float)var3[0];
      this.m01 = (float)var3[1];
      this.m02 = (float)var3[2];
      this.m10 = (float)var3[3];
      this.m11 = (float)var3[4];
      this.m12 = (float)var3[5];
      this.m20 = (float)var3[6];
      this.m21 = (float)var3[7];
      this.m22 = (float)var3[8];
   }

   public final void setZero() {
      this.invert(this);
   }

   @Override
   public String toString() {
      return this.m00
         + ", "
         + this.m01
         + ", "
         + this.m02
         + "\n"
         + this.m10
         + ", "
         + this.m11
         + ", "
         + this.m12
         + "\n"
         + this.m20
         + ", "
         + this.m21
         + ", "
         + this.m22
         + "\n";
   }

   public final void setScale(float float1) {
      this.m10 = float1;
   }

   public final float getM11() {
      return this.m21;
   }

   public final void sub(Matrix3f cW1, Matrix3f cW2) {
      double[] var3 = new double[9];
      double[] var4 = new double[9];
      double[] var5 = new double[3];
      var3[0] = cW1.m00 * cW2.m00 + cW1.m01 * cW2.m10 + cW1.m02 * cW2.m20;
      var3[1] = cW1.m00 * cW2.m01 + cW1.m01 * cW2.m11 + cW1.m02 * cW2.m21;
      var3[2] = cW1.m00 * cW2.m02 + cW1.m01 * cW2.m12 + cW1.m02 * cW2.m22;
      var3[3] = cW1.m10 * cW2.m00 + cW1.m11 * cW2.m10 + cW1.m12 * cW2.m20;
      var3[4] = cW1.m10 * cW2.m01 + cW1.m11 * cW2.m11 + cW1.m12 * cW2.m21;
      var3[5] = cW1.m10 * cW2.m02 + cW1.m11 * cW2.m12 + cW1.m12 * cW2.m22;
      var3[6] = cW1.m20 * cW2.m00 + cW1.m21 * cW2.m10 + cW1.m22 * cW2.m20;
      var3[7] = cW1.m20 * cW2.m01 + cW1.m21 * cW2.m11 + cW1.m22 * cW2.m21;
      var3[8] = cW1.m20 * cW2.m02 + cW1.m21 * cW2.m12 + cW1.m22 * cW2.m22;
      Matrix3d.eigenDecompose(var3, var5, var4);
      this.m00 = (float)var4[0];
      this.m01 = (float)var4[1];
      this.m02 = (float)var4[2];
      this.m10 = (float)var4[3];
      this.m11 = (float)var4[4];
      this.m12 = (float)var4[5];
      this.m20 = (float)var4[6];
      this.m21 = (float)var4[7];
      this.m22 = (float)var4[8];
   }

   public final void setColumn(int integer, float[] arr) {
      if (integer == 0) {
         arr[0] = this.m00;
         arr[1] = this.m01;
         arr[2] = this.m02;
      } else if (integer == 1) {
         arr[0] = this.m10;
         arr[1] = this.m11;
         arr[2] = this.m12;
      } else {
         if (integer != 2) {
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix3f1"));
         }

         arr[0] = this.m20;
         arr[1] = this.m21;
         arr[2] = this.m22;
      }
   }
}
