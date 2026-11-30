package me.remix.util.vecmath;

import java.io.Serializable;
import me.remix.util.math.VecMathHash;
import xyz.vladymyr.velix.util.math.Point3d;

public abstract class Tuple3d implements Serializable, Cloneable {
   public double z;
   public double y;
   static final long serialVersionUID = 5542096614926168415L;
   public double x;

   public final void setMaxF(double double1) {
      if (this.x < double1) {
         this.x = double1;
      }

      if (this.y < double1) {
         this.y = double1;
      }

      if (this.z < double1) {
         this.z = double1;
      }
   }

   public final void setMin(double double1) {
      this.x *= double1;
      this.y *= double1;
      this.z *= double1;
   }

   public final void setFromFloatTuple(Tuple3f ep) {
      this.x = ep.x;
      this.y = ep.y;
      this.z = ep.z;
   }

   public final void setClamped(Tuple3d em1, Tuple3d em2) {
      this.x = em1.x + em2.x;
      this.y = em1.y + em2.y;
      this.z = em1.z + em2.z;
   }

   public final void setAbsoluteBetween(Tuple3d em1, Tuple3d em2) {
      this.x = em1.x - em2.x;
      this.y = em1.y - em2.y;
      this.z = em1.z - em2.z;
   }

   @Override
   public boolean equals(Object object) {
      try {
         Tuple3d var2 = (Tuple3d)object;
         return this.x == var2.x && this.y == var2.y && this.z == var2.z;
      } catch (ClassCastException var3) {
         return false;
      } catch (NullPointerException var4) {
         return false;
      }
   }

   public final void clamp(double double1, Tuple3d em2, Tuple3d em3) {
      this.x = double1 * em2.x + em3.x;
      this.y = double1 * em2.y + em3.y;
      this.z = double1 * em2.z + em3.z;
   }

   /** @deprecated */
   public final void clampSelfF(float float1, float float2) {
      this.clampSelf(float1, float2);
   }

   public final void setAbsoluteFromArray(double[] arr) {
      arr[0] = this.x;
      arr[1] = this.y;
      arr[2] = this.z;
   }

   public final void absolute() {
      this.x = Math.abs(this.x);
      this.y = Math.abs(this.y);
      this.z = Math.abs(this.z);
   }

   /** @deprecated */
   public final void setMinF(float float1) {
      this.setMax(float1);
   }

   public final void setFromArray(double[] arr) {
      this.x = arr[0];
      this.y = arr[1];
      this.z = arr[2];
   }

   @Override
   public int hashCode() {
      long var1 = 1L;
      var1 = VecMathHash.hash(var1, this.x);
      var1 = VecMathHash.hash(var1, this.y);
      var1 = VecMathHash.hash(var1, this.z);
      return VecMathHash.toInt(var1);
   }

   public final void normalize() {
      this.x = -this.x;
      this.y = -this.y;
      this.z = -this.z;
   }

   public final double getX() {
      return this.z;
   }

   public boolean epsilonEquals(Tuple3d em, double double2) {
      double var4 = this.x - em.x;
      if (Double.isNaN(var4)) {
         return false;
      }

      if ((var4 < 0.0 ? -var4 : var4) > double2) {
         return false;
      }

      var4 = this.y - em.y;
      if (Double.isNaN(var4)) {
         return false;
      }

      if ((var4 < 0.0 ? -var4 : var4) > double2) {
         return false;
      }

      var4 = this.z - em.z;
      return Double.isNaN(var4) ? false : !((var4 < 0.0 ? -var4 : var4) > double2);
   }

   @Override
   public String toString() {
      return "(" + this.x + ", " + this.y + ", " + this.z + ")";
   }

   public Tuple3d(double[] arr) {
      this.x = arr[0];
      this.y = arr[1];
      this.z = arr[2];
   }

   public final void setAbsolute(Tuple3d em) {
      em.x = this.x;
      em.y = this.y;
      em.z = this.z;
   }

   public final void clampMinF(double double1, Tuple3d em) {
      if (em.x < double1) {
         this.x = double1;
      } else {
         this.x = em.x;
      }

      if (em.y < double1) {
         this.y = double1;
      } else {
         this.y = em.y;
      }

      if (em.z < double1) {
         this.z = double1;
      } else {
         this.z = em.z;
      }
   }

