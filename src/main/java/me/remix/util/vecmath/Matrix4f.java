package me.remix.util.vecmath;

import java.io.Serializable;
import me.remix.util.math.VecMathHash;
import me.remix.util.math.VecMathI18n;
import me.remix.util.math.vec.Vector3f;
import me.remix.util.math.vec.Vector4f;
import net.optifine.OptiFineConfigurationException;

public class Matrix4f implements Serializable, Cloneable {
   public float m32;
   public float m30;
   public float m01;
   public float m00;
   public float m31;
   public float m33;
   private static final double EPSILON = 1.0E-8;
   public float m22;
   public float m12;
   public float m20;
   public float m03;
   public float m21;
   public float m11;
   public float m02;
   public float m10;
   static final long serialVersionUID = -8405036035410109353L;
   public float m13;
   public float m23;

   public final void m_do(int integer, float[] arr) {
      switch (integer) {
         case 0:
            this.m00 = arr[0];
            this.m10 = arr[1];
            this.m20 = arr[2];
            this.m30 = arr[3];
            break;
         case 1:
            this.m01 = arr[0];
            this.m11 = arr[1];
            this.m21 = arr[2];
            this.m31 = arr[3];
            break;
         case 2:
            this.m02 = arr[0];
            this.m12 = arr[1];
            this.m22 = arr[2];
            this.m32 = arr[3];
            break;
         case 3:
            this.m03 = arr[0];
            this.m13 = arr[1];
            this.m23 = arr[2];
            this.m33 = arr[3];
            break;
         default:
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4f9"));
      }
   }

   public final void setM21(float float1) {
      this.m00 += float1;
      this.m01 += float1;
      this.m02 += float1;
      this.m03 += float1;
      this.m10 += float1;
      this.m11 += float1;
      this.m12 += float1;
      this.m13 += float1;
      this.m20 += float1;
      this.m21 += float1;
      this.m22 += float1;
      this.m23 += float1;
      this.m30 += float1;
      this.m31 += float1;
      this.m32 += float1;
      this.m33 += float1;
   }

   public final void setColumn(int integer, Vector4f eH) {
      if (integer == 0) {
         eH.x = this.m00;
         eH.y = this.m01;
         eH.z = this.m02;
         eH.w = this.m03;
      } else if (integer == 1) {
         eH.x = this.m10;
         eH.y = this.m11;
         eH.z = this.m12;
         eH.w = this.m13;
      } else if (integer == 2) {
         eH.x = this.m20;
         eH.y = this.m21;
         eH.z = this.m22;
         eH.w = this.m23;
      } else {
         if (integer != 3) {
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4f2"));
         }

         eH.x = this.m30;
         eH.y = this.m31;
         eH.z = this.m32;
         eH.w = this.m33;
      }
   }

   public final void getRow(int integer, Vector4f eH) {
      if (integer == 0) {
         eH.x = this.m00;
         eH.y = this.m10;
         eH.z = this.m20;
         eH.w = this.m30;
      } else if (integer == 1) {
         eH.x = this.m01;
         eH.y = this.m11;
         eH.z = this.m21;
         eH.w = this.m31;
      } else if (integer == 2) {
         eH.x = this.m02;
         eH.y = this.m12;
         eH.z = this.m22;
         eH.w = this.m32;
      } else {
         if (integer != 3) {
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4f4"));
         }

         eH.x = this.m03;
         eH.y = this.m13;
         eH.z = this.m23;
         eH.w = this.m33;
      }
   }

   public final void setRow(int integer, float[] arr) {
      switch (integer) {
         case 0:
            this.m00 = arr[0];
            this.m01 = arr[1];
            this.m02 = arr[2];
            this.m03 = arr[3];
            break;
         case 1:
            this.m10 = arr[0];
            this.m11 = arr[1];
            this.m12 = arr[2];
            this.m13 = arr[3];
            break;
         case 2:
            this.m20 = arr[0];
            this.m21 = arr[1];
            this.m22 = arr[2];
            this.m23 = arr[3];
            break;
         case 3:
            this.m30 = arr[0];
            this.m31 = arr[1];
            this.m32 = arr[2];
            this.m33 = arr[3];
            break;
         default:
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4f6"));
      }
   }

