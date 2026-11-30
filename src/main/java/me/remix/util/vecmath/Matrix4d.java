package me.remix.util.vecmath;

import java.io.Serializable;
import me.remix.util.math.VecMathHash;
import me.remix.util.math.VecMathI18n;
import me.remix.util.math.vec.Vector3d;
import me.remix.util.math.vec.Vector3f;
import net.optifine.OptiFineConfigurationException;

public class Matrix4d implements Serializable, Cloneable {
   public double m00;
   public double m01;
   public double m03;
   public double m31;
   public double m33;
   public double m02;
   public double m13;
   public double m22;
   public double m23;
   public double m21;
   static final long serialVersionUID = 8223903484171633710L;
   private static final double EPSILON = 1.0E-10;
   public double m11;
   public double m30;
   public double m12;
   public double m20;
   public double m10;
   public double m32;

   public final void setFrustum(Vector3f et1, Vector3f et2) {
      float var3 = (float)(this.m00 * et1.x + this.m10 * et1.y + this.m20 * et1.z);
      float var4 = (float)(this.m01 * et1.x + this.m11 * et1.y + this.m21 * et1.z);
      et2.z = (float)(this.m02 * et1.x + this.m12 * et1.y + this.m22 * et1.z);
      et2.x = var3;
      et2.y = var4;
   }

   public final void m_do(Matrix4d cX1, Matrix4d cX2) {
      if (this != cX1 && this != cX2) {
         this.m00 = cX1.m00 * cX2.m00 + cX1.m01 * cX2.m10 + cX1.m02 * cX2.m20 + cX1.m03 * cX2.m30;
         this.m10 = cX1.m00 * cX2.m01 + cX1.m01 * cX2.m11 + cX1.m02 * cX2.m21 + cX1.m03 * cX2.m31;
         this.m20 = cX1.m00 * cX2.m02 + cX1.m01 * cX2.m12 + cX1.m02 * cX2.m22 + cX1.m03 * cX2.m32;
         this.m30 = cX1.m00 * cX2.m03 + cX1.m01 * cX2.m13 + cX1.m02 * cX2.m23 + cX1.m03 * cX2.m33;
         this.m01 = cX1.m10 * cX2.m00 + cX1.m11 * cX2.m10 + cX1.m12 * cX2.m20 + cX1.m13 * cX2.m30;
         this.m11 = cX1.m10 * cX2.m01 + cX1.m11 * cX2.m11 + cX1.m12 * cX2.m21 + cX1.m13 * cX2.m31;
         this.m21 = cX1.m10 * cX2.m02 + cX1.m11 * cX2.m12 + cX1.m12 * cX2.m22 + cX1.m13 * cX2.m32;
         this.m31 = cX1.m10 * cX2.m03 + cX1.m11 * cX2.m13 + cX1.m12 * cX2.m23 + cX1.m13 * cX2.m33;
         this.m02 = cX1.m20 * cX2.m00 + cX1.m21 * cX2.m10 + cX1.m22 * cX2.m20 + cX1.m23 * cX2.m30;
         this.m12 = cX1.m20 * cX2.m01 + cX1.m21 * cX2.m11 + cX1.m22 * cX2.m21 + cX1.m23 * cX2.m31;
         this.m22 = cX1.m20 * cX2.m02 + cX1.m21 * cX2.m12 + cX1.m22 * cX2.m22 + cX1.m23 * cX2.m32;
         this.m32 = cX1.m20 * cX2.m03 + cX1.m21 * cX2.m13 + cX1.m22 * cX2.m23 + cX1.m23 * cX2.m33;
         this.m03 = cX1.m30 * cX2.m00 + cX1.m31 * cX2.m10 + cX1.m32 * cX2.m20 + cX1.m33 * cX2.m30;
         this.m13 = cX1.m30 * cX2.m01 + cX1.m31 * cX2.m11 + cX1.m32 * cX2.m21 + cX1.m33 * cX2.m31;
         this.m23 = cX1.m30 * cX2.m02 + cX1.m31 * cX2.m12 + cX1.m32 * cX2.m22 + cX1.m33 * cX2.m32;
         this.m33 = cX1.m30 * cX2.m03 + cX1.m31 * cX2.m13 + cX1.m32 * cX2.m23 + cX1.m33 * cX2.m33;
      } else {
         double var4 = cX1.m00 * cX2.m00 + cX1.m01 * cX2.m10 + cX1.m02 * cX2.m20 + cX1.m03 * cX2.m30;
         double var6 = cX1.m00 * cX2.m01 + cX1.m01 * cX2.m11 + cX1.m02 * cX2.m21 + cX1.m03 * cX2.m31;
         double var8 = cX1.m00 * cX2.m02 + cX1.m01 * cX2.m12 + cX1.m02 * cX2.m22 + cX1.m03 * cX2.m32;
         double var10 = cX1.m00 * cX2.m03 + cX1.m01 * cX2.m13 + cX1.m02 * cX2.m23 + cX1.m03 * cX2.m33;
         double var12 = cX1.m10 * cX2.m00 + cX1.m11 * cX2.m10 + cX1.m12 * cX2.m20 + cX1.m13 * cX2.m30;
         double var14 = cX1.m10 * cX2.m01 + cX1.m11 * cX2.m11 + cX1.m12 * cX2.m21 + cX1.m13 * cX2.m31;
         double var16 = cX1.m10 * cX2.m02 + cX1.m11 * cX2.m12 + cX1.m12 * cX2.m22 + cX1.m13 * cX2.m32;
         double var18 = cX1.m10 * cX2.m03 + cX1.m11 * cX2.m13 + cX1.m12 * cX2.m23 + cX1.m13 * cX2.m33;
         double var20 = cX1.m20 * cX2.m00 + cX1.m21 * cX2.m10 + cX1.m22 * cX2.m20 + cX1.m23 * cX2.m30;
         double var22 = cX1.m20 * cX2.m01 + cX1.m21 * cX2.m11 + cX1.m22 * cX2.m21 + cX1.m23 * cX2.m31;
         double var24 = cX1.m20 * cX2.m02 + cX1.m21 * cX2.m12 + cX1.m22 * cX2.m22 + cX1.m23 * cX2.m32;
         double var26 = cX1.m20 * cX2.m03 + cX1.m21 * cX2.m13 + cX1.m22 * cX2.m23 + cX1.m23 * cX2.m33;
         double var28 = cX1.m30 * cX2.m00 + cX1.m31 * cX2.m10 + cX1.m32 * cX2.m20 + cX1.m33 * cX2.m30;
         double var30 = cX1.m30 * cX2.m01 + cX1.m31 * cX2.m11 + cX1.m32 * cX2.m21 + cX1.m33 * cX2.m31;
         double var32 = cX1.m30 * cX2.m02 + cX1.m31 * cX2.m12 + cX1.m32 * cX2.m22 + cX1.m33 * cX2.m32;
         double var34 = cX1.m30 * cX2.m03 + cX1.m31 * cX2.m13 + cX1.m32 * cX2.m23 + cX1.m33 * cX2.m33;
         this.m00 = var4;
         this.m10 = var6;
         this.m20 = var8;
         this.m30 = var10;
         this.m01 = var12;
         this.m11 = var14;
         this.m21 = var16;
         this.m31 = var18;
         this.m02 = var20;
         this.m12 = var22;
         this.m22 = var24;
         this.m32 = var26;
         this.m03 = var28;
         this.m13 = var30;
         this.m23 = var32;
         this.m33 = var34;
      }
   }

   public final double setPerspective(Matrix3d cV, Vector3d eo) {
      double[] var3 = new double[9];
      double[] var4 = new double[3];
      this.get(var4, var3);
      cV.m00 = var3[0];
      cV.m01 = var3[1];
      cV.m02 = var3[2];
      cV.m10 = var3[3];
      cV.m11 = var3[4];
      cV.m12 = var3[5];
      cV.m20_old = var3[6];
      cV.m20 = var3[7];
      cV.m22 = var3[8];
      eo.x = this.m30;
      eo.y = this.m31;
      eo.z = this.m32;
      return Matrix3d.getArrayElement(var4);
   }

   public final double getM30() {
      return this.m13;
   }

   public final void m_do(int integer, me.remix.util.math.vec.Vector4d eB) {
      switch (integer) {
         case 0:
            this.m00 = eB.x;
            this.m01 = eB.y;
            this.m02 = eB.z;
            this.m03 = eB.w;
            break;
         case 1:
            this.m10 = eB.x;
            this.m11 = eB.y;
            this.m12 = eB.z;
            this.m13 = eB.w;
            break;
         case 2:
            this.m20 = eB.x;
            this.m21 = eB.y;
            this.m22 = eB.z;
            this.m23 = eB.w;
            break;
         case 3:
            this.m30 = eB.x;
            this.m31 = eB.y;
            this.m32 = eB.z;
            this.m33 = eB.w;
            break;
         default:
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4d7"));
      }
   }

   public final void m_import(double double1) {
      this.m13 = double1;
   }

   public Matrix4d(Quat4f eF, Vector3d eo, double double3) {
      this.m00 = double3 * (1.0 - 2.0 * eF.y * eF.y - 2.0 * eF.z * eF.z);
      this.m01 = double3 * (2.0 * (eF.x * eF.y + eF.w * eF.z));
      this.m02 = double3 * (2.0 * (eF.x * eF.z - eF.w * eF.y));
      this.m10 = double3 * (2.0 * (eF.x * eF.y - eF.w * eF.z));
      this.m11 = double3 * (1.0 - 2.0 * eF.x * eF.x - 2.0 * eF.z * eF.z);
      this.m12 = double3 * (2.0 * (eF.y * eF.z + eF.w * eF.x));
      this.m20 = double3 * (2.0 * (eF.x * eF.z + eF.w * eF.y));
      this.m21 = double3 * (2.0 * (eF.y * eF.z - eF.w * eF.x));
      this.m22 = double3 * (1.0 - 2.0 * eF.x * eF.x - 2.0 * eF.y * eF.y);
      this.m30 = eo.x;
      this.m31 = eo.y;
      this.m32 = eo.z;
      this.m03 = 0.0;
      this.m13 = 0.0;
      this.m23 = 0.0;
      this.m33 = 1.0;
   }

