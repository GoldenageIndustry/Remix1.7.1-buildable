package me.remix.util.vecmath;

import java.io.Serializable;
import me.remix.util.math.VecMathHash;
import me.remix.util.math.vec.Vector3f;

public class AxisAngle4f implements Serializable, Cloneable {
   public float z;
   static final long serialVersionUID = -163246355858070601L;
   public float angle;
   public float y;
   public float x;
   static final double ZERO_EPSILON = 1.0E-6;

   public final void setFromQuat4d(AxisAngle4d cR) {
      this.x = (float)cR.x;
      this.y = (float)cR.y;
      this.z = (float)cR.z;
      this.angle = (float)cR.angle;
   }

   public AxisAngle4f(AxisAngle4d cR) {
      this.x = (float)cR.x;
      this.y = (float)cR.y;
      this.z = (float)cR.z;
      this.angle = (float)cR.angle;
   }

   @Override
   public String toString() {
      return "(" + this.x + ", " + this.y + ", " + this.z + ", " + this.angle + ")";
   }

   public final void setFromAxisAngle4f(Quat4f eF) {
      Tuple3f.getAxisNames();
      double var3 = eF.x * eF.x + eF.y * eF.y + eF.z * eF.z;
      if (var3 > 1.0E-6) {
         var3 = Math.sqrt(var3);
         double var5 = 1.0 / var3;
         this.x = (float)(eF.x * var5);
         this.y = (float)(eF.y * var5);
         this.z = (float)(eF.z * var5);
         this.angle = (float)(2.0 * Math.atan2(var3, eF.w));
      } else {
         this.x = 0.0F;
         this.y = 1.0F;
         this.z = 0.0F;
         this.angle = 0.0F;
      }
   }

   public final void setFromMatrix3f(Matrix3f cW) {
      Tuple3f.getAxisNames();
      this.x = cW.m21 - cW.m12;
      this.y = cW.m02 - cW.m20;
      this.z = cW.m10 - cW.m01;
      double var3 = this.x * this.x + this.y * this.y + this.z * this.z;
      if (var3 > 1.0E-6) {
         var3 = Math.sqrt(var3);
         double var5 = 0.5 * var3;
         double var7 = 0.5 * (cW.m00 + cW.m11 + cW.m22 - 1.0);
         this.angle = (float)Math.atan2(var5, var7);
         double var9 = 1.0 / var3;
         this.x = (float)(this.x * var9);
         this.y = (float)(this.y * var9);
         this.z = (float)(this.z * var9);
      } else {
         this.x = 0.0F;
         this.y = 1.0F;
         this.z = 0.0F;
         this.angle = 0.0F;
      }
   }

   public final void setFromVector3f(Vector3f et, float float2) {
      this.x = et.x;
      this.y = et.y;
      this.z = et.z;
      this.angle = float2;
   }

   public boolean epsilonEquals(AxisAngle4f cS, float float2) {
      float var3 = this.x - cS.x;
      if ((var3 < 0.0F ? -var3 : var3) > float2) {
         return false;
      }

      var3 = this.y - cS.y;
      if ((var3 < 0.0F ? -var3 : var3) > float2) {
         return false;
      }

      var3 = this.z - cS.z;
      if ((var3 < 0.0F ? -var3 : var3) > float2) {
         return false;
      }

      var3 = this.angle - cS.angle;
      return !((var3 < 0.0F ? -var3 : var3) > float2);
   }

   public final void setZ(float float1) {
      this.angle = float1;
   }

   @Override
   public Object clone() {
      try {
         return super.clone();
      } catch (CloneNotSupportedException var2) {
         throw new InternalError();
      }
   }

   public AxisAngle4f(float float1, float float2, float float3, float float4) {
      this.x = float1;
      this.y = float2;
      this.z = float3;
      this.angle = float4;
   }

   public AxisAngle4f(float[] arr) {
      this.x = arr[0];
      this.y = arr[1];
      this.z = arr[2];
      this.angle = arr[3];
   }

   public final void setX(float float1) {
      this.y = float1;
   }

   public final void set(float[] arr) {
      arr[0] = this.x;
      arr[1] = this.y;
      arr[2] = this.z;
      arr[3] = this.angle;
   }

   public final void set(float float1, float float2, float float3, float float4) {
      this.x = float1;
      this.y = float2;
      this.z = float3;
      this.angle = float4;
   }

   public final void setFromMatrix3d(Matrix3d cV) {
      Tuple3f.getAxisNames();
      this.x = (float)(cV.m20 - cV.m12);
      this.y = (float)(cV.m02 - cV.m20_old);
      this.z = (float)(cV.m10 - cV.m01);
      double var3 = this.x * this.x + this.y * this.y + this.z * this.z;
      if (var3 > 1.0E-6) {
         var3 = Math.sqrt(var3);
         double var5 = 0.5 * var3;
         double var7 = 0.5 * (cV.m00 + cV.m11 + cV.m22 - 1.0);
         this.angle = (float)Math.atan2(var5, var7);
         double var9 = 1.0 / var3;
         this.x = (float)(this.x * var9);
         this.y = (float)(this.y * var9);
         this.z = (float)(this.z * var9);
      } else {
         this.x = 0.0F;
         this.y = 1.0F;
         this.z = 0.0F;
         this.angle = 0.0F;
      }
   }

