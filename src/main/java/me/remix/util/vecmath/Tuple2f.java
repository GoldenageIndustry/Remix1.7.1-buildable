package me.remix.util.vecmath;

import java.io.Serializable;
import me.remix.util.math.VecMathHash;

public abstract class Tuple2f implements Serializable, Cloneable {
   public float x;
   public float y;
   static final long serialVersionUID = 9011180388985266884L;

   public final void copy(Tuple2f cs) {
      this.x = this.x - cs.x;
      this.y = this.y - cs.y;
   }

   public final void capFromPoint(float float1, Tuple2f cs) {
      if (cs.x > float1) {
         this.x = float1;
      } else {
         this.x = cs.x;
      }

      if (cs.y > float1) {
         this.y = float1;
      } else {
         this.y = cs.y;
      }
   }

   public final void cap(float float1) {
      if (this.x > float1) {
         this.x = float1;
      }

      if (this.y > float1) {
         this.y = float1;
      }
   }

   public final void clampFromPoint(float float1, Tuple2f cs) {
      if (cs.x < float1) {
         this.x = float1;
      } else {
         this.x = cs.x;
      }

      if (cs.y < float1) {
         this.y = float1;
      } else {
         this.y = cs.y;
      }
   }

   @Override
   public String toString() {
      return "(" + this.x + ", " + this.y + ")";
   }

   public final void set(Tuple2f cs1, Tuple2f cs2) {
      this.x = cs1.x + cs2.x;
      this.y = cs1.y + cs2.y;
   }

   public final void m_try(float float1) {
      this.x = float1;
   }

   public final void setMinimum(float float1) {
      this.x *= float1;
      this.y *= float1;
   }

   public Tuple2f() {
      this.x = 0.0F;
      this.y = 0.0F;
   }

   public Tuple2f(Tuple2d cp) {
      this.x = (float)cp.x;
      this.y = (float)cp.y;
   }

   public Tuple2f(float[] arr) {
      this.x = arr[0];
      this.y = arr[1];
   }

   public boolean equals(Tuple2f cs) {
      try {
         return this.x == cs.x && this.y == cs.y;
      } catch (NullPointerException var3) {
         return false;
      }
   }

   @Override
   public boolean equals(Object object) {
      try {
         Tuple2f var2 = (Tuple2f)object;
         return this.x == var2.x && this.y == var2.y;
      } catch (NullPointerException var3) {
         return false;
      } catch (ClassCastException var4) {
         return false;
      }
   }

   public final void setMin(float float1) {
      if (this.x < float1) {
         this.x = float1;
      }

      if (this.y < float1) {
         this.y = float1;
      }
   }

   public Tuple2f(Tuple2f cs) {
      this.x = cs.x;
      this.y = cs.y;
   }

   public final void m_do(Tuple2f cs) {
      this.x = cs.x;
      this.y = cs.y;
   }

   public final void setMinimumFromPoint(float float1, Tuple2f cs) {
      this.x = float1 * this.x + cs.x;
      this.y = float1 * this.y + cs.y;
   }

   @Override
   public Object clone() {
      try {
         return super.clone();
      } catch (CloneNotSupportedException var2) {
         throw new InternalError();
      }
   }

   public final void m_if(float float1, float float2) {
      this.x = float1;
      this.y = float2;
   }

   @Override
   public int hashCode() {
      long var1 = 1L;
      var1 = VecMathHash.hash(var1, this.x);
      var1 = VecMathHash.hash(var1, this.y);
      return VecMathHash.toInt(var1);
   }

   public final void b() {
      this.x = Math.abs(this.x);
      this.y = Math.abs(this.y);
   }

   public final void clampMinFromPoint(float float1, Tuple2f cs) {
      this.x = float1 * cs.x;
      this.y = float1 * cs.y;
   }

   public final void clamp(float float1, float float2) {
      if (this.x > float2) {
         this.x = float2;
      } else if (this.x < float1) {
         this.x = float1;
      }

      if (this.y > float2) {
         this.y = float2;
      } else if (this.y < float1) {
         this.y = float1;
      }
   }

   public final float getX() {
      return this.y;
   }

   public final void absolute() {
      this.x = -this.x;
      this.y = -this.y;
   }

   public final void setAbsolute(Tuple2f cs) {
      this.x = Math.abs(cs.x);
      this.y = Math.abs(cs.y);
   }

   public Tuple2f(float float1, float float2) {
      this.x = float1;
      this.y = float2;
   }

   public final void clamp(float float1) {
      this.y = float1;
   }

   public final float getY() {
      return this.x;
   }

   public final void clampFromPoint(float float1, float float2, Tuple2f cs) {
      if (cs.x > float2) {
         this.x = float2;
      } else if (cs.x < float1) {
         this.x = float1;
      } else {
         this.x = cs.x;
      }

      if (cs.y > float2) {
         this.y = float2;
      } else if (cs.y < float1) {
         this.y = float1;
      } else {
         this.y = cs.y;
      }
   }

   public final void copy(Tuple2f cs1, Tuple2f cs2) {
      this.x = cs1.x - cs2.x;
      this.y = cs1.y - cs2.y;
   }

   public final void m_new(Tuple2f cs) {
      this.x = -cs.x;
      this.y = -cs.y;
   }

   public final void capFromPoint(Tuple2f cs) {
      this.x = this.x + cs.x;
      this.y = this.y + cs.y;
   }

   public boolean epsilonEquals(Tuple2f cs, float float2) {
      float var3 = this.x - cs.x;
      if (Float.isNaN(var3)) {
         return false;
      }

      if ((var3 < 0.0F ? -var3 : var3) > float2) {
         return false;
      }

      var3 = this.y - cs.y;
      return Float.isNaN(var3) ? false : !((var3 < 0.0F ? -var3 : var3) > float2);
   }

   public final void m_if(float[] arr) {
      this.x = arr[0];
      this.y = arr[1];
   }
}