   public final void m_throw(double double1) {
      this.m00 *= double1;
      this.m10 *= double1;
      this.m20 *= double1;
      this.m30 *= double1;
      this.m01 *= double1;
      this.m11 *= double1;
      this.m21 *= double1;
      this.m31 *= double1;
      this.m02 *= double1;
      this.m12 *= double1;
      this.m22 *= double1;
      this.m32 *= double1;
      this.m03 *= double1;
      this.m13 *= double1;
      this.m23 *= double1;
      this.m33 *= double1;
   }

   @Override
   public int hashCode() {
      long var1 = 1L;
      var1 = VecMathHash.hash(var1, this.m00);
      var1 = VecMathHash.hash(var1, this.m10);
      var1 = VecMathHash.hash(var1, this.m20);
      var1 = VecMathHash.hash(var1, this.m30);
      var1 = VecMathHash.hash(var1, this.m01);
      var1 = VecMathHash.hash(var1, this.m11);
      var1 = VecMathHash.hash(var1, this.m21);
      var1 = VecMathHash.hash(var1, this.m31);
      var1 = VecMathHash.hash(var1, this.m02);
      var1 = VecMathHash.hash(var1, this.m12);
      var1 = VecMathHash.hash(var1, this.m22);
      var1 = VecMathHash.hash(var1, this.m32);
      var1 = VecMathHash.hash(var1, this.m03);
      var1 = VecMathHash.hash(var1, this.m13);
      var1 = VecMathHash.hash(var1, this.m23);
      var1 = VecMathHash.hash(var1, this.m33);
      return VecMathHash.toInt(var1);
   }

   public final void rotX(double double1) {
      double var3 = Math.sin(double1);
      double var5 = Math.cos(double1);
      this.m00 = var5;
      this.m10 = 0.0;
      this.m20 = var3;
      this.m30 = 0.0;
      this.m01 = 0.0;
      this.m11 = 1.0;
      this.m21 = 0.0;
      this.m31 = 0.0;
      this.m02 = -var3;
      this.m12 = 0.0;
      this.m22 = var5;
      this.m32 = 0.0;
      this.m03 = 0.0;
      this.m13 = 0.0;
      this.m23 = 0.0;
      this.m33 = 1.0;
   }

   public final void m_native(double double1) {
      this.m30 = double1;
   }

   public final double ge() {
      return this.m22;
   }

   public final void mul(Matrix4d cX1, Matrix4d cX2) {
      if (this != cX1 && this != cX2) {
         this.m00 = cX1.m00 * cX2.m00 + cX1.m01 * cX2.m01 + cX1.m02 * cX2.m02 + cX1.m03 * cX2.m03;
         this.m10 = cX1.m00 * cX2.m10 + cX1.m01 * cX2.m11 + cX1.m02 * cX2.m12 + cX1.m03 * cX2.m13;
         this.m20 = cX1.m00 * cX2.m20 + cX1.m01 * cX2.m21 + cX1.m02 * cX2.m22 + cX1.m03 * cX2.m23;
         this.m30 = cX1.m00 * cX2.m30 + cX1.m01 * cX2.m31 + cX1.m02 * cX2.m32 + cX1.m03 * cX2.m33;
         this.m01 = cX1.m10 * cX2.m00 + cX1.m11 * cX2.m01 + cX1.m12 * cX2.m02 + cX1.m13 * cX2.m03;
         this.m11 = cX1.m10 * cX2.m10 + cX1.m11 * cX2.m11 + cX1.m12 * cX2.m12 + cX1.m13 * cX2.m13;
         this.m21 = cX1.m10 * cX2.m20 + cX1.m11 * cX2.m21 + cX1.m12 * cX2.m22 + cX1.m13 * cX2.m23;
         this.m31 = cX1.m10 * cX2.m30 + cX1.m11 * cX2.m31 + cX1.m12 * cX2.m32 + cX1.m13 * cX2.m33;
         this.m02 = cX1.m20 * cX2.m00 + cX1.m21 * cX2.m01 + cX1.m22 * cX2.m02 + cX1.m23 * cX2.m03;
         this.m12 = cX1.m20 * cX2.m10 + cX1.m21 * cX2.m11 + cX1.m22 * cX2.m12 + cX1.m23 * cX2.m13;
         this.m22 = cX1.m20 * cX2.m20 + cX1.m21 * cX2.m21 + cX1.m22 * cX2.m22 + cX1.m23 * cX2.m23;
         this.m32 = cX1.m20 * cX2.m30 + cX1.m21 * cX2.m31 + cX1.m22 * cX2.m32 + cX1.m23 * cX2.m33;
         this.m03 = cX1.m30 * cX2.m00 + cX1.m31 * cX2.m01 + cX1.m32 * cX2.m02 + cX1.m33 * cX2.m03;
         this.m13 = cX1.m30 * cX2.m10 + cX1.m31 * cX2.m11 + cX1.m32 * cX2.m12 + cX1.m33 * cX2.m13;
         this.m23 = cX1.m30 * cX2.m20 + cX1.m31 * cX2.m21 + cX1.m32 * cX2.m22 + cX1.m33 * cX2.m23;
         this.m33 = cX1.m30 * cX2.m30 + cX1.m31 * cX2.m31 + cX1.m32 * cX2.m32 + cX1.m33 * cX2.m33;
      } else {
         double var4 = cX1.m00 * cX2.m00 + cX1.m01 * cX2.m01 + cX1.m02 * cX2.m02 + cX1.m03 * cX2.m03;
         double var6 = cX1.m00 * cX2.m10 + cX1.m01 * cX2.m11 + cX1.m02 * cX2.m12 + cX1.m03 * cX2.m13;
         double var8 = cX1.m00 * cX2.m20 + cX1.m01 * cX2.m21 + cX1.m02 * cX2.m22 + cX1.m03 * cX2.m23;
         double var10 = cX1.m00 * cX2.m30 + cX1.m01 * cX2.m31 + cX1.m02 * cX2.m32 + cX1.m03 * cX2.m33;
         double var12 = cX1.m10 * cX2.m00 + cX1.m11 * cX2.m01 + cX1.m12 * cX2.m02 + cX1.m13 * cX2.m03;
         double var14 = cX1.m10 * cX2.m10 + cX1.m11 * cX2.m11 + cX1.m12 * cX2.m12 + cX1.m13 * cX2.m13;
         double var16 = cX1.m10 * cX2.m20 + cX1.m11 * cX2.m21 + cX1.m12 * cX2.m22 + cX1.m13 * cX2.m23;
         double var18 = cX1.m10 * cX2.m30 + cX1.m11 * cX2.m31 + cX1.m12 * cX2.m32 + cX1.m13 * cX2.m33;
         double var20 = cX1.m20 * cX2.m00 + cX1.m21 * cX2.m01 + cX1.m22 * cX2.m02 + cX1.m23 * cX2.m03;
         double var22 = cX1.m20 * cX2.m10 + cX1.m21 * cX2.m11 + cX1.m22 * cX2.m12 + cX1.m23 * cX2.m13;
         double var24 = cX1.m20 * cX2.m20 + cX1.m21 * cX2.m21 + cX1.m22 * cX2.m22 + cX1.m23 * cX2.m23;
         double var26 = cX1.m20 * cX2.m30 + cX1.m21 * cX2.m31 + cX1.m22 * cX2.m32 + cX1.m23 * cX2.m33;
         double var28 = cX1.m30 * cX2.m00 + cX1.m31 * cX2.m01 + cX1.m32 * cX2.m02 + cX1.m33 * cX2.m03;
         double var30 = cX1.m30 * cX2.m10 + cX1.m31 * cX2.m11 + cX1.m32 * cX2.m12 + cX1.m33 * cX2.m13;
         double var32 = cX1.m30 * cX2.m20 + cX1.m31 * cX2.m21 + cX1.m32 * cX2.m22 + cX1.m33 * cX2.m23;
         double var34 = cX1.m30 * cX2.m30 + cX1.m31 * cX2.m31 + cX1.m32 * cX2.m32 + cX1.m33 * cX2.m33;
         this.m00 = var4;
         this.m10 = var6;
         this.m20 = var8;
         this.m30 = var10;
         this.m01 = var12;
         this.m11 = var14;
         this.m21 = var16;
         this.m31 = var18;
         this.m02 = var20;
         this.m12 = var22;
         this.m22 = var24;
         this.m32 = var26;
         this.m03 = var28;
         this.m13 = var30;
         this.m23 = var32;
         this.m33 = var34;
      }
   }

   public final void set(Matrix4d cX) {
      if (this != cX) {
         this.m00 = cX.m00;
         this.m10 = cX.m01;
         this.m20 = cX.m02;
         this.m30 = cX.m03;
         this.m01 = cX.m10;
         this.m11 = cX.m11;
         this.m21 = cX.m12;
         this.m31 = cX.m13;
         this.m02 = cX.m20;
         this.m12 = cX.m21;
         this.m22 = cX.m22;
         this.m32 = cX.m23;
         this.m03 = cX.m30;
         this.m13 = cX.m31;
         this.m23 = cX.m32;
         this.m33 = cX.m33;
      } else {
         this.transpose();
      }
   }

   public final void set(AxisAngle4d cR) {
      Tuple3f.getAxisNames();
      double var3 = Math.sqrt(cR.x * cR.x + cR.y * cR.y + cR.z * cR.z);
      if (var3 < 1.0E-10) {
         this.m00 = 1.0;
         this.m10 = 0.0;
         this.m20 = 0.0;
         this.m01 = 0.0;
         this.m11 = 1.0;
         this.m21 = 0.0;
         this.m02 = 0.0;
         this.m12 = 0.0;
         this.m22 = 1.0;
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
         this.m00 = var15 * var5 * var5 + var13;
         this.m10 = var15 * var19 - var11 * var9;
         this.m20 = var15 * var17 + var11 * var7;
         this.m01 = var15 * var19 + var11 * var9;
         this.m11 = var15 * var7 * var7 + var13;
         this.m21 = var15 * var21 - var11 * var5;
         this.m02 = var15 * var17 - var11 * var7;
         this.m12 = var15 * var21 + var11 * var5;
         this.m22 = var15 * var9 * var9 + var13;
      }

      this.m30 = 0.0;
      this.m31 = 0.0;
      this.m32 = 0.0;
      this.m03 = 0.0;
      this.m13 = 0.0;
      this.m23 = 0.0;
      this.m33 = 1.0;
   }

