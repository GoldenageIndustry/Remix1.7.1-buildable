package me.remix.util.vecmath;

import java.io.Serializable;
import me.remix.util.math.VecMathHash;
import me.remix.util.math.VecMathI18n;
import net.optifine.OptiFineRuntimeException;

public class GVector implements Serializable, Cloneable {
   static final long serialVersionUID = 1398850036893875112L;
   private int size;
   double[] values;

   public final void set(Tuple4d ey) {
      if (this.size < 4) {
         this.size = 4;
         this.values = new double[4];
      }

      this.values[0] = ey.x;
      this.values[1] = ey.y;
      this.values[2] = ey.z;
      this.values[3] = ey.w;

      for (int var3 = 4; var3 < this.size; var3++) {
         this.values[var3] = 0.0;
      }
   }

   public GVector(Tuple3d em) {
      this.values = new double[3];
      this.values[0] = em.x;
      this.values[1] = em.y;
      this.values[2] = em.z;
      this.size = 3;
   }

   public GVector(Tuple3f ep) {
      this.values = new double[3];
      this.values[0] = ep.x;
      this.values[1] = ep.y;
      this.values[2] = ep.z;
      this.size = 3;
   }

   public final void negate() {
      Tuple3f.getAxisNames();

      for (int var2 = this.size - 1; var2 >= 0; var2--) {
         this.values[var2] = this.values[var2] * -1.0;
      }
   }

   public boolean epsilonEquals(GVector cU, double double2) {
      if (this.size != cU.size) {
         return false;
      }

      for (int var7 = 0; var7 < this.size; var7++) {
         double var5 = this.values[var7] - cU.values[var7];
         if ((var5 < 0.0 ? -var5 : var5) > double2) {
            return false;
         }
      }

      return true;
   }

   public final void scaleAdd(double double1, GVector cU2, GVector cU3) {
      if (cU3.size != cU2.size) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GVector2"));
      }

