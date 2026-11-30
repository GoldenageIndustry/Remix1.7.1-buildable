package me.remix.util.math;

import java.io.Serializable;

public abstract class Tuple4i implements Serializable, Cloneable {
   static final long serialVersionUID = 8064614250942616720L;
   public int x;
   public int w;
   public int y;
   public int z;

   public final int getX() {
      return this.x;
   }

   @Override
   public int hashCode() {
      long var1 = 1L;
      var1 = 31L * var1 + this.x;
      var1 = 31L * var1 + this.y;
      var1 = 31L * var1 + this.z;
      var1 = 31L * var1 + this.w;
      return (int)(var1 ^ var1 >> 32);
   }

   public final void set(Tuple4i eI1, Tuple4i eI2) {
      this.x = eI1.x - eI2.x;
      this.y = eI1.y - eI2.y;
      this.z = eI1.z - eI2.z;
      this.w = eI1.w - eI2.w;
   }

   public final void clampWithFallback(int integer, Tuple4i eI2, Tuple4i eI3) {
      this.x = integer * eI2.x + eI3.x;
      this.y = integer * eI2.y + eI3.y;
      this.z = integer * eI2.z + eI3.z;
      this.w = integer * eI2.w + eI3.w;
   }

   @Override
   public boolean equals(Object object) {
      try {
         Tuple4i var2 = (Tuple4i)object;
         return this.x == var2.x && this.y == var2.y && this.z == var2.z && this.w == var2.w;
      } catch (NullPointerException var3) {
         return false;
      } catch (ClassCastException var4) {
         return false;
      }
   }

   public final void clamp(int integer1, int integer2) {
      if (this.x > integer2) {
         this.x = integer2;
      } else if (this.x < integer1) {
         this.x = integer1;
      }

      if (this.y > integer2) {
         this.y = integer2;
      } else if (this.y < integer1) {
         this.y = integer1;
      }

      if (this.z > integer2) {
         this.z = integer2;
      } else if (this.z < integer1) {
         this.z = integer1;
      }

      if (this.w > integer2) {
         this.w = integer2;
      } else if (this.w < integer1) {
         this.w = integer1;
      }
   }

   public final int f() {
      return this.w;
   }

   public final int getW() {
      return this.z;
   }

   public final void set(int integer1, int integer2, int integer3, int integer4) {
      this.x = integer1;
      this.y = integer2;
      this.z = integer3;
      this.w = integer4;
   }

   public final void clamp(int integer1, int integer2, Tuple4i eI) {
      if (eI.x > integer2) {
         this.x = integer2;
      } else if (eI.x < integer1) {
         this.x = integer1;
      } else {
         this.x = eI.x;
      }

      if (eI.y > integer2) {
         this.y = integer2;
      } else if (eI.y < integer1) {
         this.y = integer1;
      } else {
         this.y = eI.y;
      }

      if (eI.z > integer2) {
         this.z = integer2;
      } else if (eI.z < integer1) {
         this.z = integer1;
      } else {
         this.z = eI.z;
      }

      if (eI.w > integer2) {
         this.w = integer2;
      } else if (eI.w < integer1) {
         this.w = integer1;
      } else {
         this.w = eI.w;
      }
   }

   public final void clampMin(int integer, Tuple4i eI) {
      this.x = integer * this.x + eI.x;
      this.y = integer * this.y + eI.y;
      this.z = integer * this.z + eI.z;
      this.w = integer * this.w + eI.w;
   }

   public final void setZ(int integer) {
      this.w = integer;
   }

   public Tuple4i(int integer1, int integer2, int integer3, int integer4) {
      this.x = integer1;
      this.y = integer2;
      this.z = integer3;
      this.w = integer4;
   }

   public final int getZ() {
      return this.y;
   }

   public Tuple4i(Tuple4i eI) {
      this.x = eI.x;
      this.y = eI.y;
      this.z = eI.z;
      this.w = eI.w;
   }