   public final void m_for(Quat4f eF) {
      double[] var2 = new double[9];
      double[] var3 = new double[3];
      this.get(var3, var2);
      this.m00 = (1.0 - 2.0F * eF.y * eF.y - 2.0F * eF.z * eF.z) * var3[0];
      this.m01 = 2.0 * (eF.x * eF.y + eF.w * eF.z) * var3[0];
      this.m02 = 2.0 * (eF.x * eF.z - eF.w * eF.y) * var3[0];
      this.m10 = 2.0 * (eF.x * eF.y - eF.w * eF.z) * var3[1];
      this.m11 = (1.0 - 2.0F * eF.x * eF.x - 2.0F * eF.z * eF.z) * var3[1];
      this.m12 = 2.0 * (eF.y * eF.z + eF.w * eF.x) * var3[1];
      this.m20 = 2.0 * (eF.x * eF.z + eF.w * eF.y) * var3[2];
      this.m21 = 2.0 * (eF.y * eF.z - eF.w * eF.x) * var3[2];
      this.m22 = (1.0 - 2.0F * eF.x * eF.x - 2.0F * eF.y * eF.y) * var3[2];
   }

   public final double get() {
      return this.m20;
   }

   public final void invert() {
      this.m00 = 0.0;
      this.m10 = 0.0;
      this.m20 = 0.0;
      this.m30 = 0.0;
      this.m01 = 0.0;
      this.m11 = 0.0;
      this.m21 = 0.0;
      this.m31 = 0.0;
      this.m02 = 0.0;
      this.m12 = 0.0;
      this.m22 = 0.0;
      this.m32 = 0.0;
      this.m03 = 0.0;
      this.m13 = 0.0;
      this.m23 = 0.0;
      this.m33 = 0.0;
   }

   public final void m_public(double double1) {
      this.m31 = double1;
   }

   public final double getM31() {
      return this.m32;
   }

   public final void m_do(int integer, double[] arr) {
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
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4d3"));
         }

