package me.remix.util.vecmath;

import java.io.Serializable;
import me.remix.util.math.VecMathHash;

public abstract class Tuple3f implements Serializable, Cloneable {
   private static String[] axisNames;
   public float y;
   public float z;
   static final long serialVersionUID = 5019834619484343712L;
   public float x;

   @Override
   public int hashCode() {
      long var1 = 1L;
      var1 = VecMathHash.hash(var1, this.x);
      var1 = VecMathHash.hash(var1, this.y);
      var1 = VecMathHash.hash(var1, this.z);
      return VecMathHash.toInt(var1);
   }

   public final void setAbsolute(Tuple3f ep) {
      this.x = Math.abs(ep.x);
      this.y = Math.abs(ep.y);
      this.z = Math.abs(ep.z);
   }

   public final void clampMinOther(float float1, Tuple3f ep) {
      if (ep.x < float1) {
         this.x = float1;
      } else {
         this.x = ep.x;
      }

      if (ep.y < float1) {
         this.y = float1;
      } else {
         this.y = ep.y;
      }

      if (ep.z < float1) {
         this.z = float1;
      } else {
         this.z = ep.z;
      }
   }

   public final void clampMaxOther(float float1, Tuple3f ep) {
      if (ep.x > float1) {
         this.x = float1;
      } else {
         this.x = ep.x;
      }

      if (ep.y > float1) {
         this.y = float1;
      } else {
         this.y = ep.y;
      }

      if (ep.z > float1) {
         this.z = float1;
      } else {
         this.z = ep.z;
      }
   }

   public Tuple3f(Tuple3d em) {
      this.x = (float)em.x;
      this.y = (float)em.y;
      this.z = (float)em.z;
   }

   public final void clampMin(float float1) {
      this.x = float1;
   }

   public boolean epsilonEquals(Tuple3f ep, float float2) {
      float var3 = this.x - ep.x;
      if (Float.isNaN(var3)) {
         return false;
      }

      if ((var3 < 0.0F ? -var3 : var3) > float2) {
         return false;
      }

      var3 = this.y - ep.y;
      if (Float.isNaN(var3)) {
         return false;
      }

      if ((var3 < 0.0F ? -var3 : var3) > float2) {
         return false;
      }

      var3 = this.z - ep.z;
      return Float.isNaN(var3) ? false : !((var3 < 0.0F ? -var3 : var3) > float2);
   }

   public Tuple3f() {
      this.x = 0.0F;
      this.y = 0.0F;
      this.z = 0.0F;
   }

   public final void clampSelf(float float1, float float2) {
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

      if (this.z > float2) {
         this.z = float2;
      } else if (this.z < float1) {
         this.z = float1;
      }
   }

   public final void setAll(float float1) {
      this.z = float1;
   }

   public final void clampMax(float float1, Tuple3f ep) {
      this.x = float1 * this.x + ep.x;
      this.y = float1 * this.y + ep.y;
      this.z = float1 * this.z + ep.z;
   }

   public final void setFromArray(float[] arr) {
      arr[0] = this.x;
      arr[1] = this.y;
      arr[2] = this.z;
   }

   @Override
   public String toString() {
      return "(" + this.x + ", " + this.y + ", " + this.z + ")";
   }

   public final void equalsTuple(Tuple3f ep) {
      this.x = this.x - ep.x;
      this.y = this.y - ep.y;
      this.z = this.z - ep.z;
   }

   public static String[] getAxisNames() {
      return axisNames;
   }

   public final void absolute() {
      this.x = Math.abs(this.x);
      this.y = Math.abs(this.y);
      this.z = Math.abs(this.z);
   }

   public boolean m_int(Tuple3f ep) {
      try {
         return this.x == ep.x && this.y == ep.y && this.z == ep.z;
      } catch (NullPointerException var3) {
         return false;
      }
   }

   public final void setAbsoluteOf(Tuple3f ep) {
      this.x = -ep.x;
      this.y = -ep.y;
      this.z = -ep.z;
   }

   public final void clampMax(float float1) {
      this.y = float1;
   }

