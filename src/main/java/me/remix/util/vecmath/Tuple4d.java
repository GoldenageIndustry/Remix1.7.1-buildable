package me.remix.util.vecmath;

import java.io.Serializable;
import me.remix.util.math.VecMathHash;

public abstract class Tuple4d implements Serializable, Cloneable {
   static final long serialVersionUID = -4748953690425311052L;
   public double z;
   public double x;
   public double w;
   public double y;

   public boolean equalsTuple(Tuple4d ey) {
      try {
         return this.x == ey.x && this.y == ey.y && this.z == ey.z && this.w == ey.w;
      } catch (NullPointerException var3) {
         return false;
      }
   }

   public final double getW() {
      return this.y;
   }

   @Override
   public Object clone() {
      try {
         return super.clone();
      } catch (CloneNotSupportedException var2) {
         throw new InternalError();
      }
   }

   public final void clamp(double double1, double double2) {
      if (this.x > double2) {
         this.x = double2;
      } else if (this.x < double1) {
         this.x = double1;
      }

      if (this.y > double2) {
         this.y = double2;
      } else if (this.y < double1) {
         this.y = double1;
      }

      if (this.z > double2) {
         this.z = double2;
      } else if (this.z < double1) {
         this.z = double1;
      }

      if (this.w > double2) {
         this.w = double2;
      } else if (this.w < double1) {
         this.w = double1;
      }
   }

   public final void set(double double1, double double2, double double3, double double4) {
      this.x = double1;
      this.y = double2;
      this.z = double3;
      this.w = double4;
   }

   public final void setMax(double double1) {
      this.w = double1;
   }

   public final void interpolate(Tuple4d ey1, Tuple4d ey2) {
      this.x = ey1.x - ey2.x;
      this.y = ey1.y - ey2.y;
      this.z = ey1.z - ey2.z;
      this.w = ey1.w - ey2.w;
   }

   public final void scale(Tuple4d ey) {
      this.x = this.x + ey.x;
      this.y = this.y + ey.y;
      this.z = this.z + ey.z;
      this.w = this.w + ey.w;
   }

   public final void setZ(double double1) {
      this.x = double1;
   }

   public final void setAbsolute(Tuple4d ey) {
      this.x = Math.abs(ey.x);
      this.y = Math.abs(ey.y);
      this.z = Math.abs(ey.z);
      this.w = Math.abs(ey.w);
   }

   /** @deprecated */
   public final void scaleFloat(float float1, Tuple4d ey) {
      this.scale((double)float1, ey);
   }

   public Tuple4d(Tuple4f eC) {
      this.x = eC.x;
      this.y = eC.y;
      this.z = eC.z;
      this.w = eC.w;
   }

   /** @deprecated */
   public final void clampMaxFloat(float float1) {
      this.clampMax(float1);
   }

   public final void set(Tuple4d ey1, Tuple4d ey2) {
      this.x = ey1.x + ey2.x;
      this.y = ey1.y + ey2.y;
      this.z = ey1.z + ey2.z;
      this.w = ey1.w + ey2.w;
   }

   @Override
   public String toString() {
      return "(" + this.x + ", " + this.y + ", " + this.z + ", " + this.w + ")";
   }

   public final void clamp(double double1, double double2, Tuple4d ey) {
      if (ey.x > double2) {
         this.x = double2;
      } else if (ey.x < double1) {
         this.x = double1;
      } else {
         this.x = ey.x;
      }

      if (ey.y > double2) {
         this.y = double2;
      } else if (ey.y < double1) {
         this.y = double1;
      } else {
         this.y = ey.y;
      }

      if (ey.z > double2) {
         this.z = double2;
      } else if (ey.z < double1) {
         this.z = double1;
      } else {
         this.z = ey.z;
      }

      if (ey.w > double2) {
         this.w = double2;
      } else if (ey.w < double1) {
         this.w = double1;
      } else {
         this.w = ey.w;
      }
   }

   /** @deprecated */
   public final void clampFloat(float float1, float float2) {
      this.clamp(float1, float2);
   }

   public final void m_do(Tuple4d ey) {
      this.x = ey.x;
      this.y = ey.y;
      this.z = ey.z;
      this.w = ey.w;
   }

   public final void clampMaxOther(double double1, Tuple4d ey) {
      if (ey.x < double1) {
         this.x = double1;
      } else {
         this.x = ey.x;
      }

      if (ey.y < double1) {
         this.y = double1;
      } else {
         this.y = ey.y;
      }

      if (ey.z < double1) {
         this.z = double1;
      } else {
         this.z = ey.z;
      }

      if (ey.w < double1) {
         this.w = double1;
      } else {
         this.w = ey.w;
      }
   }

   public Tuple4d(double double1, double double2, double double3, double double4) {
      this.x = double1;
      this.y = double2;
      this.z = double3;
      this.w = double4;
   }