         arr[0] = this.m30;
         arr[1] = this.m31;
         arr[2] = this.m32;
         arr[3] = this.m33;
      }
   }

   public final void rotY(double double1) {
      this.m32 = double1;
   }

   public final double getElement(int integer1, int integer2) {
      switch (integer1) {
         case 0:
            switch (integer2) {
               case 0:
                  return this.m00;
               case 1:
                  return this.m10;
               case 2:
                  return this.m20;
               case 3:
                  return this.m30;
               default:
                  throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4d1"));
            }
         case 1:
            switch (integer2) {
               case 0:
                  return this.m01;
               case 1:
                  return this.m11;
               case 2:
                  return this.m21;
               case 3:
                  return this.m31;
               default:
                  throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4d1"));
            }
         case 2:
            switch (integer2) {
               case 0:
                  return this.m02;
               case 1:
                  return this.m12;
               case 2:
                  return this.m22;
               case 3:
                  return this.m32;
               default:
                  throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4d1"));
            }
         case 3:
            switch (integer2) {
               case 0:
                  return this.m03;
               case 1:
                  return this.m13;
               case 2:
                  return this.m23;
               case 3:
                  return this.m33;
            }
         default:
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4d1"));
      }
   }

   @Override
   public Object clone() {
      Object var1 = null;

      try {
         return (Matrix4d)super.clone();
      } catch (CloneNotSupportedException var3) {
         throw new InternalError();
      }
   }

   public final void setRotationScale(Matrix3f cW) {
      this.m00 = cW.m00;
      this.m10 = cW.m01;
      this.m20 = cW.m02;
      this.m30 = 0.0;
      this.m01 = cW.m10;
      this.m11 = cW.m11;
      this.m21 = cW.m12;
      this.m31 = 0.0;
      this.m02 = cW.m20;
      this.m12 = cW.m21;
      this.m22 = cW.m22;
      this.m32 = 0.0;
      this.m03 = 0.0;
      this.m13 = 0.0;
      this.m23 = 0.0;
      this.m33 = 1.0;
   }

   public final void setColumn(int integer, me.remix.util.math.vec.Vector4d eB) {
      switch (integer) {
         case 0:
            this.m00 = eB.x;
            this.m10 = eB.y;
            this.m20 = eB.z;
            this.m30 = eB.w;
            break;
         case 1:
            this.m01 = eB.x;
            this.m11 = eB.y;
            this.m21 = eB.z;
            this.m31 = eB.w;
            break;
         case 2:
            this.m02 = eB.x;
            this.m12 = eB.y;
            this.m22 = eB.z;
            this.m32 = eB.w;
            break;
         case 3:
            this.m03 = eB.x;
            this.m13 = eB.y;
            this.m23 = eB.z;
            this.m33 = eB.w;
            break;
         default:
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4d4"));
      }
   }

   public final void m_static(double double1) {
      this.m33 = double1;
   }

   public final double fY() {
      return this.m11;
   }

   public final void negate(Matrix4d cX) {
      this.m00 = cX.m00;
      this.m10 = cX.m10;
      this.m20 = cX.m20;
      this.m30 = cX.m30;
      this.m01 = cX.m01;
      this.m11 = cX.m11;
      this.m21 = cX.m21;
      this.m31 = cX.m31;
      this.m02 = cX.m02;
      this.m12 = cX.m12;
      this.m22 = cX.m22;
      this.m32 = cX.m32;
      this.m03 = cX.m03;
      this.m13 = cX.m13;
      this.m23 = cX.m23;
      this.m33 = cX.m33;
   }

   public final void sub(Matrix4d cX1, Matrix4d cX2) {
      this.m00 = cX1.m00 + cX2.m00;
      this.m10 = cX1.m10 + cX2.m10;
      this.m20 = cX1.m20 + cX2.m20;
      this.m30 = cX1.m30 + cX2.m30;
      this.m01 = cX1.m01 + cX2.m01;
      this.m11 = cX1.m11 + cX2.m11;
      this.m21 = cX1.m21 + cX2.m21;
      this.m31 = cX1.m31 + cX2.m31;
      this.m02 = cX1.m02 + cX2.m02;
      this.m12 = cX1.m12 + cX2.m12;
      this.m22 = cX1.m22 + cX2.m22;
      this.m32 = cX1.m32 + cX2.m32;
      this.m03 = cX1.m03 + cX2.m03;
      this.m13 = cX1.m13 + cX2.m13;
      this.m23 = cX1.m23 + cX2.m23;
      this.m33 = cX1.m33 + cX2.m33;
   }

   public final void set(AxisAngle4f cS) {
      Tuple3f.getAxisNames();
      double var3 = Math.sqrt(cS.x * cS.x + cS.y * cS.y + cS.z * cS.z);
      if (var3 < 1.0E-10) {
         this.m00 = 1.0;
         this.m10 = 0.0;
         this.m20 = 0.0;
         this.m01 = 0.0;
         this.m11 = 1.0;
         this.m21 = 0.0;
         this.m02 = 0.0;
         this.m12 = 0.0;
         this.m22 = 1.0;
      } else {
         var3 = 1.0 / var3;
         double var5 = cS.x * var3;
         double var7 = cS.y * var3;
         double var9 = cS.z * var3;
         double var11 = Math.sin(cS.angle);
         double var13 = Math.cos(cS.angle);
         double var15 = 1.0 - var13;
         double var17 = var5 * var9;
         double var19 = var5 * var7;
         double var21 = var7 * var9;
         this.m00 = var15 * var5 * var5 + var13;
         this.m10 = var15 * var19 - var11 * var9;
         this.m20 = var15 * var17 + var11 * var7;
         this.m01 = var15 * var19 + var11 * var9;
         this.m11 = var15 * var7 * var7 + var13;
         this.m21 = var15 * var21 - var11 * var5;
         this.m02 = var15 * var17 - var11 * var7;
         this.m12 = var15 * var21 + var11 * var5;
         this.m22 = var15 * var9 * var9 + var13;
      }

      this.m30 = 0.0;
      this.m31 = 0.0;
      this.m32 = 0.0;
      this.m03 = 0.0;
      this.m13 = 0.0;
      this.m23 = 0.0;
      this.m33 = 1.0;
   }

   public final void setScale(double double1) {
      this.m22 = double1;
   }

   public final void setRotation(Quat4f eF) {
      double[] var2 = new double[9];
      double[] var3 = new double[3];
      this.get(var3, var2);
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

   public Matrix4d(Quat4d eA, Vector3d eo, double double3) {
      this.m00 = double3 * (1.0 - 2.0 * eA.y * eA.y - 2.0 * eA.z * eA.z);
      this.m01 = double3 * (2.0 * (eA.x * eA.y + eA.w * eA.z));
      this.m02 = double3 * (2.0 * (eA.x * eA.z - eA.w * eA.y));
      this.m10 = double3 * (2.0 * (eA.x * eA.y - eA.w * eA.z));
      this.m11 = double3 * (1.0 - 2.0 * eA.x * eA.x - 2.0 * eA.z * eA.z);
      this.m12 = double3 * (2.0 * (eA.y * eA.z + eA.w * eA.x));
      this.m20 = double3 * (2.0 * (eA.x * eA.z + eA.w * eA.y));
      this.m21 = double3 * (2.0 * (eA.y * eA.z - eA.w * eA.x));
      this.m22 = double3 * (1.0 - 2.0 * eA.x * eA.x - 2.0 * eA.y * eA.y);
      this.m30 = eo.x;
      this.m31 = eo.y;
      this.m32 = eo.z;
      this.m03 = 0.0;
      this.m13 = 0.0;
      this.m23 = 0.0;
      this.m33 = 1.0;
   }

   public Matrix4d(
      double double1,
      double double2,
      double double3,
      double double4,
      double double5,
      double double6,
      double double7,
      double double8,
      double double9,
      double double10,
      double double11,
      double double12,
      double double13,
      double double14,
      double double15,
      double double16
   ) {
      this.m00 = double1;
      this.m10 = double2;
      this.m20 = double3;
      this.m30 = double4;
      this.m01 = double5;
      this.m11 = double6;
      this.m21 = double7;
      this.m31 = double8;
      this.m02 = double9;
      this.m12 = double10;
      this.m22 = double11;
      this.m32 = double12;
      this.m03 = double13;
      this.m13 = double14;
      this.m23 = double15;
      this.m33 = double16;
   }

   public final void mulNormal(Matrix4d cX1, Matrix4d cX2) {
      if (this != cX1 && this != cX2) {
         this.m00 = cX1.m00 * cX2.m00 + cX1.m10 * cX2.m01 + cX1.m20 * cX2.m02 + cX1.m30 * cX2.m03;
         this.m10 = cX1.m00 * cX2.m10 + cX1.m10 * cX2.m11 + cX1.m20 * cX2.m12 + cX1.m30 * cX2.m13;
         this.m20 = cX1.m00 * cX2.m20 + cX1.m10 * cX2.m21 + cX1.m20 * cX2.m22 + cX1.m30 * cX2.m23;
         this.m30 = cX1.m00 * cX2.m30 + cX1.m10 * cX2.m31 + cX1.m20 * cX2.m32 + cX1.m30 * cX2.m33;
         this.m01 = cX1.m01 * cX2.m00 + cX1.m11 * cX2.m01 + cX1.m21 * cX2.m02 + cX1.m31 * cX2.m03;
         this.m11 = cX1.m01 * cX2.m10 + cX1.m11 * cX2.m11 + cX1.m21 * cX2.m12 + cX1.m31 * cX2.m13;
         this.m21 = cX1.m01 * cX2.m20 + cX1.m11 * cX2.m21 + cX1.m21 * cX2.m22 + cX1.m31 * cX2.m23;
         this.m31 = cX1.m01 * cX2.m30 + cX1.m11 * cX2.m31 + cX1.m21 * cX2.m32 + cX1.m31 * cX2.m33;
         this.m02 = cX1.m02 * cX2.m00 + cX1.m12 * cX2.m01 + cX1.m22 * cX2.m02 + cX1.m32 * cX2.m03;
         this.m12 = cX1.m02 * cX2.m10 + cX1.m12 * cX2.m11 + cX1.m22 * cX2.m12 + cX1.m32 * cX2.m13;
         this.m22 = cX1.m02 * cX2.m20 + cX1.m12 * cX2.m21 + cX1.m22 * cX2.m22 + cX1.m32 * cX2.m23;
         this.m32 = cX1.m02 * cX2.m30 + cX1.m12 * cX2.m31 + cX1.m22 * cX2.m32 + cX1.m32 * cX2.m33;
         this.m03 = cX1.m03 * cX2.m00 + cX1.m13 * cX2.m01 + cX1.m23 * cX2.m02 + cX1.m33 * cX2.m03;
         this.m13 = cX1.m03 * cX2.m10 + cX1.m13 * cX2.m11 + cX1.m23 * cX2.m12 + cX1.m33 * cX2.m13;
         this.m23 = cX1.m03 * cX2.m20 + cX1.m13 * cX2.m21 + cX1.m23 * cX2.m22 + cX1.m33 * cX2.m23;
         this.m33 = cX1.m03 * cX2.m30 + cX1.m13 * cX2.m31 + cX1.m23 * cX2.m32 + cX1.m33 * cX2.m33;
      } else {
         double var3 = cX1.m00 * cX2.m00 + cX1.m10 * cX2.m01 + cX1.m20 * cX2.m02 + cX1.m30 * cX2.m03;
         double var5 = cX1.m00 * cX2.m10 + cX1.m10 * cX2.m11 + cX1.m20 * cX2.m12 + cX1.m30 * cX2.m13;
         double var7 = cX1.m00 * cX2.m20 + cX1.m10 * cX2.m21 + cX1.m20 * cX2.m22 + cX1.m30 * cX2.m23;
         double var9 = cX1.m00 * cX2.m30 + cX1.m10 * cX2.m31 + cX1.m20 * cX2.m32 + cX1.m30 * cX2.m33;
         double var11 = cX1.m01 * cX2.m00 + cX1.m11 * cX2.m01 + cX1.m21 * cX2.m02 + cX1.m31 * cX2.m03;
         double var13 = cX1.m01 * cX2.m10 + cX1.m11 * cX2.m11 + cX1.m21 * cX2.m12 + cX1.m31 * cX2.m13;
         double var15 = cX1.m01 * cX2.m20 + cX1.m11 * cX2.m21 + cX1.m21 * cX2.m22 + cX1.m31 * cX2.m23;
         double var17 = cX1.m01 * cX2.m30 + cX1.m11 * cX2.m31 + cX1.m21 * cX2.m32 + cX1.m31 * cX2.m33;
         double var19 = cX1.m02 * cX2.m00 + cX1.m12 * cX2.m01 + cX1.m22 * cX2.m02 + cX1.m32 * cX2.m03;
         double var21 = cX1.m02 * cX2.m10 + cX1.m12 * cX2.m11 + cX1.m22 * cX2.m12 + cX1.m32 * cX2.m13;
         double var23 = cX1.m02 * cX2.m20 + cX1.m12 * cX2.m21 + cX1.m22 * cX2.m22 + cX1.m32 * cX2.m23;
         double var25 = cX1.m02 * cX2.m30 + cX1.m12 * cX2.m31 + cX1.m22 * cX2.m32 + cX1.m32 * cX2.m33;
         double var27 = cX1.m03 * cX2.m00 + cX1.m13 * cX2.m01 + cX1.m23 * cX2.m02 + cX1.m33 * cX2.m03;
         double var29 = cX1.m03 * cX2.m10 + cX1.m13 * cX2.m11 + cX1.m23 * cX2.m12 + cX1.m33 * cX2.m13;
         double var31 = cX1.m03 * cX2.m20 + cX1.m13 * cX2.m21 + cX1.m23 * cX2.m22 + cX1.m33 * cX2.m23;
         double var33 = cX1.m03 * cX2.m30 + cX1.m13 * cX2.m31 + cX1.m23 * cX2.m32 + cX1.m33 * cX2.m33;
         this.m00 = var3;
         this.m10 = var5;
         this.m20 = var7;
         this.m30 = var9;
         this.m01 = var11;
         this.m11 = var13;
         this.m21 = var15;
         this.m31 = var17;
         this.m02 = var19;
         this.m12 = var21;
         this.m22 = var23;
         this.m32 = var25;
         this.m03 = var27;
         this.m13 = var29;
         this.m23 = var31;
         this.m33 = var33;
      }
   }

   public final void setIdentity() {
      this.m_try(this);
   }

   public final double getM03() {
      return this.m30;
   }

   public final void setRotationTranslation(Quat4d eA, Vector3d eo, double double3) {
      this.m00 = double3 * (1.0 - 2.0 * eA.y * eA.y - 2.0 * eA.z * eA.z);
      this.m01 = double3 * (2.0 * (eA.x * eA.y + eA.w * eA.z));
      this.m02 = double3 * (2.0 * (eA.x * eA.z - eA.w * eA.y));
      this.m10 = double3 * (2.0 * (eA.x * eA.y - eA.w * eA.z));
      this.m11 = double3 * (1.0 - 2.0 * eA.x * eA.x - 2.0 * eA.z * eA.z);
      this.m12 = double3 * (2.0 * (eA.y * eA.z + eA.w * eA.x));
      this.m20 = double3 * (2.0 * (eA.x * eA.z + eA.w * eA.y));
      this.m21 = double3 * (2.0 * (eA.y * eA.z - eA.w * eA.x));
      this.m22 = double3 * (1.0 - 2.0 * eA.x * eA.x - 2.0 * eA.y * eA.y);
      this.m30 = eo.x;
      this.m31 = eo.y;
      this.m32 = eo.z;
      this.m03 = 0.0;
      this.m13 = 0.0;
      this.m23 = 0.0;
      this.m33 = 1.0;
   }

   public final void m_for(AxisAngle4d cR) {
      double[] var2 = new double[9];
      double[] var3 = new double[3];
      this.get(var3, var2);
      double var4 = 1.0 / Math.sqrt(cR.x * cR.x + cR.y * cR.y + cR.z * cR.z);
      double var6 = cR.x * var4;
      double var8 = cR.y * var4;
      double var10 = cR.z * var4;
      double var12 = Math.sin(cR.angle);
      double var14 = Math.cos(cR.angle);
      double var16 = 1.0 - var14;
      double var18 = cR.x * cR.z;
      double var20 = cR.x * cR.y;
      double var22 = cR.y * cR.z;
      this.m00 = (var16 * var6 * var6 + var14) * var3[0];
      this.m10 = (var16 * var20 - var12 * var10) * var3[1];
      this.m20 = (var16 * var18 + var12 * var8) * var3[2];
      this.m01 = (var16 * var20 + var12 * var10) * var3[0];
      this.m11 = (var16 * var8 * var8 + var14) * var3[1];
      this.m21 = (var16 * var22 - var12 * var6) * var3[2];
      this.m02 = (var16 * var18 - var12 * var8) * var3[0];
      this.m12 = (var16 * var22 + var12 * var6) * var3[1];
      this.m22 = (var16 * var10 * var10 + var14) * var3[2];
   }

   public final void normalize() {
      this.m00 = -this.m00;
      this.m10 = -this.m10;
      this.m20 = -this.m20;
      this.m30 = -this.m30;
      this.m01 = -this.m01;
      this.m11 = -this.m11;
      this.m21 = -this.m21;
      this.m31 = -this.m31;
      this.m02 = -this.m02;
      this.m12 = -this.m12;
      this.m22 = -this.m22;
      this.m32 = -this.m32;
      this.m03 = -this.m03;
      this.m13 = -this.m13;
      this.m23 = -this.m23;
      this.m33 = -this.m33;
   }

   public final void m_short(double double1) {
      this.m00 = double1;
   }

   public Matrix4d() {
      this.m00 = 0.0;
      this.m10 = 0.0;
      this.m20 = 0.0;
      this.m30 = 0.0;
      this.m01 = 0.0;
      this.m11 = 0.0;
      this.m21 = 0.0;
      this.m31 = 0.0;
      this.m02 = 0.0;
      this.m12 = 0.0;
      this.m22 = 0.0;
      this.m32 = 0.0;
      this.m03 = 0.0;
      this.m13 = 0.0;
      this.m23 = 0.0;
      this.m33 = 0.0;
   }

   public final double getM32() {
      return this.m33;
   }

   public final double getM10() {
      return this.m01;
   }

   public final void m_new(Matrix4d cX) {
      double var3 = this.m00 * cX.m00 + this.m10 * cX.m01 + this.m20 * cX.m02 + this.m30 * cX.m03;
      double var5 = this.m00 * cX.m10 + this.m10 * cX.m11 + this.m20 * cX.m12 + this.m30 * cX.m13;
      double var7 = this.m00 * cX.m20 + this.m10 * cX.m21 + this.m20 * cX.m22 + this.m30 * cX.m23;
      double var9 = this.m00 * cX.m30 + this.m10 * cX.m31 + this.m20 * cX.m32 + this.m30 * cX.m33;
      double var11 = this.m01 * cX.m00 + this.m11 * cX.m01 + this.m21 * cX.m02 + this.m31 * cX.m03;
      double var13 = this.m01 * cX.m10 + this.m11 * cX.m11 + this.m21 * cX.m12 + this.m31 * cX.m13;
      double var15 = this.m01 * cX.m20 + this.m11 * cX.m21 + this.m21 * cX.m22 + this.m31 * cX.m23;
      double var17 = this.m01 * cX.m30 + this.m11 * cX.m31 + this.m21 * cX.m32 + this.m31 * cX.m33;
      double var19 = this.m02 * cX.m00 + this.m12 * cX.m01 + this.m22 * cX.m02 + this.m32 * cX.m03;
      double var21 = this.m02 * cX.m10 + this.m12 * cX.m11 + this.m22 * cX.m12 + this.m32 * cX.m13;
      Tuple3f.getAxisNames();
      double var23 = this.m02 * cX.m20 + this.m12 * cX.m21 + this.m22 * cX.m22 + this.m32 * cX.m23;
      double var25 = this.m02 * cX.m30 + this.m12 * cX.m31 + this.m22 * cX.m32 + this.m32 * cX.m33;
      double var27 = this.m03 * cX.m00 + this.m13 * cX.m01 + this.m23 * cX.m02 + this.m33 * cX.m03;
      double var29 = this.m03 * cX.m10 + this.m13 * cX.m11 + this.m23 * cX.m12 + this.m33 * cX.m13;
      double var31 = this.m03 * cX.m20 + this.m13 * cX.m21 + this.m23 * cX.m22 + this.m33 * cX.m23;
      double var33 = this.m03 * cX.m30 + this.m13 * cX.m31 + this.m23 * cX.m32 + this.m33 * cX.m33;
      this.m00 = var3;
      this.m10 = var5;
      this.m20 = var7;
      this.m30 = var9;
      this.m01 = var11;
      this.m11 = var13;
      this.m21 = var15;
      this.m31 = var17;
      this.m02 = var19;
      this.m12 = var21;
      this.m22 = var23;
      this.m32 = var25;
      this.m03 = var27;
      this.m13 = var29;
      this.m23 = var31;
      this.m33 = var33;
   }

   public final void m_int(double double1) {
      double[] var3 = new double[9];
      double[] var4 = new double[3];
      this.get(var4, var3);
      this.m00 = var3[0] * double1;
      this.m10 = var3[1] * double1;
      this.m20 = var3[2] * double1;
      this.m01 = var3[3] * double1;
      this.m11 = var3[4] * double1;
      this.m21 = var3[5] * double1;
      this.m02 = var3[6] * double1;
      this.m12 = var3[7] * double1;
      this.m22 = var3[8] * double1;
   }

   @Override
   public boolean equals(Object object) {
      try {
         Matrix4d var2 = (Matrix4d)object;
         return this.m00 == var2.m00
            && this.m10 == var2.m10
            && this.m20 == var2.m20
            && this.m30 == var2.m30
            && this.m01 == var2.m01
            && this.m11 == var2.m11
            && this.m21 == var2.m21
            && this.m31 == var2.m31
            && this.m02 == var2.m02
            && this.m12 == var2.m12
            && this.m22 == var2.m22
            && this.m32 == var2.m32
            && this.m03 == var2.m03
            && this.m13 == var2.m13
            && this.m23 == var2.m23
            && this.m33 == var2.m33;
      } catch (ClassCastException var3) {
         return false;
      } catch (NullPointerException var4) {
         return false;
      }
   }

   public final void setRotationTranslationScale(Quat4f eF, Vector3d eo, double double3) {
      this.m00 = double3 * (1.0 - 2.0 * eF.y * eF.y - 2.0 * eF.z * eF.z);
      this.m01 = double3 * (2.0 * (eF.x * eF.y + eF.w * eF.z));
      this.m02 = double3 * (2.0 * (eF.x * eF.z - eF.w * eF.y));
      this.m10 = double3 * (2.0 * (eF.x * eF.y - eF.w * eF.z));
      this.m11 = double3 * (1.0 - 2.0 * eF.x * eF.x - 2.0 * eF.z * eF.z);
      this.m12 = double3 * (2.0 * (eF.y * eF.z + eF.w * eF.x));
      this.m20 = double3 * (2.0 * (eF.x * eF.z + eF.w * eF.y));
      this.m21 = double3 * (2.0 * (eF.y * eF.z - eF.w * eF.x));
      this.m22 = double3 * (1.0 - 2.0 * eF.x * eF.x - 2.0 * eF.y * eF.y);
      this.m30 = eo.x;
      this.m31 = eo.y;
      this.m32 = eo.z;
      this.m03 = 0.0;
      this.m13 = 0.0;
      this.m23 = 0.0;
      this.m33 = 1.0;
   }

   public final void m_switch(double double1) {
      this.m23 = double1;
   }

   public final void setColumn(int integer, double[] arr) {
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
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4d4"));
      }
   }

   public final void transform(Quat4d eA) {
      double[] var2 = new double[9];
      double[] var3 = new double[3];
      this.get(var3, var2);
      double var4 = 0.25 * (1.0 + var2[0] + var2[4] + var2[8]);
      if (!((var4 < 0.0 ? -var4 : var4) < 1.0E-30)) {
         eA.w = Math.sqrt(var4);
         var4 = 0.25 / eA.w;
         eA.x = (var2[7] - var2[5]) * var4;
         eA.y = (var2[2] - var2[6]) * var4;
         eA.z = (var2[3] - var2[1]) * var4;
      } else {
         eA.w = 0.0;
         var4 = -0.5 * (var2[4] + var2[8]);
         if (!((var4 < 0.0 ? -var4 : var4) < 1.0E-30)) {
            eA.x = Math.sqrt(var4);
            var4 = 0.5 / eA.x;
            eA.y = var2[3] * var4;
            eA.z = var2[6] * var4;
         } else {
            eA.x = 0.0;
            var4 = 0.5 * (1.0 - var2[8]);
            if (!((var4 < 0.0 ? -var4 : var4) < 1.0E-30)) {
               eA.y = Math.sqrt(var4);
               eA.z = var2[7] / (2.0 * eA.y);
            } else {
               eA.y = 0.0;
               eA.z = 1.0;
            }
         }
      }
   }

   public final void m_throws(double double1) {
      this.m03 = double1;
   }

   final void m_try(Matrix4d cX) {
      Tuple3f.getAxisNames();
      double[] var3 = new double[16];
      int[] var4 = new int[4];
      double[] var8 = new double[]{
         cX.m00, cX.m10, cX.m20, cX.m30, cX.m01, cX.m11, cX.m21, cX.m31, cX.m02, cX.m12, cX.m22, cX.m32, cX.m03, cX.m13, cX.m23, cX.m33
      };
      if (!equals(var8, var4)) {
         throw new OptiFineConfigurationException(VecMathI18n.getMessage("Matrix4d10"));
      }

      for (int var5 = 0; var5 < 16; var5++) {
         var3[var5] = 0.0;
      }

      var3[0] = 1.0;
      var3[5] = 1.0;
      var3[10] = 1.0;
      var3[15] = 1.0;
      epsilonEquals(var8, var4, var3);
      this.m00 = var3[0];
      this.m10 = var3[1];
      this.m20 = var3[2];
      this.m30 = var3[3];
      this.m01 = var3[4];
      this.m11 = var3[5];
      this.m21 = var3[6];
      this.m31 = var3[7];
      this.m02 = var3[8];
      this.m12 = var3[9];
      this.m22 = var3[10];
      this.m32 = var3[11];
      this.m03 = var3[12];
      this.m13 = var3[13];
      this.m23 = var3[14];
      this.m33 = var3[15];
   }

   public final void m_float(double double1) {
      this.m11 = double1;
   }

   public final double setPerspective(Matrix3f cW, Vector3d eo) {
      double[] var3 = new double[9];
      double[] var4 = new double[3];
      this.get(var4, var3);
      cW.m00 = (float)var3[0];
      cW.m01 = (float)var3[1];
      cW.m02 = (float)var3[2];
      cW.m10 = (float)var3[3];
      cW.m11 = (float)var3[4];
      cW.m12 = (float)var3[5];
      cW.m20 = (float)var3[6];
      cW.m21 = (float)var3[7];
      cW.m22 = (float)var3[8];
      eo.x = this.m30;
      eo.y = this.m31;
      eo.z = this.m32;
      return Matrix3d.getArrayElement(var4);
   }

   public final double gs() {
      return this.m23;
   }

   public final void add(Matrix4d cX1, Matrix4d cX2) {
      if (this != cX1 && this != cX2) {
         this.m00 = cX1.m00 * cX2.m00 + cX1.m10 * cX2.m10 + cX1.m20 * cX2.m20 + cX1.m30 * cX2.m30;
         this.m10 = cX1.m00 * cX2.m01 + cX1.m10 * cX2.m11 + cX1.m20 * cX2.m21 + cX1.m30 * cX2.m31;
         this.m20 = cX1.m00 * cX2.m02 + cX1.m10 * cX2.m12 + cX1.m20 * cX2.m22 + cX1.m30 * cX2.m32;
         this.m30 = cX1.m00 * cX2.m03 + cX1.m10 * cX2.m13 + cX1.m20 * cX2.m23 + cX1.m30 * cX2.m33;
         this.m01 = cX1.m01 * cX2.m00 + cX1.m11 * cX2.m10 + cX1.m21 * cX2.m20 + cX1.m31 * cX2.m30;
         this.m11 = cX1.m01 * cX2.m01 + cX1.m11 * cX2.m11 + cX1.m21 * cX2.m21 + cX1.m31 * cX2.m31;
         this.m21 = cX1.m01 * cX2.m02 + cX1.m11 * cX2.m12 + cX1.m21 * cX2.m22 + cX1.m31 * cX2.m32;
         this.m31 = cX1.m01 * cX2.m03 + cX1.m11 * cX2.m13 + cX1.m21 * cX2.m23 + cX1.m31 * cX2.m33;
         this.m02 = cX1.m02 * cX2.m00 + cX1.m12 * cX2.m10 + cX1.m22 * cX2.m20 + cX1.m32 * cX2.m30;
         this.m12 = cX1.m02 * cX2.m01 + cX1.m12 * cX2.m11 + cX1.m22 * cX2.m21 + cX1.m32 * cX2.m31;
         this.m22 = cX1.m02 * cX2.m02 + cX1.m12 * cX2.m12 + cX1.m22 * cX2.m22 + cX1.m32 * cX2.m32;
         this.m32 = cX1.m02 * cX2.m03 + cX1.m12 * cX2.m13 + cX1.m22 * cX2.m23 + cX1.m32 * cX2.m33;
         this.m03 = cX1.m03 * cX2.m00 + cX1.m13 * cX2.m10 + cX1.m23 * cX2.m20 + cX1.m33 * cX2.m30;
         this.m13 = cX1.m03 * cX2.m01 + cX1.m13 * cX2.m11 + cX1.m23 * cX2.m21 + cX1.m33 * cX2.m31;
         this.m23 = cX1.m03 * cX2.m02 + cX1.m13 * cX2.m12 + cX1.m23 * cX2.m22 + cX1.m33 * cX2.m32;
         this.m33 = cX1.m03 * cX2.m03 + cX1.m13 * cX2.m13 + cX1.m23 * cX2.m23 + cX1.m33 * cX2.m33;
      } else {
         double var4 = cX1.m00 * cX2.m00 + cX1.m10 * cX2.m10 + cX1.m20 * cX2.m20 + cX1.m30 * cX2.m30;
         double var6 = cX1.m00 * cX2.m01 + cX1.m10 * cX2.m11 + cX1.m20 * cX2.m21 + cX1.m30 * cX2.m31;
         double var8 = cX1.m00 * cX2.m02 + cX1.m10 * cX2.m12 + cX1.m20 * cX2.m22 + cX1.m30 * cX2.m32;
         double var10 = cX1.m00 * cX2.m03 + cX1.m10 * cX2.m13 + cX1.m20 * cX2.m23 + cX1.m30 * cX2.m33;
         double var12 = cX1.m01 * cX2.m00 + cX1.m11 * cX2.m10 + cX1.m21 * cX2.m20 + cX1.m31 * cX2.m30;
         double var14 = cX1.m01 * cX2.m01 + cX1.m11 * cX2.m11 + cX1.m21 * cX2.m21 + cX1.m31 * cX2.m31;
         double var16 = cX1.m01 * cX2.m02 + cX1.m11 * cX2.m12 + cX1.m21 * cX2.m22 + cX1.m31 * cX2.m32;
         double var18 = cX1.m01 * cX2.m03 + cX1.m11 * cX2.m13 + cX1.m21 * cX2.m23 + cX1.m31 * cX2.m33;
         double var20 = cX1.m02 * cX2.m00 + cX1.m12 * cX2.m10 + cX1.m22 * cX2.m20 + cX1.m32 * cX2.m30;
         double var22 = cX1.m02 * cX2.m01 + cX1.m12 * cX2.m11 + cX1.m22 * cX2.m21 + cX1.m32 * cX2.m31;
         double var24 = cX1.m02 * cX2.m02 + cX1.m12 * cX2.m12 + cX1.m22 * cX2.m22 + cX1.m32 * cX2.m32;
         double var26 = cX1.m02 * cX2.m03 + cX1.m12 * cX2.m13 + cX1.m22 * cX2.m23 + cX1.m32 * cX2.m33;
         double var28 = cX1.m03 * cX2.m00 + cX1.m13 * cX2.m10 + cX1.m23 * cX2.m20 + cX1.m33 * cX2.m30;
         double var30 = cX1.m03 * cX2.m01 + cX1.m13 * cX2.m11 + cX1.m23 * cX2.m21 + cX1.m33 * cX2.m31;
         double var32 = cX1.m03 * cX2.m02 + cX1.m13 * cX2.m12 + cX1.m23 * cX2.m22 + cX1.m33 * cX2.m32;
         double var34 = cX1.m03 * cX2.m03 + cX1.m13 * cX2.m13 + cX1.m23 * cX2.m23 + cX1.m33 * cX2.m33;
         this.m00 = var4;
         this.m10 = var6;
         this.m20 = var8;
         this.m30 = var10;
         this.m01 = var12;
         this.m11 = var14;
         this.m21 = var16;
         this.m31 = var18;
         this.m02 = var20;
         this.m12 = var22;
         this.m22 = var24;
         this.m32 = var26;
         this.m03 = var28;
         this.m13 = var30;
         this.m23 = var32;
         this.m33 = var34;
      }
   }

   public final void setRow(int integer, me.remix.util.math.vec.Vector4d eB) {
      if (integer == 0) {
         eB.x = this.m00;
         eB.y = this.m01;
         eB.z = this.m02;
         eB.w = this.m03;
      } else if (integer == 1) {
         eB.x = this.m10;
         eB.y = this.m11;
         eB.z = this.m12;
         eB.w = this.m13;
      } else if (integer == 2) {
         eB.x = this.m20;
         eB.y = this.m21;
         eB.z = this.m22;
         eB.w = this.m23;
      } else {
         if (integer != 3) {
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4d3"));
         }

         eB.x = this.m30;
         eB.y = this.m31;
         eB.z = this.m32;
         eB.w = this.m33;
      }
   }

   public final void set(double double1) {
      double var3 = Math.sin(double1);
      double var5 = Math.cos(double1);
      this.m00 = 1.0;
      this.m10 = 0.0;
      this.m20 = 0.0;
      this.m30 = 0.0;
      this.m01 = 0.0;
      this.m11 = var5;
      this.m21 = -var3;
      this.m31 = 0.0;
      this.m02 = 0.0;
      this.m12 = var3;
      this.m22 = var5;
      this.m32 = 0.0;
      this.m03 = 0.0;
      this.m13 = 0.0;
      this.m23 = 0.0;
      this.m33 = 1.0;
   }

   public Matrix4d(Matrix4f cY) {
      this.m00 = cY.m00;
      this.m10 = cY.m01;
      this.m20 = cY.m02;
      this.m30 = cY.m03;
      this.m01 = cY.m10;
      this.m11 = cY.m11;
      this.m21 = cY.m12;
      this.m31 = cY.m13;
      this.m02 = cY.m20;
      this.m12 = cY.m21;
      this.m22 = cY.m22;
      this.m32 = cY.m23;
      this.m03 = cY.m30;
      this.m13 = cY.m31;
      this.m23 = cY.m32;
      this.m33 = cY.m33;
   }

   @Override
   public String toString() {
      return this.m00
         + ", "
         + this.m10
         + ", "
         + this.m20
         + ", "
         + this.m30
         + "\n"
         + this.m01
         + ", "
         + this.m11
         + ", "
         + this.m21
         + ", "
         + this.m31
         + "\n"
         + this.m02
         + ", "
         + this.m12
         + ", "
         + this.m22
         + ", "
         + this.m32
         + "\n"
         + this.m03
         + ", "
         + this.m13
         + ", "
         + this.m23
         + ", "
         + this.m33
         + "\n";
   }

   public final void m_break(double double1) {
      this.m10 = double1;
   }

   public Matrix4d(double[] arr) {
      this.m00 = arr[0];
      this.m10 = arr[1];
      this.m20 = arr[2];
      this.m30 = arr[3];
      this.m01 = arr[4];
      this.m11 = arr[5];
      this.m21 = arr[6];
      this.m31 = arr[7];
      this.m02 = arr[8];
      this.m12 = arr[9];
      this.m22 = arr[10];
      this.m32 = arr[11];
      this.m03 = arr[12];
      this.m13 = arr[13];
      this.m23 = arr[14];
      this.m33 = arr[15];
   }

   public final void setM33(double double1) {
      this.m21 = double1;
   }

   private final void get(double[] arr1, double[] arr2) {
      double[] var3 = new double[]{this.m00, this.m10, this.m20, this.m01, this.m11, this.m21, this.m02, this.m12, this.m22};
      Matrix3d.eigenDecompose(var3, arr1, arr2);
   }

   public final void set(Quat4d eA) {
      double[] var2 = new double[9];
      double[] var3 = new double[3];
      this.get(var3, var2);
      this.m00 = (1.0 - 2.0 * eA.y * eA.y - 2.0 * eA.z * eA.z) * var3[0];
      this.m01 = 2.0 * (eA.x * eA.y + eA.w * eA.z) * var3[0];
      this.m02 = 2.0 * (eA.x * eA.z - eA.w * eA.y) * var3[0];
      this.m10 = 2.0 * (eA.x * eA.y - eA.w * eA.z) * var3[1];
      this.m11 = (1.0 - 2.0 * eA.x * eA.x - 2.0 * eA.z * eA.z) * var3[1];
      this.m12 = 2.0 * (eA.y * eA.z + eA.w * eA.x) * var3[1];
      this.m20 = 2.0 * (eA.x * eA.z + eA.w * eA.y) * var3[2];
      this.m21 = 2.0 * (eA.y * eA.z - eA.w * eA.x) * var3[2];
      this.m22 = (1.0 - 2.0 * eA.x * eA.x - 2.0 * eA.y * eA.y) * var3[2];
   }

   public final void m_byte(Matrix4d cX) {
      this.m00 = -cX.m00;
      this.m10 = -cX.m10;
      this.m20 = -cX.m20;
      this.m30 = -cX.m30;
      this.m01 = -cX.m01;
      this.m11 = -cX.m11;
      this.m21 = -cX.m21;
      this.m31 = -cX.m31;
      this.m02 = -cX.m02;
      this.m12 = -cX.m12;
      this.m22 = -cX.m22;
      this.m32 = -cX.m32;
      this.m03 = -cX.m03;
      this.m13 = -cX.m13;
      this.m23 = -cX.m23;
      this.m33 = -cX.m33;
   }

   public final void m_if(int integer, double[] arr) {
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
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4d2"));
         }

         arr[0] = this.m03;
         arr[1] = this.m13;
         arr[2] = this.m23;
         arr[3] = this.m33;
      }
   }

   public Matrix4d(Matrix3d cV, Vector3d eo, double double3) {
      this.m00 = cV.m00 * double3;
      this.m10 = cV.m01 * double3;
      this.m20 = cV.m02 * double3;
      this.m30 = eo.x;
      this.m01 = cV.m10 * double3;
      this.m11 = cV.m11 * double3;
      this.m21 = cV.m12 * double3;
      this.m31 = eo.y;
      this.m02 = cV.m20_old * double3;
      this.m12 = cV.m20 * double3;
      this.m22 = cV.m22 * double3;
      this.m32 = eo.z;
      this.m03 = 0.0;
      this.m13 = 0.0;
      this.m23 = 0.0;
      this.m33 = 1.0;
   }

   public final void setRotationWithFov(Quat4f eF, Vector3f et, float float3) {
      this.m00 = float3 * (1.0 - 2.0 * eF.y * eF.y - 2.0 * eF.z * eF.z);
      this.m01 = float3 * (2.0 * (eF.x * eF.y + eF.w * eF.z));
      this.m02 = float3 * (2.0 * (eF.x * eF.z - eF.w * eF.y));
      this.m10 = float3 * (2.0 * (eF.x * eF.y - eF.w * eF.z));
      this.m11 = float3 * (1.0 - 2.0 * eF.x * eF.x - 2.0 * eF.z * eF.z);
      this.m12 = float3 * (2.0 * (eF.y * eF.z + eF.w * eF.x));
      this.m20 = float3 * (2.0 * (eF.x * eF.z + eF.w * eF.y));
      this.m21 = float3 * (2.0 * (eF.y * eF.z - eF.w * eF.x));
      this.m22 = float3 * (1.0 - 2.0 * eF.x * eF.x - 2.0 * eF.y * eF.y);
      this.m30 = et.x;
      this.m31 = et.y;
      this.m32 = et.z;
      this.m03 = 0.0;
      this.m13 = 0.0;
      this.m23 = 0.0;
      this.m33 = 1.0;
   }

   public final void m_int(int integer, me.remix.util.math.vec.Vector4d eB) {
      if (integer == 0) {
         eB.x = this.m00;
         eB.y = this.m10;
         eB.z = this.m20;
         eB.w = this.m30;
      } else if (integer == 1) {
         eB.x = this.m01;
         eB.y = this.m11;
         eB.z = this.m21;
         eB.w = this.m31;
      } else if (integer == 2) {
         eB.x = this.m02;
         eB.y = this.m12;
         eB.z = this.m22;
         eB.w = this.m32;
      } else {
         if (integer != 3) {
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4d2"));
         }

         eB.x = this.m03;
         eB.y = this.m13;
         eB.z = this.m23;
         eB.w = this.m33;
      }
   }

   static void epsilonEquals(double[] arr1, int[] arr, double[] arr3) {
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

   public final double getM33() {
      return this.m00;
   }

   public final double determinant() {
      double[] var1 = new double[9];
      double[] var2 = new double[3];
      this.get(var2, var1);
      return Matrix3d.getArrayElement(var2);
   }

   public final void setTranslation(Vector3d eo) {
      double var2 = this.m00 * eo.x + this.m10 * eo.y + this.m20 * eo.z;
      double var4 = this.m01 * eo.x + this.m11 * eo.y + this.m21 * eo.z;
      eo.z = this.m02 * eo.x + this.m12 * eo.y + this.m22 * eo.z;
      eo.x = var2;
      eo.y = var4;
   }

   static boolean equals(double[] var0, int[] var1) {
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
            throw new RuntimeException(VecMathI18n.getMessage("Matrix4d11"));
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

   public final double fV() {
      return this.m21;
   }

   public final void setElement(int integer1, int integer2, double double3) {
      switch (integer1) {
         case 0:
            switch (integer2) {
               case 0:
                  this.m00 = double3;
                  return;
               case 1:
                  this.m10 = double3;
                  return;
               case 2:
                  this.m20 = double3;
                  return;
               case 3:
                  this.m30 = double3;
                  return;
               default:
                  throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4d0"));
            }
         case 1:
            switch (integer2) {
               case 0:
                  this.m01 = double3;
                  return;
               case 1:
                  this.m11 = double3;
                  return;
               case 2:
                  this.m21 = double3;
                  return;
               case 3:
                  this.m31 = double3;
                  return;
               default:
                  throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4d0"));
            }
         case 2:
            switch (integer2) {
               case 0:
                  this.m02 = double3;
                  return;
               case 1:
                  this.m12 = double3;
                  return;
               case 2:
                  this.m22 = double3;
                  return;
               case 3:
                  this.m32 = double3;
                  return;
               default:
                  throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4d0"));
            }
         case 3:
            switch (integer2) {
               case 0:
                  this.m03 = double3;
                  return;
               case 1:
                  this.m13 = double3;
                  return;
               case 2:
                  this.m23 = double3;
                  return;
               case 3:
                  this.m33 = double3;
                  return;
               default:
                  throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4d0"));
            }
         default:
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4d0"));
      }
   }

   public final void m_super(double double1) {
      double var3 = Math.sin(double1);
      double var5 = Math.cos(double1);
      this.m00 = var5;
      this.m10 = -var3;
      this.m20 = 0.0;
      this.m30 = 0.0;
      this.m01 = var3;
      this.m11 = var5;
      this.m21 = 0.0;
      this.m31 = 0.0;
      this.m02 = 0.0;
      this.m12 = 0.0;
      this.m22 = 1.0;
      this.m32 = 0.0;
      this.m03 = 0.0;
      this.m13 = 0.0;
      this.m23 = 0.0;
      this.m33 = 1.0;
   }

   public final void setRow(int integer, double[] arr) {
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
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4d7"));
      }
   }

   public final void m_class(double double1) {
      this.m20 = double1;
   }

   public final void m_else(Matrix3d cV) {
      double[] var2 = new double[9];
      double[] var3 = new double[3];
      this.get(var3, var2);
      this.m00 = cV.m00 * var3[0];
      this.m10 = cV.m01 * var3[1];
      this.m20 = cV.m02 * var3[2];
      this.m01 = cV.m10 * var3[0];
      this.m11 = cV.m11 * var3[1];
      this.m21 = cV.m12 * var3[2];
      this.m02 = cV.m20_old * var3[0];
      this.m12 = cV.m20 * var3[1];
      this.m22 = cV.m22 * var3[2];
   }

   public final void setMatrixTranslation(Matrix3d cV, Vector3d eo, double double3) {
      this.m00 = cV.m00 * double3;
      this.m10 = cV.m01 * double3;
      this.m20 = cV.m02 * double3;
      this.m30 = eo.x;
      this.m01 = cV.m10 * double3;
      this.m11 = cV.m11 * double3;
      this.m21 = cV.m12 * double3;
      this.m31 = eo.y;
      this.m02 = cV.m20_old * double3;
      this.m12 = cV.m20 * double3;
      this.m22 = cV.m22 * double3;
      this.m32 = eo.z;
      this.m03 = 0.0;
      this.m13 = 0.0;
      this.m23 = 0.0;
      this.m33 = 1.0;
   }

   public final void transpose() {
      double var1 = this.m01;
      this.m01 = this.m10;
      this.m10 = var1;
      var1 = this.m02;
      this.m02 = this.m20;
      this.m20 = var1;
      var1 = this.m03;
      this.m03 = this.m30;
      this.m30 = var1;
      var1 = this.m12;
      this.m12 = this.m21;
      this.m21 = var1;
      var1 = this.m13;
      this.m13 = this.m31;
      this.m31 = var1;
      var1 = this.m23;
      this.m23 = this.m32;
      this.m32 = var1;
   }

   public final void reset() {
      this.m00 = 1.0;
      this.m10 = 0.0;
      this.m20 = 0.0;
      this.m30 = 0.0;
      this.m01 = 0.0;
      this.m11 = 1.0;
      this.m21 = 0.0;
      this.m31 = 0.0;
      this.m02 = 0.0;
      this.m12 = 0.0;
      this.m22 = 1.0;
      this.m32 = 0.0;
      this.m03 = 0.0;
      this.m13 = 0.0;
      this.m23 = 0.0;
      this.m33 = 1.0;
   }

   public final void m_double(double double1) {
      this.m02 = double1;
   }

   public final double getM11() {
      double var1 = this.m00
         * (
            this.m11 * this.m22 * this.m33
               + this.m21 * this.m32 * this.m13
               + this.m31 * this.m12 * this.m23
               - this.m31 * this.m22 * this.m13
               - this.m11 * this.m32 * this.m23
               - this.m21 * this.m12 * this.m33
         );
      var1 -= this.m10
         * (
            this.m01 * this.m22 * this.m33
               + this.m21 * this.m32 * this.m03
               + this.m31 * this.m02 * this.m23
               - this.m31 * this.m22 * this.m03
               - this.m01 * this.m32 * this.m23
               - this.m21 * this.m02 * this.m33
         );
      var1 += this.m20
         * (
            this.m01 * this.m12 * this.m33
               + this.m11 * this.m32 * this.m03
               + this.m31 * this.m02 * this.m13
               - this.m31 * this.m12 * this.m03
               - this.m01 * this.m32 * this.m13
               - this.m11 * this.m02 * this.m33
         );
      return var1
         - this.m30
            * (
               this.m01 * this.m12 * this.m23
                  + this.m11 * this.m22 * this.m03
                  + this.m21 * this.m02 * this.m13
                  - this.m21 * this.m12 * this.m03
                  - this.m01 * this.m22 * this.m13
                  - this.m11 * this.m02 * this.m23
            );
   }

   public boolean equals(Matrix4d cX) {
      try {
         return this.m00 == cX.m00
            && this.m10 == cX.m10
            && this.m20 == cX.m20
            && this.m30 == cX.m30
            && this.m01 == cX.m01
            && this.m11 == cX.m11
            && this.m21 == cX.m21
            && this.m31 == cX.m31
            && this.m02 == cX.m02
            && this.m12 == cX.m12
            && this.m22 == cX.m22
            && this.m32 == cX.m32
            && this.m03 == cX.m03
            && this.m13 == cX.m13
            && this.m23 == cX.m23
            && this.m33 == cX.m33;
      } catch (NullPointerException var3) {
         return false;
      }
   }

   public final double getM22() {
      return this.m12;
   }

   public final void m_char(Matrix4d cX) {
      this.m_try(cX);
   }

   public final double getM02() {
      return this.m31;
   }

   public final void setColumn(int integer, double double2, double double3, double double4, double double5) {
      switch (integer) {
         case 0:
            this.m00 = double2;
            this.m01 = double3;
            this.m02 = double4;
            this.m03 = double5;
            break;
         case 1:
            this.m10 = double2;
            this.m11 = double3;
            this.m12 = double4;
            this.m13 = double5;
            break;
         case 2:
            this.m20 = double2;
            this.m21 = double3;
            this.m22 = double4;
            this.m23 = double5;
            break;
         case 3:
            this.m30 = double2;
            this.m31 = double3;
            this.m32 = double4;
            this.m33 = double5;
            break;
         default:
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4d7"));
      }
   }

   public final void setOrtho(Matrix3f cW, Vector3f et, float float3) {
      this.m00 = cW.m00 * float3;
      this.m10 = cW.m01 * float3;
      this.m20 = cW.m02 * float3;
      this.m30 = et.x;
      this.m01 = cW.m10 * float3;
      this.m11 = cW.m11 * float3;
      this.m21 = cW.m12 * float3;
      this.m31 = et.y;
      this.m02 = cW.m20 * float3;
      this.m12 = cW.m21 * float3;
      this.m22 = cW.m22 * float3;
      this.m32 = et.z;
      this.m03 = 0.0;
      this.m13 = 0.0;
      this.m23 = 0.0;
      this.m33 = 1.0;
   }

   public final void m_catch(double double1) {
      this.m01 = double1;
   }

   public final double getM00() {
      return this.m10;
   }

   public final void set(Matrix3f cW) {
      double[] var2 = new double[9];
      double[] var3 = new double[3];
      this.get(var3, var2);
      this.m00 = cW.m00 * var3[0];
      this.m10 = cW.m01 * var3[1];
      this.m20 = cW.m02 * var3[2];
      this.m01 = cW.m10 * var3[0];
      this.m11 = cW.m11 * var3[1];
      this.m21 = cW.m12 * var3[2];
      this.m02 = cW.m20 * var3[0];
      this.m12 = cW.m21 * var3[1];
      this.m22 = cW.m22 * var3[2];
   }

   public final void setRotationScale(double double1, Matrix4d cX) {
      this.m00 = cX.m00 + double1;
      this.m10 = cX.m10 + double1;
      this.m20 = cX.m20 + double1;
      this.m30 = cX.m30 + double1;
      this.m01 = cX.m01 + double1;
      this.m11 = cX.m11 + double1;
      this.m21 = cX.m21 + double1;
      this.m31 = cX.m31 + double1;
      this.m02 = cX.m02 + double1;
      this.m12 = cX.m12 + double1;
      this.m22 = cX.m22 + double1;
      this.m32 = cX.m32 + double1;
      this.m03 = cX.m03 + double1;
      this.m13 = cX.m13 + double1;
      this.m23 = cX.m23 + double1;
      this.m33 = cX.m33 + double1;
   }

   public final double getM01() {
      return this.m02;
   }

   public final void m_const(double double1) {
      this.m12 = double1;
   }

   public Matrix4d(Matrix3f cW, Vector3d eo, double double3) {
      this.m00 = cW.m00 * double3;
      this.m10 = cW.m01 * double3;
      this.m20 = cW.m02 * double3;
      this.m30 = eo.x;
      this.m01 = cW.m10 * double3;
      this.m11 = cW.m11 * double3;
      this.m21 = cW.m12 * double3;
      this.m31 = eo.y;
      this.m02 = cW.m20 * double3;
      this.m12 = cW.m21 * double3;
      this.m22 = cW.m22 * double3;
      this.m32 = eo.z;
      this.m03 = 0.0;
      this.m13 = 0.0;
      this.m23 = 0.0;
      this.m33 = 1.0;
   }

   public final double gu() {
      return this.m03;
   }

   public final void setRow(int integer, double double2, double double3, double double4, double double5) {
      switch (integer) {
         case 0:
            this.m00 = double2;
            this.m10 = double3;
            this.m20 = double4;
            this.m30 = double5;
            break;
         case 1:
            this.m01 = double2;
            this.m11 = double3;
            this.m21 = double4;
            this.m31 = double5;
            break;
         case 2:
            this.m02 = double2;
            this.m12 = double3;
            this.m22 = double4;
            this.m32 = double5;
            break;
         case 3:
            this.m03 = double2;
            this.m13 = double3;
            this.m23 = double4;
            this.m33 = double5;
            break;
         default:
            throw new ArrayIndexOutOfBoundsException(VecMathI18n.getMessage("Matrix4d4"));
      }
   }

   public final void setLookDirection(Tuple4d ey1, Tuple4d ey2) {
      double var3 = this.m00 * ey1.x + this.m10 * ey1.y + this.m20 * ey1.z + this.m30 * ey1.w;
      double var5 = this.m01 * ey1.x + this.m11 * ey1.y + this.m21 * ey1.z + this.m31 * ey1.w;
      double var7 = this.m02 * ey1.x + this.m12 * ey1.y + this.m22 * ey1.z + this.m32 * ey1.w;
      ey2.w = this.m03 * ey1.x + this.m13 * ey1.y + this.m23 * ey1.z + this.m33 * ey1.w;
      ey2.x = var3;
      ey2.y = var5;
      ey2.z = var7;
   }

   public Matrix4d(Matrix4d cX) {
      this.m00 = cX.m00;
      this.m10 = cX.m10;
      this.m20 = cX.m20;
      this.m30 = cX.m30;
      this.m01 = cX.m01;
      this.m11 = cX.m11;
      this.m21 = cX.m21;
      this.m31 = cX.m31;
      this.m02 = cX.m02;
      this.m12 = cX.m12;
      this.m22 = cX.m22;
      this.m32 = cX.m32;
      this.m03 = cX.m03;
      this.m13 = cX.m13;
      this.m23 = cX.m23;
      this.m33 = cX.m33;
   }

   public boolean epsilonEquals(Matrix4d cX, double double2) {
      double var4 = this.m00 - cX.m00;
      if ((var4 < 0.0 ? -var4 : var4) > double2) {
         return false;
      }

      var4 = this.m10 - cX.m10;
      if ((var4 < 0.0 ? -var4 : var4) > double2) {
         return false;
      }

      var4 = this.m20 - cX.m20;
      if ((var4 < 0.0 ? -var4 : var4) > double2) {
         return false;
      }

      var4 = this.m30 - cX.m30;
      if ((var4 < 0.0 ? -var4 : var4) > double2) {
         return false;
      }

      var4 = this.m01 - cX.m01;
      if ((var4 < 0.0 ? -var4 : var4) > double2) {
         return false;
      }

      var4 = this.m11 - cX.m11;
      if ((var4 < 0.0 ? -var4 : var4) > double2) {
         return false;
      }

      var4 = this.m21 - cX.m21;
      if ((var4 < 0.0 ? -var4 : var4) > double2) {
         return false;
      }

      var4 = this.m31 - cX.m31;
      if ((var4 < 0.0 ? -var4 : var4) > double2) {
         return false;
      }

      var4 = this.m02 - cX.m02;
      if ((var4 < 0.0 ? -var4 : var4) > double2) {
         return false;
      }

      var4 = this.m12 - cX.m12;
      if ((var4 < 0.0 ? -var4 : var4) > double2) {
         return false;
      }

      var4 = this.m22 - cX.m22;
      if ((var4 < 0.0 ? -var4 : var4) > double2) {
         return false;
      }

      var4 = this.m32 - cX.m32;
      if ((var4 < 0.0 ? -var4 : var4) > double2) {
         return false;
      }

      var4 = this.m03 - cX.m03;
      if ((var4 < 0.0 ? -var4 : var4) > double2) {
         return false;
      }

      var4 = this.m13 - cX.m13;
      if ((var4 < 0.0 ? -var4 : var4) > double2) {
         return false;
      }

      var4 = this.m23 - cX.m23;
      if ((var4 < 0.0 ? -var4 : var4) > double2) {
         return false;
      }

      var4 = this.m33 - cX.m33;
      return !((var4 < 0.0 ? -var4 : var4) > double2);
   }

   public final void m_do(Matrix3d cV) {
      double[] var2 = new double[9];
      double[] var3 = new double[3];
      this.get(var3, var2);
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
}
