package me.remix.util.vecmath;

import java.io.Serializable;

public class Quat4d extends Tuple4d implements Serializable {
   static final double EPSILON = 1.0E-30;
   static final long serialVersionUID = 7577479888820201099L;
   static final double HALF_PI = 1.57079632679;
   static final double DOT_EPSILON = 1.0E-12;

   public final void m_int(Quat4d eA) {
      Tuple3f.getAxisNames();
      double var3 = eA.x * eA.x + eA.y * eA.y + eA.z * eA.z + eA.w * eA.w;
      if (var3 > 0.0) {
         var3 = 1.0 / Math.sqrt(var3);
         this.x = var3 * eA.x;
         this.y = var3 * eA.y;
         this.z = var3 * eA.z;
         this.w = var3 * eA.w;
      } else {
         this.x = 0.0;
         this.y = 0.0;
         this.z = 0.0;
         this.w = 0.0;
      }
   }

   public final void conjugate() {
      this.x = -this.x;
      this.y = -this.y;
      this.z = -this.z;
   }

   public Quat4d(double double1, double double2, double double3, double double4) {
      double var9 = 1.0 / Math.sqrt(double1 * double1 + double2 * double2 + double3 * double3 + double4 * double4);
      this.x = double1 * var9;
      this.y = double2 * var9;
      this.z = double3 * var9;
      this.w = double4 * var9;
   }

   public Quat4d(double[] arr) {
      double var2 = 1.0 / Math.sqrt(arr[0] * arr[0] + arr[1] * arr[1] + arr[2] * arr[2] + arr[3] * arr[3]);
      this.x = arr[0] * var2;
      this.y = arr[1] * var2;
      this.z = arr[2] * var2;
      this.w = arr[3] * var2;
   }

   public final void invert() {
      double var1 = 1.0 / (this.w * this.w + this.x * this.x + this.y * this.y + this.z * this.z);
      this.w *= var1;
      this.x *= -var1;
      this.y *= -var1;
      this.z *= -var1;
   }

   public final void normalize(Quat4d eA) {
      this.x = -eA.x;
      this.y = -eA.y;
      this.z = -eA.z;
      this.w = eA.w;
   }

   public final void interpolate(Quat4d eA, double double2) {
      Tuple3f.getAxisNames();
      double var5 = this.x * eA.x + this.y * eA.y + this.z * eA.z + this.w * eA.w;
      if (var5 < 0.0) {
         eA.x = -eA.x;
         eA.y = -eA.y;
         eA.z = -eA.z;
         eA.w = -eA.w;
         var5 = -var5;
      }

      double var7;
      double var9;
      if (1.0 - var5 > 1.0E-12) {
         double var11 = Math.acos(var5);
         double var13 = Math.sin(var11);
         var7 = Math.sin((1.0 - double2) * var11) / var13;
         var9 = Math.sin(double2 * var11) / var13;
      } else {
         var7 = 1.0 - double2;
         var9 = double2;
      }

      this.w = var7 * this.w + var9 * eA.w;
      this.x = var7 * this.x + var9 * eA.x;
      this.y = var7 * this.y + var9 * eA.y;
      this.z = var7 * this.z + var9 * eA.z;
   }

   public final void setFromAxisAngle4d(AxisAngle4d cR) {
      Tuple3f.getAxisNames();
      double var5 = Math.sqrt(cR.x * cR.x + cR.y * cR.y + cR.z * cR.z);
      if (var5 < 1.0E-12) {
         this.w = 0.0;
         this.x = 0.0;
         this.y = 0.0;
         this.z = 0.0;
      } else {
         var5 = 1.0 / var5;
         double var3 = Math.sin(cR.angle / 2.0);
         this.w = Math.cos(cR.angle / 2.0);
         this.x = cR.x * var5 * var3;
         this.y = cR.y * var5 * var3;
         this.z = cR.z * var5 * var3;
      }
   }