   public final void m_if(int integer, Tuple4i eI) {
      this.x = integer * eI.x;
      this.y = integer * eI.y;
      this.z = integer * eI.z;
      this.w = integer * eI.w;
   }

   public final void sub(Tuple4i eI) {
      eI.x = this.x;
      eI.y = this.y;
      eI.z = this.z;
      eI.w = this.w;
   }

   public final void max(int integer) {
      if (this.x > integer) {
         this.x = integer;
      }

      if (this.y > integer) {
         this.y = integer;
      }

      if (this.z > integer) {
         this.z = integer;
      }

      if (this.w > integer) {
         this.w = integer;
      }
   }

   public final void absolute(Tuple4i eI) {
      this.x = Math.abs(eI.x);
      this.y = Math.abs(eI.y);
      this.z = Math.abs(eI.z);
      this.w = Math.abs(eI.w);
   }

   public final void zero() {
      this.x = -this.x;
      this.y = -this.y;
      this.z = -this.z;
      this.w = -this.w;
   }

   public final void setX(int integer) {
      this.x *= integer;
      this.y *= integer;
      this.z *= integer;
      this.w *= integer;
   }

   @Override
   public String toString() {
      return "(" + this.x + ", " + this.y + ", " + this.z + ", " + this.w + ")";
   }

   public final void min(int integer) {
      if (this.x < integer) {
         this.x = integer;
      }

      if (this.y < integer) {
         this.y = integer;
      }

      if (this.z < integer) {
         this.z = integer;
      }

      if (this.w < integer) {
         this.w = integer;
      }
   }

   public Tuple4i(int[] arr) {
      this.x = arr[0];
      this.y = arr[1];
      this.z = arr[2];
      this.w = arr[3];
   }

   public final void setMax(int integer) {
      this.z = integer;
   }

   public final void max(int integer, Tuple4i eI) {
      if (eI.x < integer) {
         this.x = integer;
      } else {
         this.x = eI.x;
      }

      if (eI.y < integer) {
         this.y = integer;
      } else {
         this.y = eI.y;
      }

      if (eI.z < integer) {
         this.z = integer;
      } else {
         this.z = eI.z;
      }

      if (eI.w < integer) {
         this.w = integer;
      } else {
         this.w = eI.w;
      }
   }

   public Tuple4i() {
      this.x = 0;
      this.y = 0;
      this.z = 0;
      this.w = 0;
   }

   public final void add(Tuple4i eI1, Tuple4i eI2) {
      this.x = eI1.x + eI2.x;
      this.y = eI1.y + eI2.y;
      this.z = eI1.z + eI2.z;
      this.w = eI1.w + eI2.w;
   }

   public final void clampMax(Tuple4i eI) {
      this.x = -eI.x;
      this.y = -eI.y;
      this.z = -eI.z;
      this.w = -eI.w;
   }

   public final void absolute() {
      this.x = Math.abs(this.x);
      this.y = Math.abs(this.y);
      this.z = Math.abs(this.z);
      this.w = Math.abs(this.w);
   }

   public final void setW(int integer) {
      this.x = integer;
   }

   public final void negate(Tuple4i eI) {
      this.x = this.x - eI.x;
      this.y = this.y - eI.y;
      this.z = this.z - eI.z;
      this.w = this.w - eI.w;
   }

   public final void clampMax(int integer, Tuple4i eI) {
      if (eI.x > integer) {
         this.x = integer;
      } else {
         this.x = eI.x;
      }

      if (eI.y > integer) {
         this.y = integer;
      } else {
         this.y = eI.y;
      }

      if (eI.z > integer) {
         this.z = integer;
      } else {
         this.z = eI.z;
      }

      if (eI.w > integer) {
         this.w = integer;
      } else {
         this.w = eI.z;
      }
   }

   @Override
   public Object clone() {
      try {
         return super.clone();
      } catch (CloneNotSupportedException var2) {
         throw new InternalError();
      }
   }

   public final void setY(int integer) {
      this.y = integer;
   }
}