   public boolean equalsTuple(Tuple3d em) {
      try {
         return this.x == em.x && this.y == em.y && this.z == em.z;
      } catch (NullPointerException var3) {
         return false;
      }
   }

   public final void interpolateTo(Tuple3d em) {
      this.x = this.x - em.x;
      this.y = this.y - em.y;
      this.z = this.z - em.z;
   }

   /** @deprecated */
   public final void clampMinFromFloatTuple(double double1, Tuple3f ep) {
      this.clampMax(double1, new Point3d(ep));
   }

   public Tuple3d() {
      this.x = 0.0;
      this.y = 0.0;
      this.z = 0.0;
   }

   public final void clampMaxF(double double1, Tuple3d em) {
      if (em.x > double1) {
         this.x = double1;
      } else {
         this.x = em.x;
      }

      if (em.y > double1) {
         this.y = double1;
      } else {
         this.y = em.y;
      }

      if (em.z > double1) {
         this.z = double1;
      } else {
         this.z = em.z;
      }
   }

   public final void set(double double1, double double2, double double3) {
      this.x = double1;
      this.y = double2;
      this.z = double3;
   }

   public final void clampMax(double double1, Tuple3d em) {
      this.x = double1 * this.x + em.x;
      this.y = double1 * this.y + em.y;
      this.z = double1 * this.z + em.z;
   }

   public final void setLength(double double1) {
      this.x = double1;
   }

   public final void setMax(double double1) {
      if (this.x > double1) {
         this.x = double1;
      }

      if (this.y > double1) {
         this.y = double1;
      }

      if (this.z > double1) {
         this.z = double1;
      }
   }

   public final void setAll(double double1) {
      this.y = double1;
   }

   public Tuple3d(double double1, double double2, double double3) {
      this.x = double1;
      this.y = double2;
      this.z = double3;
   }

   public final void scale(double double1) {
      this.z = double1;
   }

   public Tuple3d(Tuple3f ep) {
      this.x = ep.x;
      this.y = ep.y;
      this.z = ep.z;
   }

   public final void interpolate(double double1, Tuple3d em) {
      this.x = double1 * em.x;
      this.y = double1 * em.y;
      this.z = double1 * em.z;
   }

   public final double lengthSquared() {
      return this.y;
   }

   public final void setAbsoluteOf(Tuple3d em) {
      this.x = Math.abs(em.x);
      this.y = Math.abs(em.y);
      this.z = Math.abs(em.z);
   }

   public Tuple3d(Tuple3d em) {
      this.x = em.x;
      this.y = em.y;
      this.z = em.z;
   }

   @Override
   public Object clone() {
      try {
         return super.clone();
      } catch (CloneNotSupportedException var2) {
         throw new InternalError();
      }
   }

   public final void clampSelf(double double1, double double2) {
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
   }

   public final void setNegated(Tuple3d em) {
      this.x = -em.x;
      this.y = -em.y;
      this.z = -em.z;
   }

   public final void set(Tuple3d em) {
      this.x = this.x + em.x;
      this.y = this.y + em.y;
      this.z = this.z + em.z;
   }

   public final double length() {
      return this.x;
   }

   public final void setFromTuple(Tuple3d em) {
      this.x = em.x;
      this.y = em.y;
      this.z = em.z;
   }

   public final void clampOtherF(double double1, double double2, Tuple3d em) {
      if (em.x > double2) {
         this.x = double2;
      } else if (em.x < double1) {
         this.x = double1;
      } else {
         this.x = em.x;
      }

      if (em.y > double2) {
         this.y = double2;
      } else if (em.y < double1) {
         this.y = double1;
      } else {
         this.y = em.y;
      }

      if (em.z > double2) {
         this.z = double2;
      } else if (em.z < double1) {
         this.z = double1;
      } else {
         this.z = em.z;
      }
   }

   public final void clampBetweenF(Tuple3d em1, Tuple3d em2, double double3) {
      this.x = (1.0 - double3) * em1.x + double3 * em2.x;
      this.y = (1.0 - double3) * em1.y + double3 * em2.y;
      this.z = (1.0 - double3) * em1.z + double3 * em2.z;
   }

   public final void clampMinOtherF(Tuple3d em, double double2) {
      this.x = (1.0 - double2) * this.x + double2 * em.x;
      this.y = (1.0 - double2) * this.y + double2 * em.y;
      this.z = (1.0 - double2) * this.z + double2 * em.z;
   }
}
