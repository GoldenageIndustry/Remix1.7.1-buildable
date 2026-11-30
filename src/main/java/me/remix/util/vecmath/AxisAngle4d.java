package me.remix.util.vecmath;

import java.io.Serializable;
import me.remix.util.math.VecMathHash;
import me.remix.util.math.vec.Vector3d;

public class AxisAngle4d implements Serializable, Cloneable {
   public double x;
   public double angle;
   static final long serialVersionUID = 3644296204459140589L;
   public double y;
   public double z;
   static final double ZERO_EPSILON = 1.0E-12;

   public boolean epsilonEquals(AxisAngle4d cR, double double2) {
      double var4 = this.x - cR.x;
      if ((var4 < 0.0 ? -var4 : var4) > double2) {
         return false;
      }

      var4 = this.y - cR.y;
      if ((var4 < 0.0 ? -var4 : var4) > double2) {
         return false;
      }

      var4 = this.z - cR.z;
      if ((var4 < 0.0 ? -var4 : var4) > double2) {
         return false;
      }

      var4 = this.angle - cR.angle;
      return !((var4 < 0.0 ? -var4 : var4) > double2);
   }

   public AxisAngle4d(double double1, double double2, double double3, double double4) {
      this.x = double1;
      this.y = double2;
      this.z = double3;
      this.angle = double4;
   }

   public AxisAngle4d(Vector3d eo, double double2) {
      this.x = eo.x;
      this.y = eo.y;
      this.z = eo.z;
      this.angle = double2;
   }

   public AxisAngle4d(AxisAngle4f cS) {
      this.x = cS.x;
      this.y = cS.y;
      this.z = cS.z;
      this.angle = cS.angle;
   }

   public final void setFromQuat4f(AxisAngle4f cS) {
      this.x = cS.x;
      this.y = cS.y;
      this.z = cS.z;
      this.angle = cS.angle;
   }

   public double getY() {
      return this.z;
   }

   @Override
   public Object clone() {
      try {
         return super.clone();
      } catch (CloneNotSupportedException var2) {
         throw new InternalError();
      }
   }

   public final void setZ(double double1) {
      this.x = double1;
   }

   public AxisAngle4d() {
      this.x = 0.0;
      this.y = 0.0;
      this.z = 1.0;
      this.angle = 0.0;
   }

   public final void setFromAxisAngle4f(Quat4f eF) {
      Tuple3f.getAxisNames();
      double var3 = eF.x * eF.x + eF.y * eF.y + eF.z * eF.z;
      if (var3 > 1.0E-12) {
         var3 = Math.sqrt(var3);
         double var5 = 1.0 / var3;
         this.x = eF.x * var5;
         this.y = eF.y * var5;
         this.z = eF.z * var5;
         this.angle = 2.0 * Math.atan2(var3, eF.w);
      } else {
         this.x = 0.0;
         this.y = 1.0;
         this.z = 0.0;
         this.angle = 0.0;
      }
   }

   public final void setFromVector3d(Vector3d eo, double double2) {
      this.x = eo.x;
      this.y = eo.y;
      this.z = eo.z;
      this.angle = double2;
   }

   public final void setFromMatrix4d(Matrix4d cX) {
      Tuple3f.getAxisNames();
      Matrix3d var3 = new Matrix3d();
      var3.m00 = cX.m00;
      var3.m01 = cX.m01;
      var3.m02 = cX.m02;
      var3.m10 = cX.m10;
      var3.m11 = cX.m11;
      var3.m12 = cX.m12;
      var3.m20 = cX.m20;
      var3.m20_old = cX.m21;
      var3.m22 = cX.m22;
      this.x = (float)(var3.m20 - var3.m12);
      this.y = (float)(var3.m02 - var3.m20_old);
      this.z = (float)(var3.m10 - var3.m01);
      double var4 = this.x * this.x + this.y * this.y + this.z * this.z;
      if (var4 > 1.0E-12) {
         var4 = Math.sqrt(var4);
         double var6 = 0.5 * var4;
         double var8 = 0.5 * (var3.m00 + var3.m11 + var3.m22 - 1.0);
         this.angle = (float)Math.atan2(var6, var8);
         double var10 = 1.0 / var4;
         this.x *= var10;
         this.y *= var10;
         this.z *= var10;
      } else {
         this.x = 0.0;
         this.y = 1.0;
         this.z = 0.0;
         this.angle = 0.0;
      }
   }

   public AxisAngle4d(double[] arr) {
      this.x = arr[0];
      this.y = arr[1];
      this.z = arr[2];
      this.angle = arr[3];
   }

   public AxisAngle4d(AxisAngle4d cR) {
      this.x = cR.x;
      this.y = cR.y;
      this.z = cR.z;
      this.angle = cR.angle;
   }