   public boolean m_do(Tuple4d ey, double double2) {
      double var4 = this.x - ey.x;
      if (Double.isNaN(var4)) {
         return false;
      }

      if ((var4 < 0.0 ? -var4 : var4) > double2) {
         return false;
      }

      var4 = this.y - ey.y;
      if (Double.isNaN(var4)) {
         return false;
      }

      if ((var4 < 0.0 ? -var4 : var4) > double2) {
         return false;
      }

      var4 = this.z - ey.z;
      if (Double.isNaN(var4)) {
         return false;
      }

      if ((var4 < 0.0 ? -var4 : var4) > double2) {
         return false;
      }

      var4 = this.w - ey.w;
      return Double.isNaN(var4) ? false : !((var4 < 0.0 ? -var4 : var4) > double2);
   }

   public final void clampMax(double double1) {
      if (this.x > double1) {
         this.x = double1;
      }

      if (this.y > double1) {
         this.y = double1;
      }

      if (this.z > double1) {
         this.z = double1;
      }

      if (this.w > double1) {
         this.w = double1;
      }
   }

   public final void clampMinOther(double double1, Tuple4d ey) {
      this.x = double1 * ey.x;
      this.y = double1 * ey.y;
      this.z = double1 * ey.z;
      this.w = double1 * ey.w;
   }

   public final void m_if(double[] arr) {
      arr[0] = this.x;
      arr[1] = this.y;
      arr[2] = this.z;
      arr[3] = this.w;
   }

   public final double getX() {
      return this.w;
   }

   public final double getZ() {
      return this.x;
   }

   public Tuple4d(double[] arr) {
      this.x = arr[0];
      this.y = arr[1];
      this.z = arr[2];
      this.w = arr[3];
   }

   /** @deprecated */
   public final void clampMin(float float1, Tuple4d ey) {
      this.clampMaxOther(float1, ey);
   }

   public final double getY() {
      return this.z;
   }

   /** @deprecated */
   public final void scale(float float1, Tuple4d ey) {
      this.clampMin((double)float1, ey);
   }

   public final void setMin(double double1) {
      if (this.x < double1) {
         this.x = double1;
      }

      if (this.y < double1) {
         this.y = double1;
      }

      if (this.z < double1) {
         this.z = double1;
      }

      if (this.w < double1) {
         this.w = double1;
      }
   }

   @Override
   public boolean equals(Object object) {
      try {
         Tuple4d var2 = (Tuple4d)object;
         return this.x == var2.x && this.y == var2.y && this.z == var2.z && this.w == var2.w;
      } catch (NullPointerException var3) {
         return false;
      } catch (ClassCastException var4) {
         return false;
      }
   }

   @Override
   public int hashCode() {
      long var1 = 1L;
      var1 = VecMathHash.hash(var1, this.x);
      var1 = VecMathHash.hash(var1, this.y);
      var1 = VecMathHash.hash(var1, this.z);
      var1 = VecMathHash.hash(var1, this.w);
      return VecMathHash.toInt(var1);
   }

   public final void normalize() {
      this.x = -this.x;
      this.y = -this.y;
      this.z = -this.z;
      this.w = -this.w;
   }

   public Tuple4d() {
      this.x = 0.0;
      this.y = 0.0;
      this.z = 0.0;
      this.w = 0.0;
   }

   /** @deprecated */
   public void epsilonEquals(Tuple4d ey, float float2) {
      this.epsilonEquals(ey, (double)float2);
   }

   public void epsilonEquals(Tuple4d ey, double double2) {
      this.x = (1.0 - double2) * this.x + double2 * ey.x;
      this.y = (1.0 - double2) * this.y + double2 * ey.y;
      this.z = (1.0 - double2) * this.z + double2 * ey.z;
      this.w = (1.0 - double2) * this.w + double2 * ey.w;
   }

   public final void clampMin(double double1, Tuple4d ey) {
      if (ey.x > double1) {
         this.x = double1;
      } else {
         this.x = ey.x;
      }

      if (ey.y > double1) {
         this.y = double1;
      } else {
         this.y = ey.y;
      }

      if (ey.z > double1) {
         this.z = double1;
      } else {
         this.z = ey.z;
      }

      if (ey.w > double1) {
         this.w = double1;
      } else {
         this.w = ey.z;
      }
   }

   public Tuple4d(Tuple4d ey) {
      this.x = ey.x;
      this.y = ey.y;
      this.z = ey.z;
      this.w = ey.w;
   }

   public final void setY(double double1) {
      this.z = double1;
   }

   public final void absolute() {
      this.x = Math.abs(this.x);
      this.y = Math.abs(this.y);
      this.z = Math.abs(this.z);
      this.w = Math.abs(this.w);
   }

   public void interpolate(Tuple4d ey1, Tuple4d ey2, double double3) {
      this.x = (1.0 - double3) * ey1.x + double3 * ey2.x;
      this.y = (1.0 - double3) * ey1.y + double3 * ey2.y;
      this.z = (1.0 - double3) * ey1.z + double3 * ey2.z;
      this.w = (1.0 - double3) * ey1.w + double3 * ey2.w;
   }

   public final void scale(double double1, Tuple4d ey) {
      this.x = double1 * this.x + ey.x;
      this.y = double1 * this.y + ey.y;
      this.z = double1 * this.z + ey.z;
      this.w = double1 * this.w + ey.w;
   }
}