   public final void cQ() {
      Tuple3f.getAxisNames();
      double var2 = this.x * this.x + this.y * this.y + this.z * this.z + this.w * this.w;
      if (var2 > 0.0) {
         var2 = 1.0 / Math.sqrt(var2);
         this.x *= var2;
         this.y *= var2;
         this.z *= var2;
         this.w *= var2;
      } else {
         this.x = 0.0;
         this.y = 0.0;
         this.z = 0.0;
         this.w = 0.0;
      }
   }

   public final void mul(Quat4d eA1, Quat4d eA2) {
      if (this != eA1 && this != eA2) {
         this.w = eA1.w * eA2.w - eA1.x * eA2.x - eA1.y * eA2.y - eA1.z * eA2.z;
         this.x = eA1.w * eA2.x + eA2.w * eA1.x + eA1.y * eA2.z - eA1.z * eA2.y;
         this.y = eA1.w * eA2.y + eA2.w * eA1.y - eA1.x * eA2.z + eA1.z * eA2.x;
         this.z = eA1.w * eA2.z + eA2.w * eA1.z + eA1.x * eA2.y - eA1.y * eA2.x;
      } else {
         double var8 = eA1.w * eA2.w - eA1.x * eA2.x - eA1.y * eA2.y - eA1.z * eA2.z;
         double var4 = eA1.w * eA2.x + eA2.w * eA1.x + eA1.y * eA2.z - eA1.z * eA2.y;
         double var6 = eA1.w * eA2.y + eA2.w * eA1.y - eA1.x * eA2.z + eA1.z * eA2.x;
         this.z = eA1.w * eA2.z + eA2.w * eA1.z + eA1.x * eA2.y - eA1.y * eA2.x;
         this.w = var8;
         this.x = var4;
         this.y = var6;
      }
   }

   public final void setFromMatrix3d(Matrix3d cV) {
      double var2 = 0.25 * (cV.m00 + cV.m11 + cV.m22 + 1.0);
      if (var2 >= 0.0) {
         if (var2 >= 1.0E-30) {
            this.w = Math.sqrt(var2);
            var2 = 0.25 / this.w;
            this.x = (cV.m20 - cV.m12) * var2;
            this.y = (cV.m02 - cV.m20_old) * var2;
            this.z = (cV.m10 - cV.m01) * var2;
         } else {
            this.w = 0.0;
            var2 = -0.5 * (cV.m11 + cV.m22);
            if (var2 >= 0.0) {
               if (var2 >= 1.0E-30) {
                  this.x = Math.sqrt(var2);
                  var2 = 0.5 / this.x;
                  this.y = cV.m10 * var2;
                  this.z = cV.m20_old * var2;
               } else {
                  this.x = 0.0;
                  var2 = 0.5 * (1.0 - cV.m22);
                  if (var2 >= 1.0E-30) {
                     this.y = Math.sqrt(var2);
                     this.z = cV.m20 / (2.0 * this.y);
                  } else {
                     this.y = 0.0;
                     this.z = 1.0;
                  }
               }
            } else {
               this.x = 0.0;
               this.y = 0.0;
               this.z = 1.0;
            }
         }
      } else {
         this.w = 0.0;
         this.x = 0.0;
         this.y = 0.0;
         this.z = 1.0;
      }
   }

   public final void mulInverse(Quat4d eA) {
      Quat4d var2 = new Quat4d(eA);
      var2.invert();
      this.set(var2);
   }

   public final void setIdentity(Quat4d eA) {
      double var2 = 1.0 / (eA.w * eA.w + eA.x * eA.x + eA.y * eA.y + eA.z * eA.z);
      this.w = var2 * eA.w;
      this.x = -var2 * eA.x;
      this.y = -var2 * eA.y;
      this.z = -var2 * eA.z;
   }

