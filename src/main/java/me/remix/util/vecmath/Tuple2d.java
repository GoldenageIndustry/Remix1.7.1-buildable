package me.remix.util.vecmath;

import java.io.Serializable;
import me.remix.util.math.VecMathHash;

public abstract class Tuple2d implements Serializable, Cloneable {
   public double x;
   static final long serialVersionUID = 6205762482756093838L;
   public double y;

   public Tuple2d(Tuple2d cp) {
      this.x = cp.x;
      this.y = cp.y;
   }

   public final void setMinimumFromPoint(double double1, Tuple2d cp) {
      this.x = double1 * this.x + cp.x;
      this.y = double1 * this.y + cp.y;
   }

   public final void absolute() {
      this.x = -this.x;
      this.y = -this.y;
   }

   public final void b() {
      this.x = Math.abs(this.x);
      this.y = Math.abs(this.y);
   }

   public final void setMinimum(double double1) {
      if (this.x < double1) {
         this.x = double1;
      }

      if (this.y < double1) {
         this.y = double1;
      }
   }

   public final void clampFromPoint(double double1, double double2, Tuple2d cp) {
      if (cp.x > double2) {
         this.x = double2;
      } else if (cp.x < double1) {
         this.x = double1;
      } else {
         this.x = cp.x;
      }

      if (cp.y > double2) {
         this.y = double2;
      } else if (cp.y < double1) {
         this.y = double1;
      } else {
         this.y = cp.y;
      }
   }

   public final void m_for(Tuple2d cp) {
      this.x = -cp.x;
      this.y = -cp.y;
   }

   public final void clampFromPoint(double double1, Tuple2d cp) {
      this.x = double1 * cp.x;
      this.y = double1 * cp.y;
   }

   public final void cap(double double1) {
      if (this.x > double1) {
         this.x = double1;
      }

      if (this.y > double1) {
         this.y = double1;
      }
   }

   public final void setMin(double double1) {
      this.x *= double1;
      this.y *= double1;
   }

   @Override
   public String toString() {
      return "(" + this.x + ", " + this.y + ")";
   }

   public Tuple2d(Tuple2f cs) {
      this.x = cs.x;
      this.y = cs.y;
   }

   public Tuple2d(double[] arr) {
      this.x = arr[0];
      this.y = arr[1];
   }

   public final void copy(Tuple2d cp) {
      this.x = cp.x;
      this.y = cp.y;
   }

   public final void clamp(double double1) {
      this.y = double1;
   }

   public final void m_new(Tuple2d cp) {
      this.x = this.x - cp.x;
      this.y = this.y - cp.y;
   }

   public final double getY() {
      return this.x;
   }

   @Override
   public boolean equals(Object object) {
      try {
         Tuple2d var2 = (Tuple2d)object;
         return this.x == var2.x && this.y == var2.y;
      } catch (NullPointerException var3) {
         return false;
      } catch (ClassCastException var4) {
         return false;
      }
   }

   public final void setAbsolute(Tuple2d cp) {
      this.x = Math.abs(cp.x);
      this.y = Math.abs(cp.y);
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
   }

   public Tuple2d(double double1, double double2) {
      this.x = double1;
      this.y = double2;
   }

   public final void capFromPoint(double double1, Tuple2d cp) {
      if (cp.x > double1) {
         this.x = double1;
      } else {
         this.x = cp.x;
      }

      if (cp.y > double1) {
         this.y = double1;
      } else {
         this.y = cp.y;
      }
   }

   public final void m_if(double[] arr) {
      arr[0] = this.x;
      arr[1] = this.y;
   }

   public boolean epsilonEquals(Tuple2d cp, double double2) {
      double var4 = this.x - cp.x;
      if (Double.isNaN(var4)) {
         return false;
      }

      if ((var4 < 0.0 ? -var4 : var4) > double2) {
         return false;
      }

      var4 = this.y - cp.y;
      return Double.isNaN(var4) ? false : !((var4 < 0.0 ? -var4 : var4) > double2);
   }

   public final void copy(Tuple2d cp1, Tuple2d cp2) {
      this.x = cp1.x + cp2.x;
      this.y = cp1.y + cp2.y;
   }

   @Override
   public Object clone() {
      try {
         return super.clone();
      } catch (CloneNotSupportedException var2) {
         throw new InternalError();
      }
   }

   public Tuple2d() {
      this.x = 0.0;
      this.y = 0.0;
   }

   @Override
   public int hashCode() {
      long var1 = 1L;
      var1 = VecMathHash.hash(var1, this.x);
      var1 = VecMathHash.hash(var1, this.y);
      return VecMathHash.toInt(var1);
   }

   public final void m_case(double double1) {
      this.x = double1;
   }

   public final void clampMinFromPoint(double double1, Tuple2d cp) {
      if (cp.x < double1) {
         this.x = double1;
      } else {
         this.x = cp.x;
      }

      if (cp.y < double1) {
         this.y = double1;
      } else {
         this.y = cp.y;
      }
   }

   public final double getX() {
      return this.y;
   }
}