   public final void setFromMatrix4d(Matrix4d cX) {
      Matrix3d var3 = new Matrix3d();
      var3.m00 = cX.m00;
      var3.m01 = cX.m01;
      var3.m02 = cX.m02;
      var3.m10 = cX.m10;
      var3.m11 = cX.m11;
      var3.m12 = cX.m12;
      var3.m20 = cX.m20;
      var3.m22 = cX.m22;
      this.x = (float)(var3.m20 - var3.m12);
      this.y = (float)(var3.m02 - var3.m20_old);
      Tuple3f.getAxisNames();
      this.z = (float)(var3.m10 - var3.m01);
      double var4 = this.x * this.x + this.y * this.y + this.z * this.z;
      if (var4 > 1.0E-6) {
         var4 = Math.sqrt(var4);
         double var6 = 0.5 * var4;
         double var8 = 0.5 * (var3.m00 + var3.m11 + var3.m22 - 1.0);
         this.angle = (float)Math.atan2(var6, var8);
         double var10 = 1.0 / var4;
         this.x = (float)(this.x * var10);
         this.y = (float)(this.y * var10);
         this.z = (float)(this.z * var10);
      } else {
         this.x = 0.0F;
         this.y = 1.0F;
         this.z = 0.0F;
         this.angle = 0.0F;
      }
   }

   public AxisAngle4f(AxisAngle4f cS) {
      this.x = cS.x;
      this.y = cS.y;
      this.z = cS.z;
      this.angle = cS.angle;
   }

   public final float getY() {
      return this.angle;
   }

   public final float getAngle() {
      return this.x;
   }

   public AxisAngle4f() {
      this.x = 0.0F;
      this.y = 0.0F;
      this.z = 1.0F;
      this.angle = 0.0F;
   }

   @Override
   public int hashCode() {
      long var1 = 1L;
      var1 = VecMathHash.hash(var1, this.x);
      var1 = VecMathHash.hash(var1, this.y);
      var1 = VecMathHash.hash(var1, this.z);
      var1 = VecMathHash.hash(var1, this.angle);
      return VecMathHash.toInt(var1);
   }

   public boolean equals(AxisAngle4f cS) {
      try {
         return this.x == cS.x && this.y == cS.y && this.z == cS.z && this.angle == cS.angle;
      } catch (NullPointerException var3) {
         return false;
      }
   }

   public final void setFromQuat4f(AxisAngle4f cS) {
      this.x = cS.x;
      this.y = cS.y;
      this.z = cS.z;
      this.angle = cS.angle;
   }

   @Override
   public boolean equals(Object object) {
      try {
         AxisAngle4f var2 = (AxisAngle4f)object;
         return this.x == var2.x && this.y == var2.y && this.z == var2.z && this.angle == var2.angle;
      } catch (NullPointerException var3) {
         return false;
      } catch (ClassCastException var4) {
         return false;
      }
   }

   public final float getZ() {
      return this.y;
   }

   public final void setFromAxisAngle4d(Quat4d eA) {
      Tuple3f.getAxisNames();
      double var3 = eA.x * eA.x + eA.y * eA.y + eA.z * eA.z;
      if (var3 > 1.0E-6) {
         var3 = Math.sqrt(var3);
         double var5 = 1.0 / var3;
         this.x = (float)(eA.x * var5);
         this.y = (float)(eA.y * var5);
         this.z = (float)(eA.z * var5);
         this.angle = (float)(2.0 * Math.atan2(var3, eA.w));
      } else {
         this.x = 0.0F;
         this.y = 1.0F;
         this.z = 0.0F;
         this.angle = 0.0F;
      }
   }

   public final void setFromArray(float[] arr) {
      this.x = arr[0];
      this.y = arr[1];
      this.z = arr[2];
      this.angle = arr[3];
   }

   public final void setAngle(float float1) {
      this.x = float1;
   }

   public final float getX() {
      return this.z;
   }

   public final void setY(float float1) {
      this.z = float1;
   }

   public AxisAngle4f(Vector3f et, float float2) {
      this.x = et.x;
      this.y = et.y;
      this.z = et.z;
      this.angle = float2;
   }

   public final void setFromMatrix4f(Matrix4f cY) {
      Matrix3f var3 = new Matrix3f();
      Tuple3f.getAxisNames();
      cY.getRotation(var3);
      this.x = var3.m21 - var3.m12;
      this.y = var3.m02 - var3.m20;
      this.z = var3.m10 - var3.m01;
      double var4 = this.x * this.x + this.y * this.y + this.z * this.z;
      if (var4 > 1.0E-6) {
         var4 = Math.sqrt(var4);
         double var6 = 0.5 * var4;
         double var8 = 0.5 * (var3.m00 + var3.m11 + var3.m22 - 1.0);
         this.angle = (float)Math.atan2(var6, var8);
         double var10 = 1.0 / var4;
         this.x = (float)(this.x * var10);
         this.y = (float)(this.y * var10);
         this.z = (float)(this.z * var10);
      } else {
         this.x = 0.0F;
         this.y = 1.0F;
         this.z = 0.0F;
         this.angle = 0.0F;
      }
   }
}