   public final void set(Quat4d eA) {
      double var6 = this.w * eA.w - this.x * eA.x - this.y * eA.y - this.z * eA.z;
      double var2 = this.w * eA.x + eA.w * this.x + this.y * eA.z - this.z * eA.y;
      double var4 = this.w * eA.y + eA.w * this.y - this.x * eA.z + this.z * eA.x;
      this.z = this.w * eA.z + eA.w * this.z + this.x * eA.y - this.y * eA.x;
      this.w = var6;
      this.x = var2;
      this.y = var4;
   }

   public Quat4d(Quat4d eA) {
      super(eA);
   }

   public final void mulInverse(Quat4d eA1, Quat4d eA2) {
      Quat4d var3 = new Quat4d(eA2);
      var3.invert();
      this.mul(eA1, var3);
   }

   public Quat4d(Tuple4d ey) {
      double var2 = 1.0 / Math.sqrt(ey.x * ey.x + ey.y * ey.y + ey.z * ey.z + ey.w * ey.w);
      this.x = ey.x * var2;
      this.y = ey.y * var2;
      this.z = ey.z * var2;
      this.w = ey.w * var2;
   }

   public final void interpolate(Quat4d eA1, Quat4d eA2, double double3) {
      Tuple3f.getAxisNames();
      double var6 = eA2.x * eA1.x + eA2.y * eA1.y + eA2.z * eA1.z + eA2.w * eA1.w;
      if (var6 < 0.0) {
         eA1.x = -eA1.x;
         eA1.y = -eA1.y;
         eA1.z = -eA1.z;
         eA1.w = -eA1.w;
         var6 = -var6;
      }

      double var8;
      double var10;
      if (1.0 - var6 > 1.0E-12) {
         double var12 = Math.acos(var6);
         double var14 = Math.sin(var12);
         var8 = Math.sin((1.0 - double3) * var12) / var14;
         var10 = Math.sin(double3 * var12) / var14;
      } else {
         var8 = 1.0 - double3;
         var10 = double3;
      }

      this.w = var8 * eA1.w + var10 * eA2.w;
      this.x = var8 * eA1.x + var10 * eA2.x;
      this.y = var8 * eA1.y + var10 * eA2.y;
      this.z = var8 * eA1.z + var10 * eA2.z;
   }

   public final void setFromMatrix3f(Matrix3f cW) {
      double var2 = 0.25 * (cW.m00 + cW.m11 + cW.m22 + 1.0);
      if (var2 >= 0.0) {
         if (var2 >= 1.0E-30) {
            this.w = Math.sqrt(var2);
            var2 = 0.25 / this.w;
            this.x = (cW.m21 - cW.m12) * var2;
            this.y = (cW.m02 - cW.m20) * var2;
            this.z = (cW.m10 - cW.m01) * var2;
         } else {
            this.w = 0.0;
            var2 = -0.5 * (cW.m11 + cW.m22);
            if (var2 >= 0.0) {
               if (var2 >= 1.0E-30) {
                  this.x = Math.sqrt(var2);
                  var2 = 0.5 / this.x;
                  this.y = cW.m10 * var2;
                  this.z = cW.m20 * var2;
               } else {
                  this.x = 0.0;
                  var2 = 0.5 * (1.0 - cW.m22);
                  if (var2 >= 1.0E-30) {
                     this.y = Math.sqrt(var2);
                     this.z = cW.m21 / (2.0 * this.y);
                  }

                  this.y = 0.0;
                  this.z = 1.0;
               }
            } else {
               this.x = 0.0;
               this.y = 0.0;
               this.z = 1.0;
            }
         }
      } else {
         this.w = 0.0;
         this.x = 0.0;
         this.y = 0.0;
         this.z = 1.0;
      }
   }