   public final void normalize() {
      this.m00 = 1.0F;
      this.m01 = 0.0F;
      this.m02 = 0.0F;
      this.m03 = 0.0F;
      this.m10 = 0.0F;
      this.m11 = 1.0F;
      this.m12 = 0.0F;
      this.m13 = 0.0F;
      this.m20 = 0.0F;
      this.m21 = 0.0F;
      this.m22 = 1.0F;
      this.m23 = 0.0F;
      this.m30 = 0.0F;
      this.m31 = 0.0F;
      this.m32 = 0.0F;
      this.m33 = 1.0F;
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
               case 3:
                  return this.m03;
               default:
                  throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4f1"));
            }
         case 1:
            switch (integer2) {
               case 0:
                  return this.m10;
               case 1:
                  return this.m11;
               case 2:
                  return this.m12;
               case 3:
                  return this.m13;
               default:
                  throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4f1"));
            }
         case 2:
            switch (integer2) {
               case 0:
                  return this.m20;
               case 1:
                  return this.m21;
               case 2:
                  return this.m22;
               case 3:
                  return this.m23;
               default:
                  throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4f1"));
            }
         case 3:
            switch (integer2) {
               case 0:
                  return this.m30;
               case 1:
                  return this.m31;
               case 2:
                  return this.m32;
               case 3:
                  return this.m33;
            }
         default:
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4f1"));
      }
   }

   public final float getM23() {
      return this.m01;
   }

   public final float getRotation(Matrix3f cW, Vector3f et) {
      double[] var3 = new double[9];
      double[] var4 = new double[3];
      this.invert(var4, var3);
      cW.m00 = (float)var3[0];
      cW.m01 = (float)var3[1];
      cW.m02 = (float)var3[2];
      cW.m10 = (float)var3[3];
      cW.m11 = (float)var3[4];
      cW.m12 = (float)var3[5];
      cW.m20 = (float)var3[6];
      cW.m21 = (float)var3[7];
      cW.m22 = (float)var3[8];
      et.x = this.m03;
      et.y = this.m13;
      et.z = this.m23;
      return (float)Matrix3d.getArrayElement(var4);
   }

   public final void setRotationX(float float1) {
      this.m31 = float1;
   }

   public final void invert() {
      this.set(this);
   }

   public final void setRotationZ(float float1) {
      float var2 = (float)Math.sin(float1);
      float var3 = (float)Math.cos(float1);
      this.m00 = var3;
      this.m01 = -var2;
      this.m02 = 0.0F;
      this.m03 = 0.0F;
      this.m10 = var2;
      this.m11 = var3;
      this.m12 = 0.0F;
      this.m13 = 0.0F;
      this.m20 = 0.0F;
      this.m21 = 0.0F;
      this.m22 = 1.0F;
      this.m23 = 0.0F;
      this.m30 = 0.0F;
      this.m31 = 0.0F;
      this.m32 = 0.0F;
      this.m33 = 1.0F;
   }

   public Matrix4f(Matrix4d cX) {
      this.m00 = (float)cX.m00;
      this.m01 = (float)cX.m10;
      this.m02 = (float)cX.m20;
      this.m03 = (float)cX.m30;
      this.m10 = (float)cX.m01;
      this.m11 = (float)cX.m11;
      this.m12 = (float)cX.m21;
      this.m13 = (float)cX.m31;
      this.m20 = (float)cX.m02;
      this.m21 = (float)cX.m12;
      this.m22 = (float)cX.m22;
      this.m23 = (float)cX.m32;
      this.m30 = (float)cX.m03;
      this.m31 = (float)cX.m13;
      this.m32 = (float)cX.m23;
      this.m33 = (float)cX.m33;
   }

   public final void setM30(float float1) {
      this.m33 = float1;
   }

   public final float getM03() {
      return this.m13;
   }

   @Override
   public boolean equals(Object object) {
      try {
         Matrix4f var2 = (Matrix4f)object;
         return this.m00 == var2.m00
            && this.m01 == var2.m01
            && this.m02 == var2.m02
            && this.m03 == var2.m03
            && this.m10 == var2.m10
            && this.m11 == var2.m11
            && this.m12 == var2.m12
            && this.m13 == var2.m13
            && this.m20 == var2.m20
            && this.m21 == var2.m21
            && this.m22 == var2.m22
            && this.m23 == var2.m23
            && this.m30 == var2.m30
            && this.m31 == var2.m31
            && this.m32 == var2.m32
            && this.m33 == var2.m33;
      } catch (ClassCastException var3) {
         return false;
      } catch (NullPointerException var4) {
         return false;
      }
   }

   public Matrix4f(Matrix4f cY) {
      this.m00 = cY.m00;
      this.m01 = cY.m01;
      this.m02 = cY.m02;
      this.m03 = cY.m03;
      this.m10 = cY.m10;
      this.m11 = cY.m11;
      this.m12 = cY.m12;
      this.m13 = cY.m13;
      this.m20 = cY.m20;
      this.m21 = cY.m21;
      this.m22 = cY.m22;
      this.m23 = cY.m23;
      this.m30 = cY.m30;
      this.m31 = cY.m31;
      this.m32 = cY.m32;
      this.m33 = cY.m33;
   }

   public final void setM23(float float1) {
      this.m00 = float1;
   }

   public final void set(AxisAngle4f cS) {
      double[] var3 = new double[9];
      Tuple3f.getAxisNames();
      double[] var4 = new double[3];
      this.invert(var4, var3);
      double var5 = Math.sqrt(cS.x * cS.x + cS.y * cS.y + cS.z * cS.z);
      if (var5 < 1.0E-8) {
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
         var5 = 1.0 / var5;
         double var7 = cS.x * var5;
         double var9 = cS.y * var5;
         double var11 = cS.z * var5;
         double var13 = Math.sin(cS.angle);
         double var15 = Math.cos(cS.angle);
         double var17 = 1.0 - var15;
         double var19 = cS.x * cS.z;
         double var21 = cS.x * cS.y;
         double var23 = cS.y * cS.z;
         this.m00 = (float)((var17 * var7 * var7 + var15) * var4[0]);
         this.m01 = (float)((var17 * var21 - var13 * var11) * var4[1]);
         this.m02 = (float)((var17 * var19 + var13 * var9) * var4[2]);
         this.m10 = (float)((var17 * var21 + var13 * var11) * var4[0]);
         this.m11 = (float)((var17 * var9 * var9 + var15) * var4[1]);
         this.m12 = (float)((var17 * var23 - var13 * var7) * var4[2]);
         this.m20 = (float)((var17 * var19 - var13 * var9) * var4[0]);
         this.m21 = (float)((var17 * var23 + var13 * var7) * var4[1]);
         this.m22 = (float)((var17 * var11 * var11 + var15) * var4[2]);
      }
   }

   @Override
   public String toString() {
      return this.m00
         + ", "
         + this.m01
         + ", "
         + this.m02
         + ", "
         + this.m03
         + "\n"
         + this.m10
         + ", "
         + this.m11
         + ", "
         + this.m12
         + ", "
         + this.m13
         + "\n"
         + this.m20
         + ", "
         + this.m21
         + ", "
         + this.m22
         + ", "
         + this.m23
         + "\n"
         + this.m30
         + ", "
         + this.m31
         + ", "
         + this.m32
         + ", "
         + this.m33
         + "\n";
   }

   public final float getScale() {
      float var1 = this.m00
         * (
            this.m11 * this.m22 * this.m33
               + this.m12 * this.m23 * this.m31
               + this.m13 * this.m21 * this.m32
               - this.m13 * this.m22 * this.m31
               - this.m11 * this.m23 * this.m32
               - this.m12 * this.m21 * this.m33
         );
      var1 -= this.m01
         * (
            this.m10 * this.m22 * this.m33
               + this.m12 * this.m23 * this.m30
               + this.m13 * this.m20 * this.m32
               - this.m13 * this.m22 * this.m30
               - this.m10 * this.m23 * this.m32
               - this.m12 * this.m20 * this.m33
         );
      var1 += this.m02
         * (
            this.m10 * this.m21 * this.m33
               + this.m11 * this.m23 * this.m30
               + this.m13 * this.m20 * this.m31
               - this.m13 * this.m21 * this.m30
               - this.m10 * this.m23 * this.m31
               - this.m11 * this.m20 * this.m33
         );
      return var1
         - this.m03
            * (
               this.m10 * this.m21 * this.m32
                  + this.m11 * this.m22 * this.m30
                  + this.m12 * this.m20 * this.m31
                  - this.m12 * this.m21 * this.m30
                  - this.m10 * this.m22 * this.m31
                  - this.m11 * this.m20 * this.m32
            );
   }

   public final void setM02(float float1) {
      this.m30 = float1;
   }

   public final void setRotation(Matrix3f cW) {
      double[] var2 = new double[9];
      double[] var3 = new double[3];
      this.invert(var3, var2);
      this.m00 = (float)(cW.m00 * var3[0]);
      this.m01 = (float)(cW.m01 * var3[1]);
      this.m02 = (float)(cW.m02 * var3[2]);
      this.m10 = (float)(cW.m10 * var3[0]);
      this.m11 = (float)(cW.m11 * var3[1]);
      this.m12 = (float)(cW.m12 * var3[2]);
      this.m20 = (float)(cW.m20 * var3[0]);
      this.m21 = (float)(cW.m21 * var3[1]);
      this.m22 = (float)(cW.m22 * var3[2]);
   }

   public final void setZero() {
      this.m00 = -this.m00;
      this.m01 = -this.m01;
      this.m02 = -this.m02;
      this.m03 = -this.m03;
      this.m10 = -this.m10;
      this.m11 = -this.m11;
      this.m12 = -this.m12;
      this.m13 = -this.m13;
      this.m20 = -this.m20;
      this.m21 = -this.m21;
      this.m22 = -this.m22;
      this.m23 = -this.m23;
      this.m30 = -this.m30;
      this.m31 = -this.m31;
      this.m32 = -this.m32;
      this.m33 = -this.m33;
   }

   final void set(Matrix4f cY) {
      double[] var3 = new double[16];
      double[] var4 = new double[16];
      int[] var5 = new int[4];
      var3[0] = cY.m00;
      Tuple3f.getAxisNames();
      var3[1] = cY.m01;
      var3[2] = cY.m02;
      var3[3] = cY.m03;
      var3[4] = cY.m10;
      var3[5] = cY.m11;
      var3[6] = cY.m12;
      var3[7] = cY.m13;
      var3[8] = cY.m20;
      var3[9] = cY.m21;
      var3[10] = cY.m22;
      var3[11] = cY.m23;
      var3[12] = cY.m30;
      var3[13] = cY.m31;
      var3[14] = cY.m32;
      var3[15] = cY.m33;
      if (!luDecompose(var3, var5)) {
         throw new OptiFineConfigurationException(VecMathI18n.getMessage("Matrix4f12"));
      }

      for (int var6 = 0; var6 < 16; var6++) {
         var4[var6] = 0.0;
      }

      var4[0] = 1.0;
      var4[5] = 1.0;
      var4[10] = 1.0;
      var4[15] = 1.0;
      luDecompose(var3, var5, var4);
      this.m00 = (float)var4[0];
      this.m01 = (float)var4[1];
      this.m02 = (float)var4[2];
      this.m03 = (float)var4[3];
      this.m10 = (float)var4[4];
      this.m11 = (float)var4[5];
      this.m12 = (float)var4[6];
      this.m13 = (float)var4[7];
      this.m20 = (float)var4[8];
      this.m21 = (float)var4[9];
      this.m22 = (float)var4[10];
      this.m23 = (float)var4[11];
      this.m30 = (float)var4[12];
      this.m31 = (float)var4[13];
      this.m32 = (float)var4[14];
      this.m33 = (float)var4[15];
   }

   public final void setScale(Vector3f et, float float2) {
      this.m00 = float2;
      this.m01 = 0.0F;
      this.m02 = 0.0F;
      this.m03 = float2 * et.x;
      this.m10 = 0.0F;
      this.m11 = float2;
      this.m12 = 0.0F;
      this.m13 = float2 * et.y;
      this.m20 = 0.0F;
      this.m21 = 0.0F;
      this.m22 = float2;
      this.m23 = float2 * et.z;
      this.m30 = 0.0F;
      this.m31 = 0.0F;
      this.m32 = 0.0F;
      this.m33 = 1.0F;
   }

   public final void setElement(float float1, Matrix4f cY) {
      this.m00 = cY.m00 + float1;
      this.m01 = cY.m01 + float1;
      this.m02 = cY.m02 + float1;
      this.m03 = cY.m03 + float1;
      this.m10 = cY.m10 + float1;
      this.m11 = cY.m11 + float1;
      this.m12 = cY.m12 + float1;
      this.m13 = cY.m13 + float1;
      this.m20 = cY.m20 + float1;
      this.m21 = cY.m21 + float1;
      this.m22 = cY.m22 + float1;
      this.m23 = cY.m23 + float1;
      this.m30 = cY.m30 + float1;
      this.m31 = cY.m31 + float1;
      this.m32 = cY.m32 + float1;
      this.m33 = cY.m33 + float1;
   }

   public final void setM13(float float1) {
      this.m02 = float1;
   }

   public final void getColumn(int integer, Vector4f eH) {
      switch (integer) {
         case 0:
            this.m00 = eH.x;
            this.m01 = eH.y;
            this.m02 = eH.z;
            this.m03 = eH.w;
            break;
         case 1:
            this.m10 = eH.x;
            this.m11 = eH.y;
            this.m12 = eH.z;
            this.m13 = eH.w;
            break;
         case 2:
            this.m20 = eH.x;
            this.m21 = eH.y;
            this.m22 = eH.z;
            this.m23 = eH.w;
            break;
         case 3:
            this.m30 = eH.x;
            this.m31 = eH.y;
            this.m32 = eH.z;
            this.m33 = eH.w;
            break;
         default:
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4f6"));
      }
   }

   public final void setM33(float float1) {
      this.m00 = float1;
      this.m01 = 0.0F;
      this.m02 = 0.0F;
      this.m03 = 0.0F;
      this.m10 = 0.0F;
      this.m11 = float1;
      this.m12 = 0.0F;
      this.m13 = 0.0F;
      this.m20 = 0.0F;
      this.m21 = 0.0F;
      this.m22 = float1;
      this.m23 = 0.0F;
      this.m30 = 0.0F;
      this.m31 = 0.0F;
      this.m32 = 0.0F;
      this.m33 = 1.0F;
   }

   public final float getM30() {
      return this.m00;
   }

   public final float getM21() {
      return this.m31;
   }

   public final void m_for(Quat4d eA) {
      double[] var2 = new double[9];
      double[] var3 = new double[3];
      this.invert(var3, var2);
      this.m00 = (float)((1.0 - 2.0 * eA.y * eA.y - 2.0 * eA.z * eA.z) * var3[0]);
      this.m10 = (float)(2.0 * (eA.x * eA.y + eA.w * eA.z) * var3[0]);
      this.m20 = (float)(2.0 * (eA.x * eA.z - eA.w * eA.y) * var3[0]);
      this.m01 = (float)(2.0 * (eA.x * eA.y - eA.w * eA.z) * var3[1]);
      this.m11 = (float)((1.0 - 2.0 * eA.x * eA.x - 2.0 * eA.z * eA.z) * var3[1]);
      this.m21 = (float)(2.0 * (eA.y * eA.z + eA.w * eA.x) * var3[1]);
      this.m02 = (float)(2.0 * (eA.x * eA.z + eA.w * eA.y) * var3[2]);
      this.m12 = (float)(2.0 * (eA.y * eA.z - eA.w * eA.x) * var3[2]);
      this.m22 = (float)((1.0 - 2.0 * eA.x * eA.x - 2.0 * eA.y * eA.y) * var3[2]);
   }

   public final void setRotationScale(float float1) {
      this.m20 = float1;
   }

   public final void setM10(float float1) {
      this.m21 = float1;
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
               case 3:
                  this.m03 = float3;
                  return;
               default:
                  throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4f0"));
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
               case 3:
                  this.m13 = float3;
                  return;
               default:
                  throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4f0"));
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
               case 3:
                  this.m23 = float3;
                  return;
               default:
                  throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4f0"));
            }
         case 3:
            switch (integer2) {
               case 0:
                  this.m30 = float3;
                  return;
               case 1:
                  this.m31 = float3;
                  return;
               case 2:
                  this.m32 = float3;
                  return;
               case 3:
                  this.m33 = float3;
                  return;
               default:
                  throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4f0"));
            }
         default:
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4f0"));
      }
   }

   public final float getM01() {
      return this.m20;
   }

   public final void mul(Matrix4f cY1, Matrix4f cY2) {
      if (this != cY1 && this != cY2) {
         this.m00 = cY1.m00 * cY2.m00 + cY1.m01 * cY2.m01 + cY1.m02 * cY2.m02 + cY1.m03 * cY2.m03;
         this.m01 = cY1.m00 * cY2.m10 + cY1.m01 * cY2.m11 + cY1.m02 * cY2.m12 + cY1.m03 * cY2.m13;
         this.m02 = cY1.m00 * cY2.m20 + cY1.m01 * cY2.m21 + cY1.m02 * cY2.m22 + cY1.m03 * cY2.m23;
         this.m03 = cY1.m00 * cY2.m30 + cY1.m01 * cY2.m31 + cY1.m02 * cY2.m32 + cY1.m03 * cY2.m33;
         this.m10 = cY1.m10 * cY2.m00 + cY1.m11 * cY2.m01 + cY1.m12 * cY2.m02 + cY1.m13 * cY2.m03;
         this.m11 = cY1.m10 * cY2.m10 + cY1.m11 * cY2.m11 + cY1.m12 * cY2.m12 + cY1.m13 * cY2.m13;
         this.m12 = cY1.m10 * cY2.m20 + cY1.m11 * cY2.m21 + cY1.m12 * cY2.m22 + cY1.m13 * cY2.m23;
         this.m13 = cY1.m10 * cY2.m30 + cY1.m11 * cY2.m31 + cY1.m12 * cY2.m32 + cY1.m13 * cY2.m33;
         this.m20 = cY1.m20 * cY2.m00 + cY1.m21 * cY2.m01 + cY1.m22 * cY2.m02 + cY1.m23 * cY2.m03;
         this.m21 = cY1.m20 * cY2.m10 + cY1.m21 * cY2.m11 + cY1.m22 * cY2.m12 + cY1.m23 * cY2.m13;
         this.m22 = cY1.m20 * cY2.m20 + cY1.m21 * cY2.m21 + cY1.m22 * cY2.m22 + cY1.m23 * cY2.m23;
         this.m23 = cY1.m20 * cY2.m30 + cY1.m21 * cY2.m31 + cY1.m22 * cY2.m32 + cY1.m23 * cY2.m33;
         this.m30 = cY1.m30 * cY2.m00 + cY1.m31 * cY2.m01 + cY1.m32 * cY2.m02 + cY1.m33 * cY2.m03;
         this.m31 = cY1.m30 * cY2.m10 + cY1.m31 * cY2.m11 + cY1.m32 * cY2.m12 + cY1.m33 * cY2.m13;
         this.m32 = cY1.m30 * cY2.m20 + cY1.m31 * cY2.m21 + cY1.m32 * cY2.m22 + cY1.m33 * cY2.m23;
         this.m33 = cY1.m30 * cY2.m30 + cY1.m31 * cY2.m31 + cY1.m32 * cY2.m32 + cY1.m33 * cY2.m33;
      } else {
         float var4 = cY1.m00 * cY2.m00 + cY1.m01 * cY2.m01 + cY1.m02 * cY2.m02 + cY1.m03 * cY2.m03;
         float var5 = cY1.m00 * cY2.m10 + cY1.m01 * cY2.m11 + cY1.m02 * cY2.m12 + cY1.m03 * cY2.m13;
         float var6 = cY1.m00 * cY2.m20 + cY1.m01 * cY2.m21 + cY1.m02 * cY2.m22 + cY1.m03 * cY2.m23;
         float var7 = cY1.m00 * cY2.m30 + cY1.m01 * cY2.m31 + cY1.m02 * cY2.m32 + cY1.m03 * cY2.m33;
         float var8 = cY1.m10 * cY2.m00 + cY1.m11 * cY2.m01 + cY1.m12 * cY2.m02 + cY1.m13 * cY2.m03;
         float var9 = cY1.m10 * cY2.m10 + cY1.m11 * cY2.m11 + cY1.m12 * cY2.m12 + cY1.m13 * cY2.m13;
         float var10 = cY1.m10 * cY2.m20 + cY1.m11 * cY2.m21 + cY1.m12 * cY2.m22 + cY1.m13 * cY2.m23;
         float var11 = cY1.m10 * cY2.m30 + cY1.m11 * cY2.m31 + cY1.m12 * cY2.m32 + cY1.m13 * cY2.m33;
         float var12 = cY1.m20 * cY2.m00 + cY1.m21 * cY2.m01 + cY1.m22 * cY2.m02 + cY1.m23 * cY2.m03;
         float var13 = cY1.m20 * cY2.m10 + cY1.m21 * cY2.m11 + cY1.m22 * cY2.m12 + cY1.m23 * cY2.m13;
         float var14 = cY1.m20 * cY2.m20 + cY1.m21 * cY2.m21 + cY1.m22 * cY2.m22 + cY1.m23 * cY2.m23;
         float var15 = cY1.m20 * cY2.m30 + cY1.m21 * cY2.m31 + cY1.m22 * cY2.m32 + cY1.m23 * cY2.m33;
         float var16 = cY1.m30 * cY2.m00 + cY1.m31 * cY2.m01 + cY1.m32 * cY2.m02 + cY1.m33 * cY2.m03;
         float var17 = cY1.m30 * cY2.m10 + cY1.m31 * cY2.m11 + cY1.m32 * cY2.m12 + cY1.m33 * cY2.m13;
         float var18 = cY1.m30 * cY2.m20 + cY1.m31 * cY2.m21 + cY1.m32 * cY2.m22 + cY1.m33 * cY2.m23;
         float var19 = cY1.m30 * cY2.m30 + cY1.m31 * cY2.m31 + cY1.m32 * cY2.m32 + cY1.m33 * cY2.m33;
         this.m00 = var4;
         this.m01 = var5;
         this.m02 = var6;
         this.m03 = var7;
         this.m10 = var8;
         this.m11 = var9;
         this.m12 = var10;
         this.m13 = var11;
         this.m20 = var12;
         this.m21 = var13;
         this.m22 = var14;
         this.m23 = var15;
         this.m30 = var16;
         this.m31 = var17;
         this.m32 = var18;
         this.m33 = var19;
      }
   }

   public Matrix4f(
      float float1,
      float float2,
      float float3,
      float float4,
      float float5,
      float float6,
      float float7,
      float float8,
      float float9,
      float float10,
      float float11,
      float float12,
      float float13,
      float float14,
      float float15,
      float float16
   ) {
      this.m00 = float1;
      this.m01 = float2;
      this.m02 = float3;
      this.m03 = float4;
      this.m10 = float5;
      this.m11 = float6;
      this.m12 = float7;
      this.m13 = float8;
      this.m20 = float9;
      this.m21 = float10;
      this.m22 = float11;
      this.m23 = float12;
      this.m30 = float13;
      this.m31 = float14;
      this.m32 = float15;
      this.m33 = float16;
   }

   public final float getM20() {
      return this.m03;
   }

   public final float getM22() {
      return this.m32;
   }

   public final float getM13() {
      return this.m12;
   }

   public final void epsilonEquals(Matrix4f cY) {
      float var3 = this.m00 * cY.m00 + this.m01 * cY.m10 + this.m02 * cY.m20 + this.m03 * cY.m30;
      float var4 = this.m00 * cY.m01 + this.m01 * cY.m11 + this.m02 * cY.m21 + this.m03 * cY.m31;
      float var5 = this.m00 * cY.m02 + this.m01 * cY.m12 + this.m02 * cY.m22 + this.m03 * cY.m32;
      Tuple3f.getAxisNames();
      float var6 = this.m00 * cY.m03 + this.m01 * cY.m13 + this.m02 * cY.m23 + this.m03 * cY.m33;
      float var7 = this.m10 * cY.m00 + this.m11 * cY.m10 + this.m12 * cY.m20 + this.m13 * cY.m30;
      float var8 = this.m10 * cY.m01 + this.m11 * cY.m11 + this.m12 * cY.m21 + this.m13 * cY.m31;
      float var9 = this.m10 * cY.m02 + this.m11 * cY.m12 + this.m12 * cY.m22 + this.m13 * cY.m32;
      float var10 = this.m10 * cY.m03 + this.m11 * cY.m13 + this.m12 * cY.m23 + this.m13 * cY.m33;
      float var11 = this.m20 * cY.m00 + this.m21 * cY.m10 + this.m22 * cY.m20 + this.m23 * cY.m30;
      float var12 = this.m20 * cY.m01 + this.m21 * cY.m11 + this.m22 * cY.m21 + this.m23 * cY.m31;
      float var13 = this.m20 * cY.m02 + this.m21 * cY.m12 + this.m22 * cY.m22 + this.m23 * cY.m32;
      float var14 = this.m20 * cY.m03 + this.m21 * cY.m13 + this.m22 * cY.m23 + this.m23 * cY.m33;
      float var15 = this.m30 * cY.m00 + this.m31 * cY.m10 + this.m32 * cY.m20 + this.m33 * cY.m30;
      float var16 = this.m30 * cY.m01 + this.m31 * cY.m11 + this.m32 * cY.m21 + this.m33 * cY.m31;
      float var17 = this.m30 * cY.m02 + this.m31 * cY.m12 + this.m32 * cY.m22 + this.m33 * cY.m32;
      float var18 = this.m30 * cY.m03 + this.m31 * cY.m13 + this.m32 * cY.m23 + this.m33 * cY.m33;
      this.m00 = var3;
      this.m01 = var4;
      this.m02 = var5;
      this.m03 = var6;
      this.m10 = var7;
      this.m11 = var8;
      this.m12 = var9;
      this.m13 = var10;
      this.m20 = var11;
      this.m21 = var12;
      this.m22 = var13;
      this.m23 = var14;
      this.m30 = var15;
      this.m31 = var16;
      this.m32 = var17;
      this.m33 = var18;
   }

   public final void setColumn(int integer, float[] arr) {
      if (integer == 0) {
         arr[0] = this.m00;
         arr[1] = this.m01;
         arr[2] = this.m02;
         arr[3] = this.m03;
      } else if (integer == 1) {
         arr[0] = this.m10;
         arr[1] = this.m11;
         arr[2] = this.m12;
         arr[3] = this.m13;
      } else if (integer == 2) {
         arr[0] = this.m20;
         arr[1] = this.m21;
         arr[2] = this.m22;
         arr[3] = this.m23;
      } else {
         if (integer != 3) {
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4f2"));
         }

         arr[0] = this.m30;
         arr[1] = this.m31;
         arr[2] = this.m32;
         arr[3] = this.m33;
      }
   }

   public final void getRotation(Matrix3f cW) {
      double[] var2 = new double[9];
      double[] var3 = new double[3];
      this.invert(var3, var2);
      cW.m00 = (float)var2[0];
      cW.m01 = (float)var2[1];
      cW.m02 = (float)var2[2];
      cW.m10 = (float)var2[3];
      cW.m11 = (float)var2[4];
      cW.m12 = (float)var2[5];
      cW.m20 = (float)var2[6];
      cW.m21 = (float)var2[7];
      cW.m22 = (float)var2[8];
   }

   public Matrix4f(float[] arr) {
      this.m00 = arr[0];
      this.m01 = arr[1];
      this.m02 = arr[2];
      this.m03 = arr[3];
      this.m10 = arr[4];
      this.m11 = arr[5];
      this.m12 = arr[6];
      this.m13 = arr[7];
      this.m20 = arr[8];
      this.m21 = arr[9];
      this.m22 = arr[10];
      this.m23 = arr[11];
      this.m30 = arr[12];
      this.m31 = arr[13];
      this.m32 = arr[14];
      this.m33 = arr[15];
   }

   @Override
   public Object clone() {
      Object var1 = null;

      try {
         return (Matrix4f)super.clone();
      } catch (CloneNotSupportedException var3) {
         throw new InternalError();
      }
   }

   public final void sub(Matrix4f cY) {
      this.set(cY);
   }

   public final void setM32(float float1) {
      this.m13 = float1;
   }

   public final void setM01(float float1) {
      this.m32 = float1;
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
         float var11 = (float)Math.sin(cR.angle);
         float var12 = (float)Math.cos(cR.angle);
         float var13 = 1.0F - var12;
         float var14 = (float)(var5 * var9);
         float var15 = (float)(var5 * var7);
         float var16 = (float)(var7 * var9);
         this.m00 = var13 * (float)(var5 * var5) + var12;
         this.m01 = var13 * var15 - var11 * (float)var9;
         this.m02 = var13 * var14 + var11 * (float)var7;
         this.m10 = var13 * var15 + var11 * (float)var9;
         this.m11 = var13 * (float)(var7 * var7) + var12;
         this.m12 = var13 * var16 - var11 * (float)var5;
         this.m20 = var13 * var14 - var11 * (float)var7;
         this.m21 = var13 * var16 + var11 * (float)var5;
         this.m22 = var13 * (float)(var9 * var9) + var12;
      }

      this.m03 = 0.0F;
      this.m13 = 0.0F;
      this.m23 = 0.0F;
      this.m30 = 0.0F;
      this.m31 = 0.0F;
      this.m32 = 0.0F;
      this.m33 = 1.0F;
   }

   public final void setM22(float float1) {
      this.m11 = float1;
   }

   public final void invert(Matrix4f cY) {
      if (this != cY) {
         this.m00 = cY.m00;
         this.m01 = cY.m10;
         this.m02 = cY.m20;
         this.m03 = cY.m30;
         this.m10 = cY.m01;
         this.m11 = cY.m11;
         this.m12 = cY.m21;
         this.m13 = cY.m31;
         this.m20 = cY.m02;
         this.m21 = cY.m12;
         this.m22 = cY.m22;
         this.m23 = cY.m32;
         this.m30 = cY.m03;
         this.m31 = cY.m13;
         this.m32 = cY.m23;
         this.m33 = cY.m33;
      } else {
         this.setIdentity();
      }
   }

   public final void setM11(float float1) {
      this.m23 = float1;
   }

   public boolean epsilonEquals(Matrix4f cY, float float2) {
      boolean var3 = true;
      if (Math.abs(this.m00 - cY.m00) > float2) {
         var3 = false;
      }

      if (Math.abs(this.m01 - cY.m01) > float2) {
         var3 = false;
      }

      if (Math.abs(this.m02 - cY.m02) > float2) {
         var3 = false;
      }

      if (Math.abs(this.m03 - cY.m03) > float2) {
         var3 = false;
      }

      if (Math.abs(this.m10 - cY.m10) > float2) {
         var3 = false;
      }

      if (Math.abs(this.m11 - cY.m11) > float2) {
         var3 = false;
      }

      if (Math.abs(this.m12 - cY.m12) > float2) {
         var3 = false;
      }

      if (Math.abs(this.m13 - cY.m13) > float2) {
         var3 = false;
      }

      if (Math.abs(this.m20 - cY.m20) > float2) {
         var3 = false;
      }

      if (Math.abs(this.m21 - cY.m21) > float2) {
         var3 = false;
      }

      if (Math.abs(this.m22 - cY.m22) > float2) {
         var3 = false;
      }

      if (Math.abs(this.m23 - cY.m23) > float2) {
         var3 = false;
      }

      if (Math.abs(this.m30 - cY.m30) > float2) {
         var3 = false;
      }

      if (Math.abs(this.m31 - cY.m31) > float2) {
         var3 = false;
      }

      if (Math.abs(this.m32 - cY.m32) > float2) {
         var3 = false;
      }

      if (Math.abs(this.m33 - cY.m33) > float2) {
         var3 = false;
      }

      return var3;
   }

   public final float getM31() {
      return this.m30;
   }

   public final void setRotationY(float float1) {
      this.m22 = float1;
   }

   public Matrix4f() {
      this.m00 = 0.0F;
      this.m01 = 0.0F;
      this.m02 = 0.0F;
      this.m03 = 0.0F;
      this.m10 = 0.0F;
      this.m11 = 0.0F;
      this.m12 = 0.0F;
      this.m13 = 0.0F;
      this.m20 = 0.0F;
      this.m21 = 0.0F;
      this.m22 = 0.0F;
      this.m23 = 0.0F;
      this.m30 = 0.0F;
      this.m31 = 0.0F;
      this.m32 = 0.0F;
      this.m33 = 0.0F;
   }

   public final void set(Matrix3d cV) {
      double[] var2 = new double[9];
      double[] var3 = new double[3];
      this.invert(var3, var2);
      this.m00 = (float)(cV.m00 * var3[0]);
      this.m01 = (float)(cV.m01 * var3[1]);
      this.m02 = (float)(cV.m02 * var3[2]);
      this.m10 = (float)(cV.m10 * var3[0]);
      this.m11 = (float)(cV.m11 * var3[1]);
      this.m12 = (float)(cV.m12 * var3[2]);
      this.m20 = (float)(cV.m20_old * var3[0]);
      this.m21 = (float)(cV.m20 * var3[1]);
      this.m22 = (float)(cV.m22 * var3[2]);
   }

   public final void m_for(Matrix4f cY1, Matrix4f cY2) {
      if (this != cY1 && this != cY2) {
         this.m00 = cY1.m00 * cY2.m00 + cY1.m10 * cY2.m01 + cY1.m20 * cY2.m02 + cY1.m30 * cY2.m03;
         this.m01 = cY1.m00 * cY2.m10 + cY1.m10 * cY2.m11 + cY1.m20 * cY2.m12 + cY1.m30 * cY2.m13;
         this.m02 = cY1.m00 * cY2.m20 + cY1.m10 * cY2.m21 + cY1.m20 * cY2.m22 + cY1.m30 * cY2.m23;
         this.m03 = cY1.m00 * cY2.m30 + cY1.m10 * cY2.m31 + cY1.m20 * cY2.m32 + cY1.m30 * cY2.m33;
         this.m10 = cY1.m01 * cY2.m00 + cY1.m11 * cY2.m01 + cY1.m21 * cY2.m02 + cY1.m31 * cY2.m03;
         this.m11 = cY1.m01 * cY2.m10 + cY1.m11 * cY2.m11 + cY1.m21 * cY2.m12 + cY1.m31 * cY2.m13;
         this.m12 = cY1.m01 * cY2.m20 + cY1.m11 * cY2.m21 + cY1.m21 * cY2.m22 + cY1.m31 * cY2.m23;
         this.m13 = cY1.m01 * cY2.m30 + cY1.m11 * cY2.m31 + cY1.m21 * cY2.m32 + cY1.m31 * cY2.m33;
         this.m20 = cY1.m02 * cY2.m00 + cY1.m12 * cY2.m01 + cY1.m22 * cY2.m02 + cY1.m32 * cY2.m03;
         this.m21 = cY1.m02 * cY2.m10 + cY1.m12 * cY2.m11 + cY1.m22 * cY2.m12 + cY1.m32 * cY2.m13;
         this.m22 = cY1.m02 * cY2.m20 + cY1.m12 * cY2.m21 + cY1.m22 * cY2.m22 + cY1.m32 * cY2.m23;
         this.m23 = cY1.m02 * cY2.m30 + cY1.m12 * cY2.m31 + cY1.m22 * cY2.m32 + cY1.m32 * cY2.m33;
         this.m30 = cY1.m03 * cY2.m00 + cY1.m13 * cY2.m01 + cY1.m23 * cY2.m02 + cY1.m33 * cY2.m03;
         this.m31 = cY1.m03 * cY2.m10 + cY1.m13 * cY2.m11 + cY1.m23 * cY2.m12 + cY1.m33 * cY2.m13;
         this.m32 = cY1.m03 * cY2.m20 + cY1.m13 * cY2.m21 + cY1.m23 * cY2.m22 + cY1.m33 * cY2.m23;
         this.m33 = cY1.m03 * cY2.m30 + cY1.m13 * cY2.m31 + cY1.m23 * cY2.m32 + cY1.m33 * cY2.m33;
      } else {
         float var4 = cY1.m00 * cY2.m00 + cY1.m10 * cY2.m01 + cY1.m20 * cY2.m02 + cY1.m30 * cY2.m03;
         float var5 = cY1.m00 * cY2.m10 + cY1.m10 * cY2.m11 + cY1.m20 * cY2.m12 + cY1.m30 * cY2.m13;
         float var6 = cY1.m00 * cY2.m20 + cY1.m10 * cY2.m21 + cY1.m20 * cY2.m22 + cY1.m30 * cY2.m23;
         float var7 = cY1.m00 * cY2.m30 + cY1.m10 * cY2.m31 + cY1.m20 * cY2.m32 + cY1.m30 * cY2.m33;
         float var8 = cY1.m01 * cY2.m00 + cY1.m11 * cY2.m01 + cY1.m21 * cY2.m02 + cY1.m31 * cY2.m03;
         float var9 = cY1.m01 * cY2.m10 + cY1.m11 * cY2.m11 + cY1.m21 * cY2.m12 + cY1.m31 * cY2.m13;
         float var10 = cY1.m01 * cY2.m20 + cY1.m11 * cY2.m21 + cY1.m21 * cY2.m22 + cY1.m31 * cY2.m23;
         float var11 = cY1.m01 * cY2.m30 + cY1.m11 * cY2.m31 + cY1.m21 * cY2.m32 + cY1.m31 * cY2.m33;
         float var12 = cY1.m02 * cY2.m00 + cY1.m12 * cY2.m01 + cY1.m22 * cY2.m02 + cY1.m32 * cY2.m03;
         float var13 = cY1.m02 * cY2.m10 + cY1.m12 * cY2.m11 + cY1.m22 * cY2.m12 + cY1.m32 * cY2.m13;
         float var14 = cY1.m02 * cY2.m20 + cY1.m12 * cY2.m21 + cY1.m22 * cY2.m22 + cY1.m32 * cY2.m23;
         float var15 = cY1.m02 * cY2.m30 + cY1.m12 * cY2.m31 + cY1.m22 * cY2.m32 + cY1.m32 * cY2.m33;
         float var16 = cY1.m03 * cY2.m00 + cY1.m13 * cY2.m01 + cY1.m23 * cY2.m02 + cY1.m33 * cY2.m03;
         float var17 = cY1.m03 * cY2.m10 + cY1.m13 * cY2.m11 + cY1.m23 * cY2.m12 + cY1.m33 * cY2.m13;
         float var18 = cY1.m03 * cY2.m20 + cY1.m13 * cY2.m21 + cY1.m23 * cY2.m22 + cY1.m33 * cY2.m23;
         float var19 = cY1.m03 * cY2.m30 + cY1.m13 * cY2.m31 + cY1.m23 * cY2.m32 + cY1.m33 * cY2.m33;
         this.m00 = var4;
         this.m01 = var5;
         this.m02 = var6;
         this.m03 = var7;
         this.m10 = var8;
         this.m11 = var9;
         this.m12 = var10;
         this.m13 = var11;
         this.m20 = var12;
         this.m21 = var13;
         this.m22 = var14;
         this.m23 = var15;
         this.m30 = var16;
         this.m31 = var17;
         this.m32 = var18;
         this.m33 = var19;
      }
   }

   public final float getM11() {
      return this.m21;
   }

   public final void mul(Matrix4f cY) {
      this.m00 = this.m00 + cY.m00;
      this.m01 = this.m01 + cY.m01;
      this.m02 = this.m02 + cY.m02;
      this.m03 = this.m03 + cY.m03;
      this.m10 = this.m10 + cY.m10;
      this.m11 = this.m11 + cY.m11;
      this.m12 = this.m12 + cY.m12;
      this.m13 = this.m13 + cY.m13;
      this.m20 = this.m20 + cY.m20;
      this.m21 = this.m21 + cY.m21;
      this.m22 = this.m22 + cY.m22;
      this.m23 = this.m23 + cY.m23;
      this.m30 = this.m30 + cY.m30;
      this.m31 = this.m31 + cY.m31;
      this.m32 = this.m32 + cY.m32;
      this.m33 = this.m33 + cY.m33;
   }

   public final void m_if(int integer, float[] arr) {
      if (integer == 0) {
         arr[0] = this.m00;
         arr[1] = this.m10;
         arr[2] = this.m20;
         arr[3] = this.m30;
      } else if (integer == 1) {
         arr[0] = this.m01;
         arr[1] = this.m11;
         arr[2] = this.m21;
         arr[3] = this.m31;
      } else if (integer == 2) {
         arr[0] = this.m02;
         arr[1] = this.m12;
         arr[2] = this.m22;
         arr[3] = this.m32;
      } else {
         if (integer != 3) {
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4f4"));
         }

         arr[0] = this.m03;
         arr[1] = this.m13;
         arr[2] = this.m23;
         arr[3] = this.m33;
      }
   }

   public final void m_int(int integer, Vector4f eH) {
      switch (integer) {
         case 0:
            this.m00 = eH.x;
            this.m10 = eH.y;
            this.m20 = eH.z;
            this.m30 = eH.w;
            break;
         case 1:
            this.m01 = eH.x;
            this.m11 = eH.y;
            this.m21 = eH.z;
            this.m31 = eH.w;
            break;
         case 2:
            this.m02 = eH.x;
            this.m12 = eH.y;
            this.m22 = eH.z;
            this.m32 = eH.w;
            break;
         case 3:
            this.m03 = eH.x;
            this.m13 = eH.y;
            this.m23 = eH.z;
            this.m33 = eH.w;
            break;
         default:
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4f9"));
      }
   }

   public final void set(float float1) {
      double[] var2 = new double[9];
      double[] var3 = new double[3];
      this.invert(var3, var2);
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

   public final void setM00(float float1) {
      float var2 = (float)Math.sin(float1);
      float var3 = (float)Math.cos(float1);
      this.m00 = var3;
      this.m01 = 0.0F;
      this.m02 = var2;
      this.m03 = 0.0F;
      this.m10 = 0.0F;
      this.m11 = 1.0F;
      this.m12 = 0.0F;
      this.m13 = 0.0F;
      this.m20 = -var2;
      this.m21 = 0.0F;
      this.m22 = var3;
      this.m23 = 0.0F;
      this.m30 = 0.0F;
      this.m31 = 0.0F;
      this.m32 = 0.0F;
      this.m33 = 1.0F;
   }

   public final void setIdentity() {
      float var1 = this.m10;
      this.m10 = this.m01;
      this.m01 = var1;
      var1 = this.m20;
      this.m20 = this.m02;
      this.m02 = var1;
      var1 = this.m30;
      this.m30 = this.m03;
      this.m03 = var1;
      var1 = this.m21;
      this.m21 = this.m12;
      this.m12 = var1;
      var1 = this.m31;
      this.m31 = this.m13;
      this.m13 = var1;
      var1 = this.m32;
      this.m32 = this.m23;
      this.m23 = var1;
   }

   public Matrix4f(Matrix3f cW, Vector3f et, float float3) {
      this.m00 = cW.m00 * float3;
      this.m01 = cW.m01 * float3;
      this.m02 = cW.m02 * float3;
      this.m03 = et.x;
      this.m10 = cW.m10 * float3;
      this.m11 = cW.m11 * float3;
      this.m12 = cW.m12 * float3;
      this.m13 = et.y;
      this.m20 = cW.m20 * float3;
      this.m21 = cW.m21 * float3;
      this.m22 = cW.m22 * float3;
      this.m23 = et.z;
      this.m30 = 0.0F;
      this.m31 = 0.0F;
      this.m32 = 0.0F;
      this.m33 = 1.0F;
   }

   public final void setColumn(int integer, float float2, float float3, float float4, float float5) {
      switch (integer) {
         case 0:
            this.m00 = float2;
            this.m01 = float3;
            this.m02 = float4;
            this.m03 = float5;
            break;
         case 1:
            this.m10 = float2;
            this.m11 = float3;
            this.m12 = float4;
            this.m13 = float5;
            break;
         case 2:
            this.m20 = float2;
            this.m21 = float3;
            this.m22 = float4;
            this.m23 = float5;
            break;
         case 3:
            this.m30 = float2;
            this.m31 = float3;
            this.m32 = float4;
            this.m33 = float5;
            break;
         default:
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4f6"));
      }
   }

   public final float getM02() {
      return this.m02;
   }

   public final void getTranslation(Matrix3d cV) {
      double[] var2 = new double[9];
      double[] var3 = new double[3];
      this.invert(var3, var2);
      cV.m00 = var2[0];
      cV.m01 = var2[1];
      cV.m02 = var2[2];
      cV.m10 = var2[3];
      cV.m11 = var2[4];
      cV.m12 = var2[5];
      cV.m20_old = var2[6];
      cV.m20 = var2[7];
      cV.m22 = var2[8];
   }

   static void luDecompose(double[] arr1, int[] arr, double[] arr3) {
      Tuple3f.getAxisNames();
      byte var9 = 0;

      for (int var8 = 0; var8 < 4; var8++) {
         int var10 = var8;
         int var5 = -1;

         for (int var4 = 0; var4 < 4; var4++) {
            int var6 = arr[var9 + var4];
            double var12 = arr3[var10 + 4 * var6];
            arr3[var10 + 4 * var6] = arr3[var10 + 4 * var4];
            if (var5 >= 0) {
               int var11 = var4 * 4;

               for (int var7 = var5; var7 <= var4 - 1; var7++) {
                  var12 -= arr1[var11 + var7] * arr3[var10 + 4 * var7];
               }
            } else if (var12 != 0.0) {
               var5 = var4;
            }

            arr3[var10 + 4 * var4] = var12;
         }

         int var14 = 12;
         arr3[var10 + 12] = arr3[var10 + 12] / arr1[var14 + 3];
         var14 -= 4;
         arr3[var10 + 8] = (arr3[var10 + 8] - arr1[var14 + 3] * arr3[var10 + 12]) / arr1[var14 + 2];
         var14 -= 4;
         arr3[var10 + 4] = (arr3[var10 + 4] - arr1[var14 + 2] * arr3[var10 + 8] - arr1[var14 + 3] * arr3[var10 + 12]) / arr1[var14 + 1];
         var14 -= 4;
         arr3[var10 + 0] = (arr3[var10 + 0] - arr1[var14 + 1] * arr3[var10 + 4] - arr1[var14 + 2] * arr3[var10 + 8] - arr1[var14 + 3] * arr3[var10 + 12])
            / arr1[var14 + 0];
      }
   }

   public final void sub(Matrix4f cY1, Matrix4f cY2) {
      if (this != cY1 && this != cY2) {
         this.m00 = cY1.m00 * cY2.m00 + cY1.m10 * cY2.m10 + cY1.m20 * cY2.m20 + cY1.m30 * cY2.m30;
         this.m01 = cY1.m00 * cY2.m01 + cY1.m10 * cY2.m11 + cY1.m20 * cY2.m21 + cY1.m30 * cY2.m31;
         this.m02 = cY1.m00 * cY2.m02 + cY1.m10 * cY2.m12 + cY1.m20 * cY2.m22 + cY1.m30 * cY2.m32;
         this.m03 = cY1.m00 * cY2.m03 + cY1.m10 * cY2.m13 + cY1.m20 * cY2.m23 + cY1.m30 * cY2.m33;
         this.m10 = cY1.m01 * cY2.m00 + cY1.m11 * cY2.m10 + cY1.m21 * cY2.m20 + cY1.m31 * cY2.m30;
         this.m11 = cY1.m01 * cY2.m01 + cY1.m11 * cY2.m11 + cY1.m21 * cY2.m21 + cY1.m31 * cY2.m31;
         this.m12 = cY1.m01 * cY2.m02 + cY1.m11 * cY2.m12 + cY1.m21 * cY2.m22 + cY1.m31 * cY2.m32;
         this.m13 = cY1.m01 * cY2.m03 + cY1.m11 * cY2.m13 + cY1.m21 * cY2.m23 + cY1.m31 * cY2.m33;
         this.m20 = cY1.m02 * cY2.m00 + cY1.m12 * cY2.m10 + cY1.m22 * cY2.m20 + cY1.m32 * cY2.m30;
         this.m21 = cY1.m02 * cY2.m01 + cY1.m12 * cY2.m11 + cY1.m22 * cY2.m21 + cY1.m32 * cY2.m31;
         this.m22 = cY1.m02 * cY2.m02 + cY1.m12 * cY2.m12 + cY1.m22 * cY2.m22 + cY1.m32 * cY2.m32;
         this.m23 = cY1.m02 * cY2.m03 + cY1.m12 * cY2.m13 + cY1.m22 * cY2.m23 + cY1.m32 * cY2.m33;
         this.m30 = cY1.m03 * cY2.m00 + cY1.m13 * cY2.m10 + cY1.m23 * cY2.m20 + cY1.m33 * cY2.m30;
         this.m31 = cY1.m03 * cY2.m01 + cY1.m13 * cY2.m11 + cY1.m23 * cY2.m21 + cY1.m33 * cY2.m31;
         this.m32 = cY1.m03 * cY2.m02 + cY1.m13 * cY2.m12 + cY1.m23 * cY2.m22 + cY1.m33 * cY2.m32;
         this.m33 = cY1.m03 * cY2.m03 + cY1.m13 * cY2.m13 + cY1.m23 * cY2.m23 + cY1.m33 * cY2.m33;
      } else {
         float var4 = cY1.m00 * cY2.m00 + cY1.m10 * cY2.m10 + cY1.m20 * cY2.m20 + cY1.m30 * cY2.m30;
         float var5 = cY1.m00 * cY2.m01 + cY1.m10 * cY2.m11 + cY1.m20 * cY2.m21 + cY1.m30 * cY2.m31;
         float var6 = cY1.m00 * cY2.m02 + cY1.m10 * cY2.m12 + cY1.m20 * cY2.m22 + cY1.m30 * cY2.m32;
         float var7 = cY1.m00 * cY2.m03 + cY1.m10 * cY2.m13 + cY1.m20 * cY2.m23 + cY1.m30 * cY2.m33;
         float var8 = cY1.m01 * cY2.m00 + cY1.m11 * cY2.m10 + cY1.m21 * cY2.m20 + cY1.m31 * cY2.m30;
         float var9 = cY1.m01 * cY2.m01 + cY1.m11 * cY2.m11 + cY1.m21 * cY2.m21 + cY1.m31 * cY2.m31;
         float var10 = cY1.m01 * cY2.m02 + cY1.m11 * cY2.m12 + cY1.m21 * cY2.m22 + cY1.m31 * cY2.m32;
         float var11 = cY1.m01 * cY2.m03 + cY1.m11 * cY2.m13 + cY1.m21 * cY2.m23 + cY1.m31 * cY2.m33;
         float var12 = cY1.m02 * cY2.m00 + cY1.m12 * cY2.m10 + cY1.m22 * cY2.m20 + cY1.m32 * cY2.m30;
         float var13 = cY1.m02 * cY2.m01 + cY1.m12 * cY2.m11 + cY1.m22 * cY2.m21 + cY1.m32 * cY2.m31;
         float var14 = cY1.m02 * cY2.m02 + cY1.m12 * cY2.m12 + cY1.m22 * cY2.m22 + cY1.m32 * cY2.m32;
         float var15 = cY1.m02 * cY2.m03 + cY1.m12 * cY2.m13 + cY1.m22 * cY2.m23 + cY1.m32 * cY2.m33;
         float var16 = cY1.m03 * cY2.m00 + cY1.m13 * cY2.m10 + cY1.m23 * cY2.m20 + cY1.m33 * cY2.m30;
         float var17 = cY1.m03 * cY2.m01 + cY1.m13 * cY2.m11 + cY1.m23 * cY2.m21 + cY1.m33 * cY2.m31;
         float var18 = cY1.m03 * cY2.m02 + cY1.m13 * cY2.m12 + cY1.m23 * cY2.m22 + cY1.m33 * cY2.m32;
         float var19 = cY1.m03 * cY2.m03 + cY1.m13 * cY2.m13 + cY1.m23 * cY2.m23 + cY1.m33 * cY2.m33;
         this.m00 = var4;
         this.m01 = var5;
         this.m02 = var6;
         this.m03 = var7;
         this.m10 = var8;
         this.m11 = var9;
         this.m12 = var10;
         this.m13 = var11;
         this.m20 = var12;
         this.m21 = var13;
         this.m22 = var14;
         this.m23 = var15;
         this.m30 = var16;
         this.m31 = var17;
         this.m32 = var18;
         this.m33 = var19;
      }
   }

   public final void m_new(Matrix4f cY1, Matrix4f cY2) {
      if (this != cY1 && this != cY2) {
         this.m00 = cY1.m00 * cY2.m00 + cY1.m01 * cY2.m10 + cY1.m02 * cY2.m20 + cY1.m03 * cY2.m30;
         this.m01 = cY1.m00 * cY2.m01 + cY1.m01 * cY2.m11 + cY1.m02 * cY2.m21 + cY1.m03 * cY2.m31;
         this.m02 = cY1.m00 * cY2.m02 + cY1.m01 * cY2.m12 + cY1.m02 * cY2.m22 + cY1.m03 * cY2.m32;
         this.m03 = cY1.m00 * cY2.m03 + cY1.m01 * cY2.m13 + cY1.m02 * cY2.m23 + cY1.m03 * cY2.m33;
         this.m10 = cY1.m10 * cY2.m00 + cY1.m11 * cY2.m10 + cY1.m12 * cY2.m20 + cY1.m13 * cY2.m30;
         this.m11 = cY1.m10 * cY2.m01 + cY1.m11 * cY2.m11 + cY1.m12 * cY2.m21 + cY1.m13 * cY2.m31;
         this.m12 = cY1.m10 * cY2.m02 + cY1.m11 * cY2.m12 + cY1.m12 * cY2.m22 + cY1.m13 * cY2.m32;
         this.m13 = cY1.m10 * cY2.m03 + cY1.m11 * cY2.m13 + cY1.m12 * cY2.m23 + cY1.m13 * cY2.m33;
         this.m20 = cY1.m20 * cY2.m00 + cY1.m21 * cY2.m10 + cY1.m22 * cY2.m20 + cY1.m23 * cY2.m30;
         this.m21 = cY1.m20 * cY2.m01 + cY1.m21 * cY2.m11 + cY1.m22 * cY2.m21 + cY1.m23 * cY2.m31;
         this.m22 = cY1.m20 * cY2.m02 + cY1.m21 * cY2.m12 + cY1.m22 * cY2.m22 + cY1.m23 * cY2.m32;
         this.m23 = cY1.m20 * cY2.m03 + cY1.m21 * cY2.m13 + cY1.m22 * cY2.m23 + cY1.m23 * cY2.m33;
         this.m30 = cY1.m30 * cY2.m00 + cY1.m31 * cY2.m10 + cY1.m32 * cY2.m20 + cY1.m33 * cY2.m30;
         this.m31 = cY1.m30 * cY2.m01 + cY1.m31 * cY2.m11 + cY1.m32 * cY2.m21 + cY1.m33 * cY2.m31;
         this.m32 = cY1.m30 * cY2.m02 + cY1.m31 * cY2.m12 + cY1.m32 * cY2.m22 + cY1.m33 * cY2.m32;
         this.m33 = cY1.m30 * cY2.m03 + cY1.m31 * cY2.m13 + cY1.m32 * cY2.m23 + cY1.m33 * cY2.m33;
      } else {
         float var4 = cY1.m00 * cY2.m00 + cY1.m01 * cY2.m10 + cY1.m02 * cY2.m20 + cY1.m03 * cY2.m30;
         float var5 = cY1.m00 * cY2.m01 + cY1.m01 * cY2.m11 + cY1.m02 * cY2.m21 + cY1.m03 * cY2.m31;
         float var6 = cY1.m00 * cY2.m02 + cY1.m01 * cY2.m12 + cY1.m02 * cY2.m22 + cY1.m03 * cY2.m32;
         float var7 = cY1.m00 * cY2.m03 + cY1.m01 * cY2.m13 + cY1.m02 * cY2.m23 + cY1.m03 * cY2.m33;
         float var8 = cY1.m10 * cY2.m00 + cY1.m11 * cY2.m10 + cY1.m12 * cY2.m20 + cY1.m13 * cY2.m30;
         float var9 = cY1.m10 * cY2.m01 + cY1.m11 * cY2.m11 + cY1.m12 * cY2.m21 + cY1.m13 * cY2.m31;
         float var10 = cY1.m10 * cY2.m02 + cY1.m11 * cY2.m12 + cY1.m12 * cY2.m22 + cY1.m13 * cY2.m32;
         float var11 = cY1.m10 * cY2.m03 + cY1.m11 * cY2.m13 + cY1.m12 * cY2.m23 + cY1.m13 * cY2.m33;
         float var12 = cY1.m20 * cY2.m00 + cY1.m21 * cY2.m10 + cY1.m22 * cY2.m20 + cY1.m23 * cY2.m30;
         float var13 = cY1.m20 * cY2.m01 + cY1.m21 * cY2.m11 + cY1.m22 * cY2.m21 + cY1.m23 * cY2.m31;
         float var14 = cY1.m20 * cY2.m02 + cY1.m21 * cY2.m12 + cY1.m22 * cY2.m22 + cY1.m23 * cY2.m32;
         float var15 = cY1.m20 * cY2.m03 + cY1.m21 * cY2.m13 + cY1.m22 * cY2.m23 + cY1.m23 * cY2.m33;
         float var16 = cY1.m30 * cY2.m00 + cY1.m31 * cY2.m10 + cY1.m32 * cY2.m20 + cY1.m33 * cY2.m30;
         float var17 = cY1.m30 * cY2.m01 + cY1.m31 * cY2.m11 + cY1.m32 * cY2.m21 + cY1.m33 * cY2.m31;
         float var18 = cY1.m30 * cY2.m02 + cY1.m31 * cY2.m12 + cY1.m32 * cY2.m22 + cY1.m33 * cY2.m32;
         float var19 = cY1.m30 * cY2.m03 + cY1.m31 * cY2.m13 + cY1.m32 * cY2.m23 + cY1.m33 * cY2.m33;
         this.m00 = var4;
         this.m01 = var5;
         this.m02 = var6;
         this.m03 = var7;
         this.m10 = var8;
         this.m11 = var9;
         this.m12 = var10;
         this.m13 = var11;
         this.m20 = var12;
         this.m21 = var13;
         this.m22 = var14;
         this.m23 = var15;
         this.m30 = var16;
         this.m31 = var17;
         this.m32 = var18;
         this.m33 = var19;
      }
   }

   public final void add(Matrix4f cY1, Matrix4f cY2) {
      this.m00 = cY1.m00 + cY2.m00;
      this.m01 = cY1.m01 + cY2.m01;
      this.m02 = cY1.m02 + cY2.m02;
      this.m03 = cY1.m03 + cY2.m03;
      this.m10 = cY1.m10 + cY2.m10;
      this.m11 = cY1.m11 + cY2.m11;
      this.m12 = cY1.m12 + cY2.m12;
      this.m13 = cY1.m13 + cY2.m13;
      this.m20 = cY1.m20 + cY2.m20;
      this.m21 = cY1.m21 + cY2.m21;
      this.m22 = cY1.m22 + cY2.m22;
      this.m23 = cY1.m23 + cY2.m23;
      this.m30 = cY1.m30 + cY2.m30;
      this.m31 = cY1.m31 + cY2.m31;
      this.m32 = cY1.m32 + cY2.m32;
      this.m33 = cY1.m33 + cY2.m33;
   }

   public final float getM00() {
      return this.m22;
   }

   public final float getM10() {
      return this.m11;
   }

   public final void setM12(float float1) {
      this.m03 = float1;
   }

   public final void transpose() {
      this.m00 = 0.0F;
      this.m01 = 0.0F;
      this.m02 = 0.0F;
      this.m03 = 0.0F;
      this.m10 = 0.0F;
      this.m11 = 0.0F;
      this.m12 = 0.0F;
      this.m13 = 0.0F;
      this.m20 = 0.0F;
      this.m21 = 0.0F;
      this.m22 = 0.0F;
      this.m23 = 0.0F;
      this.m30 = 0.0F;
      this.m31 = 0.0F;
      this.m32 = 0.0F;
      this.m33 = 0.0F;
   }

   public boolean equals(Matrix4f cY) {
      try {
         return this.m00 == cY.m00
            && this.m01 == cY.m01
            && this.m02 == cY.m02
            && this.m03 == cY.m03
            && this.m10 == cY.m10
            && this.m11 == cY.m11
            && this.m12 == cY.m12
            && this.m13 == cY.m13
            && this.m20 == cY.m20
            && this.m21 == cY.m21
            && this.m22 == cY.m22
            && this.m23 == cY.m23
            && this.m30 == cY.m30
            && this.m31 == cY.m31
            && this.m32 == cY.m32
            && this.m33 == cY.m33;
      } catch (NullPointerException var3) {
         return false;
      }
   }

   public final void setM31(float float1) {
      this.m00 *= float1;
      this.m01 *= float1;
      this.m02 *= float1;
      this.m03 *= float1;
      this.m10 *= float1;
      this.m11 *= float1;
      this.m12 *= float1;
      this.m13 *= float1;
      this.m20 *= float1;
      this.m21 *= float1;
      this.m22 *= float1;
      this.m23 *= float1;
      this.m30 *= float1;
      this.m31 *= float1;
      this.m32 *= float1;
      this.m33 *= float1;
   }

   private final void invert(double[] arr1, double[] arr2) {
      double[] var3 = new double[]{this.m00, this.m01, this.m02, this.m10, this.m11, this.m12, this.m20, this.m21, this.m22};
      Matrix3d.eigenDecompose(var3, arr1, arr2);
   }

   @Override
   public int hashCode() {
      long var1 = 1L;
      var1 = VecMathHash.hash(var1, this.m00);
      var1 = VecMathHash.hash(var1, this.m01);
      var1 = VecMathHash.hash(var1, this.m02);
      var1 = VecMathHash.hash(var1, this.m03);
      var1 = VecMathHash.hash(var1, this.m10);
      var1 = VecMathHash.hash(var1, this.m11);
      var1 = VecMathHash.hash(var1, this.m12);
      var1 = VecMathHash.hash(var1, this.m13);
      var1 = VecMathHash.hash(var1, this.m20);
      var1 = VecMathHash.hash(var1, this.m21);
      var1 = VecMathHash.hash(var1, this.m22);
      var1 = VecMathHash.hash(var1, this.m23);
      var1 = VecMathHash.hash(var1, this.m30);
      var1 = VecMathHash.hash(var1, this.m31);
      var1 = VecMathHash.hash(var1, this.m32);
      var1 = VecMathHash.hash(var1, this.m33);
      return VecMathHash.toInt(var1);
   }

   public final void add(Matrix4f cY) {
      this.m00 = -cY.m00;
      this.m01 = -cY.m01;
      this.m02 = -cY.m02;
      this.m03 = -cY.m03;
      this.m10 = -cY.m10;
      this.m11 = -cY.m11;
      this.m12 = -cY.m12;
      this.m13 = -cY.m13;
      this.m20 = -cY.m20;
      this.m21 = -cY.m21;
      this.m22 = -cY.m22;
      this.m23 = -cY.m23;
      this.m30 = -cY.m30;
      this.m31 = -cY.m31;
      this.m32 = -cY.m32;
      this.m33 = -cY.m33;
   }

   public final void setM20(float float1) {
      this.m01 = float1;
   }

   public final float getM32() {
      return this.m23;
   }

   public final float getM12() {
      return this.m10;
   }

   public final void setUniformScale(float float1) {
      float var2 = (float)Math.sin(float1);
      float var3 = (float)Math.cos(float1);
      this.m00 = 1.0F;
      this.m01 = 0.0F;
      this.m02 = 0.0F;
      this.m03 = 0.0F;
      this.m10 = 0.0F;
      this.m11 = var3;
      this.m12 = -var2;
      this.m13 = 0.0F;
      this.m20 = 0.0F;
      this.m21 = var2;
      this.m22 = var3;
      this.m23 = 0.0F;
      this.m30 = 0.0F;
      this.m31 = 0.0F;
      this.m32 = 0.0F;
      this.m33 = 1.0F;
   }

   public final void setRow(int integer, float float2, float float3, float float4, float float5) {
      switch (integer) {
         case 0:
            this.m00 = float2;
            this.m10 = float3;
            this.m20 = float4;
            this.m30 = float5;
            break;
         case 1:
            this.m01 = float2;
            this.m11 = float3;
            this.m21 = float4;
            this.m31 = float5;
            break;
         case 2:
            this.m02 = float2;
            this.m12 = float3;
            this.m22 = float4;
            this.m32 = float5;
            break;
         case 3:
            this.m03 = float2;
            this.m13 = float3;
            this.m23 = float4;
            this.m33 = float5;
            break;
         default:
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4f9"));
      }
   }

   public final void m_goto(Matrix3f cW) {
      this.m00 = cW.m00;
      this.m01 = cW.m01;
      this.m02 = cW.m02;
      this.m03 = 0.0F;
      this.m10 = cW.m10;
      this.m11 = cW.m11;
      this.m12 = cW.m12;
      this.m13 = 0.0F;
      this.m20 = cW.m20;
      this.m21 = cW.m21;
      this.m22 = cW.m22;
      this.m23 = 0.0F;
      this.m30 = 0.0F;
      this.m31 = 0.0F;
      this.m32 = 0.0F;
      this.m33 = 1.0F;
   }

   public final void setM03(float float1) {
      this.m10 = float1;
   }

   public final void m_if(Matrix4f cY) {
      this.m00 = this.m00 - cY.m00;
      this.m01 = this.m01 - cY.m01;
      this.m02 = this.m02 - cY.m02;
      this.m03 = this.m03 - cY.m03;
      this.m10 = this.m10 - cY.m10;
      this.m11 = this.m11 - cY.m11;
      this.m12 = this.m12 - cY.m12;
      this.m13 = this.m13 - cY.m13;
      this.m20 = this.m20 - cY.m20;
      this.m21 = this.m21 - cY.m21;
      this.m22 = this.m22 - cY.m22;
      this.m23 = this.m23 - cY.m23;
      this.m30 = this.m30 - cY.m30;
      this.m31 = this.m31 - cY.m31;
      this.m32 = this.m32 - cY.m32;
      this.m33 = this.m33 - cY.m33;
   }

   static boolean luDecompose(double[] var0, int[] var1) {
      Tuple3f.getAxisNames();
      double[] var3 = new double[4];
      int var6 = 0;
      int var7 = 0;
      int var4 = 4;

      while (var4-- != 0) {
         double var8 = 0.0;
         int var5 = 4;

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

      for (int var18 = 0; var18 < 4; var18++) {
         for (int var20 = 0; var20 < var18; var20++) {
            int var9 = var19 + 4 * var20 + var18;
            double var12 = var0[var9];
            int var24 = var20;
            int var30 = var19 + 4 * var20;

            for (int var11 = var19 + var18; var24-- != 0; var11 += 4) {
               var12 -= var0[var30] * var0[var11];
               var30++;
            }

            var0[var9] = var12;
         }

         double var14 = 0.0;
         var7 = -1;

         for (int var21 = var18; var21 < 4; var21++) {
            int var27 = var19 + 4 * var21 + var18;
            double var35 = var0[var27];
            int var25 = var18;
            int var31 = var19 + 4 * var21;

            for (int var33 = var19 + var18; var25-- != 0; var33 += 4) {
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
            throw new RuntimeException(VecMathI18n.getMessage("Matrix4f13"));
         }

         if (var18 != var7) {
            int var26 = 4;
            int var32 = var19 + 4 * var7;
            int var34 = var19 + 4 * var18;

            while (var26-- != 0) {
               double var36 = var0[var32];
               var0[var32++] = var0[var34];
               var0[var34++] = var36;
            }

            var3[var7] = var3[var18];
         }

         var1[var18] = var7;
         if (var0[var19 + 4 * var18 + var18] == 0.0) {
            return false;
         }

         if (var18 != 3) {
            double var37 = 1.0 / var0[var19 + 4 * var18 + var18];
            int var28 = var19 + 4 * (var18 + 1) + var18;

            for (int var22 = 3 - var18; var22-- != 0; var28 += 4) {
               var0[var28] *= var37;
            }
         }
      }

      return true;
   }

   public Matrix4f(Quat4f eF, Vector3f et, float float3) {
      this.m00 = (float)(float3 * (1.0 - 2.0 * eF.y * eF.y - 2.0 * eF.z * eF.z));
      this.m10 = (float)(float3 * (2.0 * (eF.x * eF.y + eF.w * eF.z)));
      this.m20 = (float)(float3 * (2.0 * (eF.x * eF.z - eF.w * eF.y)));
      this.m01 = (float)(float3 * (2.0 * (eF.x * eF.y - eF.w * eF.z)));
      this.m11 = (float)(float3 * (1.0 - 2.0 * eF.x * eF.x - 2.0 * eF.z * eF.z));
      this.m21 = (float)(float3 * (2.0 * (eF.y * eF.z + eF.w * eF.x)));
      this.m02 = (float)(float3 * (2.0 * (eF.x * eF.z + eF.w * eF.y)));
      this.m12 = (float)(float3 * (2.0 * (eF.y * eF.z - eF.w * eF.x)));
      this.m22 = (float)(float3 * (1.0 - 2.0 * eF.x * eF.x - 2.0 * eF.y * eF.y));
      this.m03 = et.x;
      this.m13 = et.y;
      this.m23 = et.z;
      this.m30 = 0.0F;
      this.m31 = 0.0F;
      this.m32 = 0.0F;
      this.m33 = 1.0F;
   }

   public final void setRotation(AxisAngle4f cS) {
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

      this.m03 = 0.0F;
      this.m13 = 0.0F;
      this.m23 = 0.0F;
      this.m30 = 0.0F;
      this.m31 = 0.0F;
      this.m32 = 0.0F;
      this.m33 = 1.0F;
   }

   public final void setColumn(Quat4f eF) {
      double[] var2 = new double[9];
      double[] var3 = new double[3];
      this.invert(var3, var2);
      double var4 = 0.25 * (1.0 + var2[0] + var2[4] + var2[8]);
      if (!((var4 < 0.0 ? -var4 : var4) < 1.0E-30)) {
         eF.w = (float)Math.sqrt(var4);
         var4 = 0.25 / eF.w;
         eF.x = (float)((var2[7] - var2[5]) * var4);
         eF.y = (float)((var2[2] - var2[6]) * var4);
         eF.z = (float)((var2[3] - var2[1]) * var4);
      } else {
         eF.w = 0.0F;
         var4 = -0.5 * (var2[4] + var2[8]);
         if (!((var4 < 0.0 ? -var4 : var4) < 1.0E-30)) {
            eF.x = (float)Math.sqrt(var4);
            var4 = 0.5 / eF.x;
            eF.y = (float)(var2[3] * var4);
            eF.z = (float)(var2[6] * var4);
         } else {
            eF.x = 0.0F;
            var4 = 0.5 * (1.0 - var2[8]);
            if (!((var4 < 0.0 ? -var4 : var4) < 1.0E-30)) {
               eF.y = (float)Math.sqrt(var4);
               eF.z = (float)(var2[7] / (2.0 * eF.y));
            } else {
               eF.y = 0.0F;
               eF.z = 1.0F;
            }
         }
      }
   }

   public final void setTranslation(float float1, Vector3f et) {
      this.m00 = float1;
      this.m01 = 0.0F;
      this.m02 = 0.0F;
      this.m03 = et.x;
      this.m10 = 0.0F;
      this.m11 = float1;
      this.m12 = 0.0F;
      this.m13 = et.y;
      this.m20 = 0.0F;
      this.m21 = 0.0F;
      this.m22 = float1;
      this.m23 = et.z;
      this.m30 = 0.0F;
      this.m31 = 0.0F;
      this.m32 = 0.0F;
      this.m33 = 1.0F;
   }

   public final void m_for(Quat4f eF) {
      double[] var2 = new double[9];
      double[] var3 = new double[3];
      this.invert(var3, var2);
      this.m00 = (float)((1.0F - 2.0F * eF.y * eF.y - 2.0F * eF.z * eF.z) * var3[0]);
      this.m10 = (float)(2.0F * (eF.x * eF.y + eF.w * eF.z) * var3[0]);
      this.m20 = (float)(2.0F * (eF.x * eF.z - eF.w * eF.y) * var3[0]);
      this.m01 = (float)(2.0F * (eF.x * eF.y - eF.w * eF.z) * var3[1]);
      this.m11 = (float)((1.0F - 2.0F * eF.x * eF.x - 2.0F * eF.z * eF.z) * var3[1]);
      this.m21 = (float)(2.0F * (eF.y * eF.z + eF.w * eF.x) * var3[1]);
      this.m02 = (float)(2.0F * (eF.x * eF.z + eF.w * eF.y) * var3[2]);
      this.m12 = (float)(2.0F * (eF.y * eF.z - eF.w * eF.x) * var3[2]);
      this.m22 = (float)((1.0F - 2.0F * eF.x * eF.x - 2.0F * eF.y * eF.y) * var3[2]);
   }

   public final float getDeterminant() {
      double[] var1 = new double[9];
      double[] var2 = new double[3];
      this.invert(var2, var1);
      return (float)Matrix3d.getArrayElement(var2);
   }

   public final float getM33() {
      return this.m33;
   }

   public final void set(Tuple4f eC) {
      float var2 = this.m00 * eC.x + this.m01 * eC.y + this.m02 * eC.z + this.m03 * eC.w;
      float var3 = this.m10 * eC.x + this.m11 * eC.y + this.m12 * eC.z + this.m13 * eC.w;
      float var4 = this.m20 * eC.x + this.m21 * eC.y + this.m22 * eC.z + this.m23 * eC.w;
      eC.w = this.m30 * eC.x + this.m31 * eC.y + this.m32 * eC.z + this.m33 * eC.w;
      eC.x = var2;
      eC.y = var3;
      eC.z = var4;
   }
}