   public final void scale(float float1) {
      if (this.x > float1) {
         this.x = float1;
      }

      if (this.y > float1) {
         this.y = float1;
      }

      if (this.z > float1) {
         this.z = float1;
      }
   }

   public final void normalize() {
      this.x = -this.x;
      this.y = -this.y;
      this.z = -this.z;
   }

   public Tuple3f(Tuple3f ep) {
      this.x = ep.x;
      this.y = ep.y;
      this.z = ep.z;
   }

   public Tuple3f(float[] arr) {
      this.x = arr[0];
      this.y = arr[1];
      this.z = arr[2];
   }

   public Tuple3f(float float1, float float2, float float3) {
      this.x = float1;
      this.y = float2;
      this.z = float3;
   }

   public final void set(float float1, float float2, float float3) {
      this.x = float1;
      this.y = float2;
      this.z = float3;
   }

   @Override
   public boolean equals(Object object) {
      try {
         Tuple3f var2 = (Tuple3f)object;
         return this.x == var2.x && this.y == var2.y && this.z == var2.z;
      } catch (NullPointerException var3) {
         return false;
      } catch (ClassCastException var4) {
         return false;
      }
   }

   public final void clampOther(float float1, float float2, Tuple3f ep) {
      if (ep.x > float2) {
         this.x = float2;
      } else if (ep.x < float1) {
         this.x = float1;
      } else {
         this.x = ep.x;
      }

      if (ep.y > float2) {
         this.y = float2;
      } else if (ep.y < float1) {
         this.y = float1;
      } else {
         this.y = ep.y;
      }

      if (ep.z > float2) {
         this.z = float2;
      } else if (ep.z < float1) {
         this.z = float1;
      } else {
         this.z = ep.z;
      }
   }

   public final void clampBetween(Tuple3f ep1, Tuple3f ep2, float float3) {
      this.x = (1.0F - float3) * ep1.x + float3 * ep2.x;
      this.y = (1.0F - float3) * ep1.y + float3 * ep2.y;
      this.z = (1.0F - float3) * ep1.z + float3 * ep2.z;
   }

   public final void setNegated(Tuple3f ep) {
      this.x = this.x + ep.x;
      this.y = this.y + ep.y;
      this.z = this.z + ep.z;
   }

   public final void setAbsoluteBetween(Tuple3f ep1, Tuple3f ep2) {
      this.x = ep1.x - ep2.x;
      this.y = ep1.y - ep2.y;
      this.z = ep1.z - ep2.z;
   }

   public final void set(Tuple3f ep) {
      ep.x = this.x;
      ep.y = this.y;
      ep.z = this.z;
   }

   public final void setMin(float float1) {
      if (this.x < float1) {
         this.x = float1;
      }

      if (this.y < float1) {
         this.y = float1;
      }

      if (this.z < float1) {
         this.z = float1;
      }
   }

   public final float getX() {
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

   public final float getY() {
      return this.x;
   }

   public final void clampMin(Tuple3f ep, float float2) {
      this.x = (1.0F - float2) * this.x + float2 * ep.x;
      this.y = (1.0F - float2) * this.y + float2 * ep.y;
      this.z = (1.0F - float2) * this.z + float2 * ep.z;
   }

   public final void clamp(float float1, Tuple3f ep2, Tuple3f ep3) {
      this.x = float1 * ep2.x + ep3.x;
      this.y = float1 * ep2.y + ep3.y;
      this.z = float1 * ep2.z + ep3.z;
   }

   public static void setAxisNames(String[] arr) {
      axisNames = arr;
   }

   public final void setFromDoubleTuple(Tuple3d em) {
      this.x = (float)em.x;
      this.y = (float)em.y;
      this.z = (float)em.z;
   }

   public final void setAbsoluteFromArray(float[] arr) {
      this.x = arr[0];
      this.y = arr[1];
      this.z = arr[2];
   }

   public final void setMax(float float1) {
      this.x *= float1;
      this.y *= float1;
      this.z *= float1;
   }

   public final float getZ() {
      return this.z;
   }

   public final void setFromTuple(Tuple3f ep) {
      this.x = ep.x;
      this.y = ep.y;
      this.z = ep.z;
   }

   static {
      setAxisNames(null);
   }
}