   public final void setFromMatrix4f(Matrix4f cY) {
      double var2 = 0.25 * (cY.m00 + cY.m11 + cY.m22 + cY.m33);
      if (var2 >= 0.0) {
         if (var2 >= 1.0E-30) {
            this.w = Math.sqrt(var2);
            var2 = 0.25 / this.w;
            this.x = (cY.m21 - cY.m12) * var2;
            this.y = (cY.m02 - cY.m20) * var2;
            this.z = (cY.m10 - cY.m01) * var2;
         } else {
            this.w = 0.0;
            var2 = -0.5 * (cY.m11 + cY.m22);
            if (var2 >= 0.0) {
               if (var2 >= 1.0E-30) {
                  this.x = Math.sqrt(var2);
                  var2 = 1.0 / (2.0 * this.x);
                  this.y = cY.m10 * var2;
                  this.z = cY.m20 * var2;
               } else {
                  this.x = 0.0;
                  var2 = 0.5 * (1.0 - cY.m22);
                  if (var2 >= 1.0E-30) {
                     this.y = Math.sqrt(var2);
                     this.z = cY.m21 / (2.0 * this.y);
                  } else {
                     this.y = 0.0;
                     this.z = 1.0;
                  }
               }
            } else {
               this.x = 0.0;
               this.y = 0.0;
               this.z = 1.0;
            }
         }
      } else {
         this.w = 0.0;
         this.x = 0.0;
         this.y = 0.0;
         this.z = 1.0;
      }
   }

   public Quat4d(Tuple4f eC) {
      double var2 = 1.0 / Math.sqrt(eC.x * eC.x + eC.y * eC.y + eC.z * eC.z + eC.w * eC.w);
      this.x = eC.x * var2;
      this.y = eC.y * var2;
      this.z = eC.z * var2;
      this.w = eC.w * var2;
   }

   public Quat4d() {
   }

   public final void setFromAxisAngle4f(AxisAngle4f cS) {
      Tuple3f.getAxisNames();
      double var5 = Math.sqrt(cS.x * cS.x + cS.y * cS.y + cS.z * cS.z);
      if (var5 < 1.0E-12) {
         this.w = 0.0;
         this.x = 0.0;
         this.y = 0.0;
         this.z = 0.0;
      } else {
         double var3 = Math.sin(cS.angle / 2.0);
         var5 = 1.0 / var5;
         this.w = Math.cos(cS.angle / 2.0);
         this.x = cS.x * var5 * var3;
         this.y = cS.y * var5 * var3;
         this.z = cS.z * var5 * var3;
      }
   }

   public final void setFromMatrix4d(Matrix4d cX) {
      double var2 = 0.25 * (cX.m00 + cX.m11 + cX.m22 + cX.m33);
      if (var2 >= 0.0) {
         if (var2 >= 1.0E-30) {
            this.w = Math.sqrt(var2);
            var2 = 0.25 / this.w;
            this.x = (cX.m12 - cX.m21) * var2;
            this.y = (cX.m20 - cX.m02) * var2;
            this.z = (cX.m01 - cX.m10) * var2;
         } else {
            this.w = 0.0;
            var2 = -0.5 * (cX.m11 + cX.m22);
            if (var2 >= 0.0) {
               if (var2 >= 1.0E-30) {
                  this.x = Math.sqrt(var2);
                  var2 = 0.5 / this.x;
                  this.y = cX.m01 * var2;
                  this.z = cX.m02 * var2;
               } else {
                  this.x = 0.0;
                  var2 = 0.5 * (1.0 - cX.m22);
                  if (var2 >= 1.0E-30) {
                     this.y = Math.sqrt(var2);
                     this.z = cX.m12 / (2.0 * this.y);
                  } else {
                     this.y = 0.0;
                     this.z = 1.0;
                  }
               }
            } else {
               this.x = 0.0;
               this.y = 0.0;
               this.z = 1.0;
            }
         }
      } else {
         this.w = 0.0;
         this.x = 0.0;
         this.y = 0.0;
         this.z = 1.0;
      }
   }

   public Quat4d(Quat4f eF) {
      super(eF);
   }
}
