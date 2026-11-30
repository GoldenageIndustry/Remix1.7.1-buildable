package me.remix.util;

import java.io.Serializable;

public abstract class Vec2i implements Serializable, Cloneable {
   public int y;
   public int x;
   static final long serialVersionUID = -3555701650170169638L;

   public final void absolute() {
      this.x = -this.x;
      this.y = -this.y;
   }

   @Override
   public Object clone() {
      try {
         return super.clone();
      } catch (CloneNotSupportedException var2) {
         throw new InternalError();
      }
   }

   public final void setFromArray(int[] arr) {
      arr[0] = this.x;
      arr[1] = this.y;
   }

   public final void floorClamp(int integer, Vec2i cw) {
      this.x = integer * this.x + cw.x;
      this.y = integer * this.y + cw.y;
   }

   public final int getX() {
      return this.x;
   }

   public final void limit(int integer1, int integer2) {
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
   }

   public final void absoluteSet(Vec2i cw) {
      this.x = Math.abs(cw.x);
      this.y = Math.abs(cw.y);
   }

   public final void clampTo(int integer, Vec2i cw) {
      this.x = integer * cw.x;
      this.y = integer * cw.y;
   }

   public final void clampBetween(Vec2i cw1, Vec2i cw2) {
      this.x = cw1.x + cw2.x;
      this.y = cw1.y + cw2.y;
   }

   public Vec2i(int[] arr) {
      this.x = arr[0];
      this.y = arr[1];
   }

   @Override
   public int hashCode() {
      long var1 = 1L;
      var1 = 31L * var1 + this.x;
      var1 = 31L * var1 + this.y;
      return (int)(var1 ^ var1 >> 32);
   }

   public final void clamp(int integer) {
      this.x = integer;
   }

   public final void lowerClampTo(int integer, Vec2i cw) {
      if (cw.x < integer) {
         this.x = integer;
      } else {
         this.x = cw.x;
      }

      if (cw.y < integer) {
         this.y = integer;
      } else {
         this.y = cw.y;
      }
   }

   public Vec2i(Vec2i cw) {
      this.x = cw.x;
      this.y = cw.y;
   }

   public final void limitBetween(Vec2i cw1, Vec2i cw2) {
      this.x = cw1.x - cw2.x;
      this.y = cw1.y - cw2.y;
   }

   public final void limitTo(Vec2i cw) {
      this.x = -cw.x;
      this.y = -cw.y;
   }

   public final void setValue(int integer) {
      this.y = integer;
   }

   @Override
   public String toString() {
      return "(" + this.x + ", " + this.y + ")";
   }

   public final void floorClampTo(Vec2i cw) {
      this.x = this.x + cw.x;
      this.y = this.y + cw.y;
   }

   public final void clampBetweenPoints(int integer, Vec2i cw2, Vec2i cw3) {
      this.x = integer * cw2.x + cw3.x;
      this.y = integer * cw2.y + cw3.y;
   }

   public final void minClamp(int integer) {
      if (this.x > integer) {
         this.x = integer;
      }

      if (this.y > integer) {
         this.y = integer;
      }
   }

   public final void upperClampTo(Vec2i cw) {
      this.x = cw.x;
      this.y = cw.y;
   }

   public final void setX(int integer) {
      this.x *= integer;
      this.y *= integer;
   }

   public final void set(Vec2i cw) {
      this.x = this.x - cw.x;
      this.y = this.y - cw.y;
   }

   public final void setCoordinates(int[] arr) {
      this.x = arr[0];
      this.y = arr[1];
   }

   public final void clampToPoint(Vec2i cw) {
      cw.x = this.x;
      cw.y = this.y;
   }

   public final int getY() {
      return this.y;
   }

   public final void upperClampValue(int integer, Vec2i cw) {
      if (cw.x > integer) {
         this.x = integer;
      } else {
         this.x = cw.x;
      }

      if (cw.y > integer) {
         this.y = integer;
      } else {
         this.y = cw.y;
      }
   }

   @Override
   public boolean equals(Object object) {
      try {
         Vec2i var2 = (Vec2i)object;
         return this.x == var2.x && this.y == var2.y;
      } catch (NullPointerException var3) {
         return false;
      } catch (ClassCastException var4) {
         return false;
      }
   }

   public Vec2i(int integer1, int integer2) {
      this.x = integer1;
      this.y = integer2;
   }

   public Vec2i() {
      this.x = 0;
      this.y = 0;
   }

   public final void normalize() {
      this.x = Math.abs(this.x);
      this.y = Math.abs(this.y);
   }

   public final void clampValueBetween(int integer1, int integer2, Vec2i cw) {
      if (cw.x > integer2) {
         this.x = integer2;
      } else if (cw.x < integer1) {
         this.x = integer1;
      } else {
         this.x = cw.x;
      }

      if (cw.y > integer2) {
         this.y = integer2;
      } else if (cw.y < integer1) {
         this.y = integer1;
      } else {
         this.y = cw.y;
      }
   }

   public final void upperClamp(int integer1, int integer2) {
      this.x = integer1;
      this.y = integer2;
   }

   public final void setY(int integer) {
      if (this.x < integer) {
         this.x = integer;
      }

      if (this.y < integer) {
         this.y = integer;
      }
   }
}