      if (this.size != cU2.size) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GVector3"));
      }

      for (int var6 = 0; var6 < this.size; var6++) {
         this.values[var6] = cU2.values[var6] * double1 + cU3.values[var6];
      }
   }

   public final void normalize(GVector cU) {
      Tuple3f.getAxisNames();
      double var3 = 0.0;
      if (this.size != cU.size) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GVector0"));
      }

      for (int var5 = 0; var5 < this.size; var5++) {
         var3 += cU.values[var5] * cU.values[var5];
      }

      double var6 = 1.0 / Math.sqrt(var3);

      for (int var8 = 0; var8 < this.size; var8++) {
         this.values[var8] = cU.values[var8] * var6;
      }
   }

   public final void setElement(int integer, double double2) {
      this.values[integer] = double2;
   }

   public final int getSize() {
      return this.values.length;
   }

   public final void interpolate(GVector cU, double double2) {
      if (cU.size != this.size) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GVector22"));
      }

      for (int var5 = 0; var5 < this.size; var5++) {
         this.values[var5] = (1.0 - double2) * this.values[var5] + double2 * cU.values[var5];
      }
   }

   @Override
   public boolean equals(Object object) {
      try {
         GVector var3 = (GVector)object;
         if (this.size != var3.size) {
            return false;
         }

         for (int var4 = 0; var4 < this.size; var4++) {
            if (this.values[var4] != var3.values[var4]) {
               return false;
            }
         }

         return true;
      } catch (ClassCastException var5) {
         return false;
      } catch (NullPointerException var6) {
         return false;
      }
   }

   public final double lengthSquared() {
      Tuple3f.getAxisNames();
      double var2 = 0.0;

      for (int var4 = 0; var4 < this.size; var4++) {
         var2 += this.values[var4] * this.values[var4];
      }

      return var2;
   }

   public final void add(GVector cU1, GVector cU2) {
      if (cU1.size != cU2.size) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GVector5"));
      }

      if (this.size != cU1.size) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GVector6"));
      }

      for (int var4 = 0; var4 < this.size; var4++) {
         this.values[var4] = cU1.values[var4] + cU2.values[var4];
      }
   }

   public GVector(Tuple4f eC) {
      this.values = new double[4];
      this.values[0] = eC.x;
      this.values[1] = eC.y;
      this.values[2] = eC.z;
      this.values[3] = eC.w;
      this.size = 4;
   }

   @Override
   public Object clone() {
      Tuple3f.getAxisNames();
      GVector var2 = null;

      try {
         var2 = (GVector)super.clone();
      } catch (CloneNotSupportedException var4) {
         throw new InternalError();
      }

      var2.values = new double[this.size];

      for (int var3 = 0; var3 < this.size; var3++) {
         var2.values[var3] = this.values[var3];
      }

      return var2;
   }

   public boolean equals(GVector cU) {
      try {
         if (this.size != cU.size) {
            return false;
         }

         for (int var3 = 0; var3 < this.size; var3++) {
            if (this.values[var3] != cU.values[var3]) {
               return false;
            }
         }

         return true;
      } catch (NullPointerException var4) {
         return false;
      }
   }

   public final double length() {
      Tuple3f.getAxisNames();
      double var2 = 0.0;

      for (int var4 = 0; var4 < this.size; var4++) {
         var2 += this.values[var4] * this.values[var4];
      }

      return Math.sqrt(var2);
   }

   public GVector(Tuple4d ey) {
      this.values = new double[4];
      this.values[0] = ey.x;
      this.values[1] = ey.y;
      this.values[2] = ey.z;
      this.values[3] = ey.w;
      this.size = 4;
   }

   public final void resize(int integer) {
      Tuple3f.getAxisNames();
      double[] var3 = new double[integer];
      int var5;
      if (this.size < integer) {
         var5 = this.size;
      } else {
         var5 = integer;
      }

      for (int var4 = 0; var4 < var5; var4++) {
         var3[var4] = this.values[var4];
      }

      this.size = integer;
      this.values = var3;
   }

   public final void set(Tuple4f eC) {
      if (this.size < 4) {
         this.size = 4;
         this.values = new double[4];
      }

      this.values[0] = eC.x;
      this.values[1] = eC.y;
      this.values[2] = eC.z;
      this.values[3] = eC.w;

      for (int var3 = 4; var3 < this.size; var3++) {
         this.values[var3] = 0.0;
      }
   }

   public final void interpolate(GVector cU1, GVector cU2, double double3) {
      if (cU2.size != cU1.size) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GVector20"));
      }

      if (this.size != cU1.size) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GVector21"));
      }

      for (int var6 = 0; var6 < this.size; var6++) {
         this.values[var6] = (1.0 - double3) * cU1.values[var6] + double3 * cU2.values[var6];
      }
   }

   public final void mul(GMatrix cT1, GMatrix cT2, GMatrix cT3, GVector cU) {
      if (cT1.rowCount != cU.getSize() || cT1.rowCount != cT1.columnCount || cT1.rowCount != cT2.rowCount) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GVector15"));
      }

      if (cT2.columnCount == this.values.length && cT2.columnCount == cT3.columnCount && cT2.columnCount == cT3.rowCount) {
         GMatrix var5 = new GMatrix(cT1.rowCount, cT2.columnCount);
         var5.m_do(cT1, cT3);
         var5.mulTransposeRight(cT1, cT2);
         var5.negate();
         this.mul(var5, cU);
      } else {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GVector23"));
      }
   }

   public final void scale(double double1) {
      Tuple3f.getAxisNames();

      for (int var4 = 0; var4 < this.size; var4++) {
         this.values[var4] = this.values[var4] * double1;
      }
   }

   public final double getElement(int integer) {
      return this.values[integer];
   }

   public GVector(GVector cU) {
      this.values = new double[cU.size];
      Tuple3f.getAxisNames();
      this.size = cU.size;

      for (int var3 = 0; var3 < this.size; var3++) {
         this.values[var3] = cU.values[var3];
      }
   }

   public final void add(GVector cU) {
      if (this.size != cU.size) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GVector4"));
      }

      for (int var3 = 0; var3 < this.size; var3++) {
         this.values[var3] = this.values[var3] + cU.values[var3];
      }
   }

   public final void normalize() {
      Tuple3f.getAxisNames();
      double var2 = 0.0;

      for (int var4 = 0; var4 < this.size; var4++) {
         var2 += this.values[var4] * this.values[var4];
      }

      double var5 = 1.0 / Math.sqrt(var2);

      for (int var7 = 0; var7 < this.size; var7++) {
         this.values[var7] = this.values[var7] * var5;
      }
   }

   @Override
   public int hashCode() {
      long var2 = 1L;
      Tuple3f.getAxisNames();

      for (int var4 = 0; var4 < this.size; var4++) {
         var2 = VecMathHash.hash(var2, this.values[var4]);
      }

      return VecMathHash.toInt(var2);
   }

   public final void setToZero() {
      Tuple3f.getAxisNames();

      for (int var2 = 0; var2 < this.size; var2++) {
         this.values[var2] = 0.0;
      }
   }

   public final void scale(double double1, GVector cU) {
      if (this.size != cU.size) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GVector1"));
      }

      for (int var5 = 0; var5 < this.size; var5++) {
         this.values[var5] = cU.values[var5] * double1;
      }
   }

   /** @deprecated */
   public final void scale(GVector cU, float float2) {
      this.interpolate(cU, float2);
   }

   @Override
   public String toString() {
      Tuple3f.getAxisNames();
      StringBuffer var2 = new StringBuffer(this.size * 8);

      for (int var3 = 0; var3 < this.size; var3++) {
         var2.append(this.values[var3]).append(" ");
      }

      return var2.toString();
   }

   public final double dot(GVector cU) {
      if (this.size != cU.size) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GVector14"));
      }

      double var3 = 0.0;

      for (int var5 = 0; var5 < this.size; var5++) {
         var3 += this.values[var5] * cU.values[var5];
      }

      return var3;
   }

   public GVector(double[] arr, int integer) {
      Tuple3f.getAxisNames();
      this.size = integer;
      this.values = new double[integer];

      for (int var4 = 0; var4 < integer; var4++) {
         this.values[var4] = arr[var4];
      }
   }

   public final void sub(GVector cU1, GVector cU2) {
      if (cU1.size != cU2.size) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GVector8"));
      }

      if (this.size != cU1.size) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GVector9"));
      }

      for (int var4 = 0; var4 < this.size; var4++) {
         this.values[var4] = cU1.values[var4] - cU2.values[var4];
      }
   }

   public final void set(Tuple3f ep) {
      if (this.size < 3) {
         this.size = 3;
         this.values = new double[3];
      }

      this.values[0] = ep.x;
      this.values[1] = ep.y;
      this.values[2] = ep.z;

      for (int var3 = 3; var3 < this.size; var3++) {
         this.values[var3] = 0.0;
      }
   }

   public final void set(GVector cU) {
      if (this.size < cU.size) {
         this.size = cU.size;
         this.values = new double[this.size];

         for (int var3 = 0; var3 < this.size; var3++) {
            this.values[var3] = cU.values[var3];
         }
      } else {
         for (int var4 = 0; var4 < cU.size; var4++) {
            this.values[var4] = cU.values[var4];
         }

         for (int var5 = cU.size; var5 < this.size; var5++) {
            this.values[var5] = 0.0;
         }
      }
   }

   public final void set(Tuple2f cs) {
      if (this.size < 2) {
         this.size = 2;
         this.values = new double[2];
      }

      this.values[0] = cs.x;
      this.values[1] = cs.y;

      for (int var3 = 2; var3 < this.size; var3++) {
         this.values[var3] = 0.0;
      }
   }

   public GVector(Tuple2f cs) {
      this.values = new double[2];
      this.values[0] = cs.x;
      this.values[1] = cs.y;
      this.size = 2;
   }

   public final void m_try(GVector cU) {
      if (this.size != cU.size) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GVector7"));
      }

      for (int var3 = 0; var3 < this.size; var3++) {
         this.values[var3] = this.values[var3] - cU.values[var3];
      }
   }

   public final double angle(GVector cU) {
      return Math.acos(this.dot(cU) / (this.length() * cU.length()));
   }

   public final void mul(GMatrix cT, GVector cU) {
      if (cT.getNumRows() != cU.size) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GVector10"));
      }

      if (this.size != cT.getNumColumns()) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GVector11"));
      }

      double[] var4;
      if (cU != this) {
         var4 = cU.values;
      } else {
         var4 = (double[])this.values.clone();
      }

      for (int var5 = this.size - 1; var5 >= 0; var5--) {
         this.values[var5] = 0.0;

         for (int var6 = cU.size - 1; var6 >= 0; var6--) {
            this.values[var5] = this.values[var5] + cT.matrix[var5][var6] * var4[var6];
         }
      }
   }

   public final void set(double[] arr) {
      Tuple3f.getAxisNames();

      for (int var3 = this.size - 1; var3 >= 0; var3--) {
         this.values[var3] = arr[var3];
      }
   }

   public final void mul(GVector cU, GMatrix cT) {
      if (cT.getNumColumns() != cU.size) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GVector12"));
      }

      if (this.size != cT.getNumRows()) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GVector13"));
      }

      double[] var4;
      if (cU != this) {
         var4 = cU.values;
      } else {
         var4 = (double[])this.values.clone();
      }

      for (int var5 = this.size - 1; var5 >= 0; var5--) {
         this.values[var5] = 0.0;

         for (int var6 = cU.size - 1; var6 >= 0; var6--) {
            this.values[var5] = this.values[var5] + cT.matrix[var6][var5] * var4[var6];
         }
      }
   }

   public GVector(double[] arr) {
      Tuple3f.getAxisNames();
      this.size = arr.length;
      this.values = new double[arr.length];

      for (int var3 = 0; var3 < this.size; var3++) {
         this.values[var3] = arr[var3];
      }
   }

   public final void set(Tuple3d em) {
      if (this.size < 3) {
         this.size = 3;
         this.values = new double[3];
      }

      this.values[0] = em.x;
      this.values[1] = em.y;
      this.values[2] = em.z;

      for (int var3 = 3; var3 < this.size; var3++) {
         this.values[var3] = 0.0;
      }
   }

   public GVector(int integer) {
      Tuple3f.getAxisNames();
      this.size = integer;
      this.values = new double[integer];

      for (int var3 = 0; var3 < integer; var3++) {
         this.values[var3] = 0.0;
      }
   }

   public final void mul(GMatrix cT, GVector cU2, GVector cU3) {
      int var5 = cT.rowCount * cT.columnCount;
      Tuple3f.getAxisNames();
      double[] var6 = new double[var5];
      double[] var7 = new double[var5];
      int[] var8 = new int[cU2.getSize()];
      if (cT.rowCount != cU2.getSize()) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GVector16"));
      }

      if (cT.rowCount != cU3.getSize()) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GVector24"));
      }

      if (cT.rowCount != cT.columnCount) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GVector25"));
      }

      for (int var9 = 0; var9 < cT.rowCount; var9++) {
         for (int var10 = 0; var10 < cT.columnCount; var10++) {
            var6[var9 * cT.columnCount + var10] = cT.matrix[var9][var10];
         }
      }

      for (int var11 = 0; var11 < var5; var11++) {
         var7[var11] = 0.0;
      }

      for (int var12 = 0; var12 < cT.rowCount; var12++) {
         var7[var12 * cT.columnCount] = cU2.values[var12];
      }

      for (int var13 = 0; var13 < cT.columnCount; var13++) {
         var8[var13] = (int)cU3.values[var13];
      }

      GMatrix.validateSolve(cT.rowCount, var6, var8, var7);

      for (int var14 = 0; var14 < cT.rowCount; var14++) {
         this.values[var14] = var7[var14 * cT.columnCount];
      }
   }
}