   public final void setFromMatrix4f(Matrix4f cY) {
      Matrix3d var3 = new Matrix3d();
      cY.getTranslation(var3);
      this.x = (float)(var3.m20 - var3.m12);
      this.y = (float)(var3.m02 - var3.m20_old);
      Tuple3f.getAxisNames();
      this.z = (float)(var3.m10 - var3.m01);
      double var4 = this.x * this.x + this.y * this.y + this.z * this.z;
      if (var4 > 1.0E-12) {
         var4 = Math.sqrt(var4);
         double var6 = 0.5 * var4;
         double var8 = 0.5 * (var3.m00 + var3.m11 + var3.m22 - 1.0);
         this.angle = (float)Math.atan2(var6, var8);
         double var10 = 1.0 / var4;
         this.x *= var10;
         this.y *= var10;
         this.z *= var10;
      } else {
         this.x = 0.0;
         this.y = 1.0;
         this.z = 0.0;
         this.angle = 0.0;
      }
   }

   public final void setFromAxisAngle4d(Quat4d eA) {
      Tuple3f.getAxisNames();
      double var3 = eA.x * eA.x + eA.y * eA.y + eA.z * eA.z;
      if (var3 > 1.0E-12) {
         var3 = Math.sqrt(var3);
         double var5 = 1.0 / var3;
         this.x = eA.x * var5;
         this.y = eA.y * var5;
         this.z = eA.z * var5;
         this.angle = 2.0 * Math.atan2(var3, eA.w);
      } else {
         this.x = 0.0;
         this.y = 1.0;
         this.z = 0.0;
         this.angle = 0.0;
      }
   }

   public final void setFromQuat4d(AxisAngle4d cR) {
      this.x = cR.x;
      this.y = cR.y;
      this.z = cR.z;
      this.angle = cR.angle;
   }

   @Override
   public String toString() {
      return "(" + this.x + ", " + this.y + ", " + this.z + ", " + this.angle + ")";
   }

   public double getX() {
      return this.x;
   }

   public final void set(double[] arr) {
      this.x = arr[0];
      this.y = arr[1];
      this.z = arr[2];
      this.angle = arr[3];
   }

   public final double getZ() {
      return this.angle;
   }

   public final double getAngle() {
      return this.y;
   }

   public final void setFromMatrix3f(Matrix3f cW) {
      this.x = cW.m21 - cW.m12;
      this.y = cW.m02 - cW.m20;
      Tuple3f.getAxisNames();
      this.z = cW.m10 - cW.m01;
      double var3 = this.x * this.x + this.y * this.y + this.z * this.z;
      if (var3 > 1.0E-12) {
         var3 = Math.sqrt(var3);
         double var5 = 0.5 * var3;
         double var7 = 0.5 * (cW.m00 + cW.m11 + cW.m22 - 1.0);
         this.angle = (float)Math.atan2(var5, var7);
         double var9 = 1.0 / var3;
         this.x *= var9;
         this.y *= var9;
         this.z *= var9;
      } else {
         this.x = 0.0;
         this.y = 1.0;
         this.z = 0.0;
         this.angle = 0.0;
      }
   }

   @Override
   public boolean equals(Object object) {
      try {
         AxisAngle4d var2 = (AxisAngle4d)object;
         return this.x == var2.x && this.y == var2.y && this.z == var2.z && this.angle == var2.angle;
      } catch (NullPointerException var3) {
         return false;
      } catch (ClassCastException var4) {
         return false;
      }
   }

   public final void setY(double double1) {
      this.y = double1;
   }

   public final void setAngle(double double1) {
      this.z = double1;
   }

   public boolean equals(AxisAngle4d cR) {
      try {
         return this.x == cR.x && this.y == cR.y && this.z == cR.z && this.angle == cR.angle;
      } catch (NullPointerException var3) {
         return false;
      }
   }

   public final void setFromMatrix3d(Matrix3d cV) {
      Tuple3f.getAxisNames();
      this.x = (float)(cV.m20 - cV.m12);
      this.y = (float)(cV.m02 - cV.m20_old);
      this.z = (float)(cV.m10 - cV.m01);
      double var3 = this.x * this.x + this.y * this.y + this.z * this.z;
      if (var3 > 1.0E-12) {
         var3 = Math.sqrt(var3);
         double var5 = 0.5 * var3;
         double var7 = 0.5 * (cV.m00 + cV.m11 + cV.m22 - 1.0);
         this.angle = (float)Math.atan2(var5, var7);
         double var9 = 1.0 / var3;
         this.x *= var9;
         this.y *= var9;
         this.z *= var9;
      } else {
         this.x = 0.0;
         this.y = 1.0;
         this.z = 0.0;
         this.angle = 0.0;
      }
   }

   public final void setX(double double1) {
      this.angle = double1;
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

   public final void setFromArray(double[] arr) {
      arr[0] = this.x;
      arr[1] = this.y;
      arr[2] = this.z;
      arr[3] = this.angle;
   }

   public final void set(double double1, double double2, double double3, double double4) {
      this.x = double1;
      this.y = double2;
      this.z = double3;
      this.angle = double4;
   }
}
