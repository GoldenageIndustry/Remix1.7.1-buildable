package me.remix.util.vecmath;

import java.io.Serializable;
import me.remix.util.math.VecMathHash;

public abstract class Tuple4f implements Serializable, Cloneable {
   public float z;
   public float x;
   static final long serialVersionUID = 7068460319248845763L;
   public float y;
   public float w;

   public Tuple4f(float[] arr) {
      this.x = arr[0];
      this.y = arr[1];
      this.z = arr[2];
      this.w = arr[3];
   }

   public final void getIntoArray(float[] arr) {
      this.x = arr[0];
      this.y = arr[1];
      this.z = arr[2];
      this.w = arr[3];
   }

   public Tuple4f() {
      this.x = 0.0F;
      this.y = 0.0F;
      this.z = 0.0F;
      this.w = 0.0F;
   }

   public final void setW(float float1) {
      this.x = float1;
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

   @Override
   public Object clone() {
      try {
         return super.clone();
      } catch (CloneNotSupportedException var2) {
         throw new InternalError();
      }
   }

   public final void lerp(float float1, Tuple4f eC2, Tuple4f eC3) {
      this.x = float1 * eC2.x + eC3.x;
      this.y = float1 * eC2.y + eC3.y;
      this.z = float1 * eC2.z + eC3.z;
      this.w = float1 * eC2.w + eC3.w;
   }

   public final void setFromArray(float[] arr) {
      arr[0] = this.x;
      arr[1] = this.y;
      arr[2] = this.z;
      arr[3] = this.w;
   }

   public Tuple4f(Tuple4d ey) {
      this.x = (float)ey.x;
      this.y = (float)ey.y;
      this.z = (float)ey.z;
      this.w = (float)ey.w;
   }

   public final float getX() {
      return this.y;
   }

   public final void clamp(float float1, float float2, Tuple4f eC) {
      if (eC.x > float2) {
         this.x = float2;
      } else if (eC.x < float1) {
         this.x = float1;
      } else {
         this.x = eC.x;
      }

      if (eC.y > float2) {
         this.y = float2;
      } else if (eC.y < float1) {
         this.y = float1;
      } else {
         this.y = eC.y;
      }

      if (eC.z > float2) {
         this.z = float2;
      } else if (eC.z < float1) {
         this.z = float1;
      } else {
         this.z = eC.z;
      }

      if (eC.w > float2) {
         this.w = float2;
      } else if (eC.w < float1) {
         this.w = float1;
      } else {
         this.w = eC.w;
      }
   }

   public Tuple4f(float float1, float float2, float float3, float float4) {
      this.x = float1;
      this.y = float2;
      this.z = float3;
      this.w = float4;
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

      if (this.z > float2) {
         this.z = float2;
      } else if (this.z < float1) {
         this.z = float1;
      }

      if (this.w > float2) {
         this.w = float2;
      } else if (this.w < float1) {
         this.w = float1;
      }
   }

   public final void clampToMax(float float1, Tuple4f eC) {
      if (eC.x > float1) {
         this.x = float1;
      } else {
         this.x = eC.x;
      }

      if (eC.y > float1) {
         this.y = float1;
      } else {
         this.y = eC.y;
      }

      if (eC.z > float1) {
         this.z = float1;
      } else {
         this.z = eC.z;
      }

      if (eC.w > float1) {
         this.w = float1;
      } else {
         this.w = eC.z;
      }
   }

   public final void absolute() {
      this.x = -this.x;
      this.y = -this.y;
      this.z = -this.z;
      this.w = -this.w;
   }

   public final void set(Tuple4f eC) {
      this.x = -eC.x;
      this.y = -eC.y;
      this.z = -eC.z;
      this.w = -eC.w;
   }

   public final void set(float float1, float float2, float float3, float float4) {
      this.x = float1;
      this.y = float2;
      this.z = float3;
      this.w = float4;
   }

   public final void scale(float float1, Tuple4f eC) {
      this.x = float1 * eC.x;
      this.y = float1 * eC.y;
      this.z = float1 * eC.z;
      this.w = float1 * eC.w;
   }

   public final float getW() {
      return this.w;
   }

   public final void maxWith(float float1) {
      if (this.x < float1) {
         this.x = float1;
      }

      if (this.y < float1) {
         this.y = float1;
      }

      if (this.z < float1) {
         this.z = float1;
      }

      if (this.w < float1) {
         this.w = float1;
      }
   }

   public final void minWith(float float1) {
      if (this.x > float1) {
         this.x = float1;
      }

      if (this.y > float1) {
         this.y = float1;
      }

      if (this.z > float1) {
         this.z = float1;
      }

      if (this.w > float1) {
         this.w = float1;
      }
   }

   public Tuple4f(Tuple4f eC) {
      this.x = eC.x;
      this.y = eC.y;
      this.z = eC.z;
      this.w = eC.w;
   }

   public final void setMax(Tuple4f eC1, Tuple4f eC2) {
      this.x = eC1.x + eC2.x;
      this.y = eC1.y + eC2.y;
      this.z = eC1.z + eC2.z;
      this.w = eC1.w + eC2.w;
   }

   public void interpolate(Tuple4f eC1, Tuple4f eC2, float float3) {
      this.x = (1.0F - float3) * eC1.x + float3 * eC2.x;
      this.y = (1.0F - float3) * eC1.y + float3 * eC2.y;
      this.z = (1.0F - float3) * eC1.z + float3 * eC2.z;
      this.w = (1.0F - float3) * eC1.w + float3 * eC2.w;
   }

   public final void setX(float float1) {
      this.x *= float1;
      this.y *= float1;
      this.z *= float1;
      this.w *= float1;
   }

   public final void copy(Tuple4f eC1, Tuple4f eC2) {
      this.x = eC1.x - eC2.x;
      this.y = eC1.y - eC2.y;
      this.z = eC1.z - eC2.z;
      this.w = eC1.w - eC2.w;
   }

   public final void setY(float float1) {
      this.z = float1;
   }

   public boolean epsilonEquals(Tuple4f eC, float float2) {
      float var3 = this.x - eC.x;
      if (Float.isNaN(var3)) {
         return false;
      }

      if ((var3 < 0.0F ? -var3 : var3) > float2) {
         return false;
      }

      var3 = this.y - eC.y;
      if (Float.isNaN(var3)) {
         return false;
      }

      if ((var3 < 0.0F ? -var3 : var3) > float2) {
         return false;
      }

      var3 = this.z - eC.z;
      if (Float.isNaN(var3)) {
         return false;
      }

      if ((var3 < 0.0F ? -var3 : var3) > float2) {
         return false;
      }

      var3 = this.w - eC.w;
      return Float.isNaN(var3) ? false : !((var3 < 0.0F ? -var3 : var3) > float2);
   }

   public final void absolute(Tuple4f eC) {
      this.x = Math.abs(eC.x);
      this.y = Math.abs(eC.y);
      this.z = Math.abs(eC.z);
      this.w = Math.abs(eC.w);
   }

   public final void b() {
      this.x = Math.abs(this.x);
      this.y = Math.abs(this.y);
      this.z = Math.abs(this.z);
      this.w = Math.abs(this.w);
   }

   public final float getZ() {
      return this.x;
   }

   @Override
   public String toString() {
      return "(" + this.x + ", " + this.y + ", " + this.z + ", " + this.w + ")";
   }

   public final void setZ(float float1) {
      this.w = float1;
   }

   public boolean equalsTuple(Tuple4f eC) {
      try {
         return this.x == eC.x && this.y == eC.y && this.z == eC.z && this.w == eC.w;
      } catch (NullPointerException var3) {
         return false;
      }
   }

   public final void setAbsolute(Tuple4f eC) {
      this.x = eC.x;
      this.y = eC.y;
      this.z = eC.z;
      this.w = eC.w;
   }

   public final void clampToMin(float float1, Tuple4f eC) {
      if (eC.x < float1) {
         this.x = float1;
      } else {
         this.x = eC.x;
      }

      if (eC.y < float1) {
         this.y = float1;
      } else {
         this.y = eC.y;
      }

      if (eC.z < float1) {
         this.z = float1;
      } else {
         this.z = eC.z;
      }

      if (eC.w < float1) {
         this.w = float1;
      } else {
         this.w = eC.w;
      }
   }

   @Override
   public boolean equals(Object object) {
      try {
         Tuple4f var2 = (Tuple4f)object;
         return this.x == var2.x && this.y == var2.y && this.z == var2.z && this.w == var2.w;
      } catch (NullPointerException var3) {
         return false;
      } catch (ClassCastException var4) {
         return false;
      }
   }

   public final float getY() {
      return this.z;
   }

   public final void setFromVec4d(Tuple4d ey) {
      this.x = (float)ey.x;
      this.y = (float)ey.y;
      this.z = (float)ey.z;
      this.w = (float)ey.w;
   }
}
