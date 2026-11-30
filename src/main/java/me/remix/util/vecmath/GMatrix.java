package me.remix.util.vecmath;

import java.io.Serializable;
import me.remix.util.math.VecMathHash;
import me.remix.util.math.VecMathI18n;
import net.optifine.OptiFineConfigurationException;
import net.optifine.OptiFineRuntimeException;

public class GMatrix implements Serializable, Cloneable {
   int columnCount;
   private static final boolean DEBUG = false;
   private static final double EPSILON = 1.0E-10;
   int rowCount;
   static final long serialVersionUID = 2777097312029690941L;
   double[][] matrix;

   public final void setTransform(Matrix3f cW) {
      if (this.columnCount < 3 || this.rowCount < 3) {
         this.columnCount = 3;
         this.rowCount = 3;
         this.matrix = new double[this.rowCount][this.columnCount];
      }

      this.matrix[0][0] = cW.m00;
      this.matrix[0][1] = cW.m01;
      this.matrix[0][2] = cW.m02;
      this.matrix[1][0] = cW.m10;
      this.matrix[1][1] = cW.m11;
      this.matrix[1][2] = cW.m12;
      this.matrix[2][0] = cW.m20;
      this.matrix[2][1] = cW.m21;
      this.matrix[2][2] = cW.m22;

      for (int var3 = 3; var3 < this.rowCount; var3++) {
         for (int var4 = 3; var4 < this.columnCount; var4++) {
            this.matrix[var3][var4] = 0.0;
         }
      }
   }

   public boolean equals(GMatrix cT) {
      try {
         if (this.rowCount == cT.rowCount && this.columnCount == cT.columnCount) {
            for (int var3 = 0; var3 < this.rowCount; var3++) {
               for (int var4 = 0; var4 < this.columnCount; var4++) {
                  if (this.matrix[var3][var4] != cT.matrix[var3][var4]) {
                     return false;
                  }
               }
            }

            return true;
         } else {
            return false;
         }
      } catch (NullPointerException var5) {
         return false;
      }
   }

   public final void m_do(GMatrix cT1, GMatrix cT2) {
      if (cT1.columnCount == cT2.rowCount && this.rowCount == cT1.rowCount && this.columnCount == cT2.columnCount) {
         double[][] var7 = new double[this.rowCount][this.columnCount];

         for (int var4 = 0; var4 < cT1.rowCount; var4++) {
            for (int var5 = 0; var5 < cT2.columnCount; var5++) {
               var7[var4][var5] = 0.0;

               for (int var6 = 0; var6 < cT1.columnCount; var6++) {
                  var7[var4][var5] = var7[var4][var5] + cT1.matrix[var4][var6] * cT2.matrix[var6][var5];
               }
            }
         }

         this.matrix = var7;
      } else {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GMatrix1"));
      }
   }

   public final void m_do(int integer, GVector cU) {
      Tuple3f.getAxisNames();

      for (int var4 = 0; var4 < this.rowCount; var4++) {
         this.matrix[var4][integer] = cU.values[var4];
      }
   }

   public final void get(GMatrix cT) {
      if (this.rowCount == cT.columnCount && this.columnCount == cT.rowCount) {
         if (cT != this) {
            for (int var3 = 0; var3 < this.rowCount; var3++) {
               for (int var4 = 0; var4 < this.columnCount; var4++) {
                  this.matrix[var3][var4] = cT.matrix[var4][var3];
               }
            }
         } else {
            this.inPlaceTranspose();
         }
      } else {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GMatrix17"));
      }
   }

   public final int getNumColumns() {
      return this.rowCount;
   }

   public final void get(Matrix4f cY) {
      if (this.rowCount >= 4 && this.columnCount >= 4) {
         cY.m00 = (float)this.matrix[0][0];
         cY.m01 = (float)this.matrix[0][1];
         cY.m02 = (float)this.matrix[0][2];
         cY.m03 = (float)this.matrix[0][3];
         cY.m10 = (float)this.matrix[1][0];
         cY.m11 = (float)this.matrix[1][1];
         cY.m12 = (float)this.matrix[1][2];
         cY.m13 = (float)this.matrix[1][3];
         cY.m20 = (float)this.matrix[2][0];
         cY.m21 = (float)this.matrix[2][1];
         cY.m22 = (float)this.matrix[2][2];
         cY.m23 = (float)this.matrix[2][3];
         cY.m30 = (float)this.matrix[3][0];
         cY.m31 = (float)this.matrix[3][1];
         cY.m32 = (float)this.matrix[3][2];
         cY.m33 = (float)this.matrix[3][3];
      } else {
         cY.transpose();
         if (this.columnCount > 0) {
            if (this.rowCount > 0) {
               cY.m00 = (float)this.matrix[0][0];
               if (this.rowCount > 1) {
                  cY.m10 = (float)this.matrix[1][0];
                  if (this.rowCount > 2) {
                     cY.m20 = (float)this.matrix[2][0];
                     if (this.rowCount > 3) {
                        cY.m30 = (float)this.matrix[3][0];
                     }
                  }
               }
            }

            if (this.columnCount > 1) {
               if (this.rowCount > 0) {
                  cY.m01 = (float)this.matrix[0][1];
                  if (this.rowCount > 1) {
                     cY.m11 = (float)this.matrix[1][1];
                     if (this.rowCount > 2) {
                        cY.m21 = (float)this.matrix[2][1];
                        if (this.rowCount > 3) {
                           cY.m31 = (float)this.matrix[3][1];
                        }
                     }
                  }
               }

               if (this.columnCount > 2) {
                  if (this.rowCount > 0) {
                     cY.m02 = (float)this.matrix[0][2];
                     if (this.rowCount > 1) {
                        cY.m12 = (float)this.matrix[1][2];
                        if (this.rowCount > 2) {
                           cY.m22 = (float)this.matrix[2][2];
                           if (this.rowCount > 3) {
                              cY.m32 = (float)this.matrix[3][2];
                           }
                        }
                     }
                  }

                  if (this.columnCount > 3 && this.rowCount > 0) {
                     cY.m03 = (float)this.matrix[0][3];
                     if (this.rowCount > 1) {
                        cY.m13 = (float)this.matrix[1][3];
                        if (this.rowCount > 2) {
                           cY.m23 = (float)this.matrix[2][3];
                           if (this.rowCount > 3) {
                              cY.m33 = (float)this.matrix[3][3];
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public final void getColumn(int integer, GVector cU) {
      if (cU.getSize() < this.rowCount) {
         cU.resize(this.rowCount);
      }

      for (int var4 = 0; var4 < this.rowCount; var4++) {
         cU.values[var4] = this.matrix[var4][integer];
      }
   }

   public boolean epsilonEquals(GMatrix cT, double double2) {
      if (this.rowCount == cT.rowCount && this.columnCount == cT.columnCount) {
         for (int var5 = 0; var5 < this.rowCount; var5++) {
            for (int var6 = 0; var6 < this.columnCount; var6++) {
               double var7 = this.matrix[var5][var6] - cT.matrix[var5][var6];
               if ((var7 < 0.0 ? -var7 : var7) > double2) {
                  return false;
               }
            }
         }

         return true;
      } else {
         return false;
      }
   }

   static int computeLUD(GMatrix cT1, GMatrix cT2, GMatrix cT3, GMatrix cT4) {
      GMatrix var28 = new GMatrix(cT1.rowCount, cT1.columnCount);
      GMatrix var29 = new GMatrix(cT1.rowCount, cT1.columnCount);
      Tuple3f.getAxisNames();
      GMatrix var30 = new GMatrix(cT1.rowCount, cT1.columnCount);
      GMatrix var31 = new GMatrix(cT1);
      int var25;
      int var26;
      if (var31.rowCount >= var31.columnCount) {
         var26 = var31.columnCount;
         var25 = var31.columnCount - 1;
      } else {
         var26 = var31.rowCount;
         var25 = var31.rowCount;
      }

      int var27;
      if (var31.rowCount > var31.columnCount) {
         var27 = var31.rowCount;
      } else {
         var27 = var31.columnCount;
      }

      double[] var32 = new double[var27];
      double[] var33 = new double[var26];
      double[] var34 = new double[var25];
      boolean var12 = false;
      cT2.setIdentity();
      cT4.setIdentity();
      int var8 = var31.rowCount;
      int var9 = var31.columnCount;

      for (int var10 = 0; var10 < var26; var10++) {
         if (var8 > 1) {
            double var19 = 0.0;

            for (int var5 = 0; var5 < var8; var5++) {
               var19 += var31.matrix[var5 + var10][var10] * var31.matrix[var5 + var10][var10];
            }

            var19 = Math.sqrt(var19);
            if (var31.matrix[var10][var10] == 0.0) {
               var32[0] = var19;
            } else {
               var32[0] = var31.matrix[var10][var10] + copySign(var19, var31.matrix[var10][var10]);
            }

            for (int var39 = 1; var39 < var8; var39++) {
               var32[var39] = var31.matrix[var10 + var39][var10];
            }

            double var21 = 0.0;

            for (int var40 = 0; var40 < var8; var40++) {
               var21 += var32[var40] * var32[var40];
            }

            var21 = 2.0 / var21;

            for (int var6 = var10; var6 < var31.rowCount; var6++) {
               for (int var7 = var10; var7 < var31.rowCount; var7++) {
                  var29.matrix[var6][var7] = -var21 * var32[var6 - var10] * var32[var7 - var10];
               }
            }

            for (int var41 = var10; var41 < var31.rowCount; var41++) {
               var29.matrix[var41][var41]++;
            }

            double var23 = 0.0;

            for (int var42 = var10; var42 < var31.rowCount; var42++) {
               var23 += var29.matrix[var10][var42] * var31.matrix[var42][var10];
            }

            var31.matrix[var10][var10] = var23;

            for (int var54 = var10; var54 < var31.rowCount; var54++) {
               for (int var63 = var10 + 1; var63 < var31.columnCount; var63++) {
                  var28.matrix[var54][var63] = 0.0;

                  for (int var43 = var10; var43 < var31.columnCount; var43++) {
                     var28.matrix[var54][var63] = var28.matrix[var54][var63] + var29.matrix[var54][var43] * var31.matrix[var43][var63];
                  }
               }
            }

            for (int var55 = var10; var55 < var31.rowCount; var55++) {
               for (int var64 = var10 + 1; var64 < var31.columnCount; var64++) {
                  var31.matrix[var55][var64] = var28.matrix[var55][var64];
               }
            }

            for (int var56 = var10; var56 < var31.rowCount; var56++) {
               for (int var65 = 0; var65 < var31.columnCount; var65++) {
                  var28.matrix[var56][var65] = 0.0;

                  for (int var44 = var10; var44 < var31.columnCount; var44++) {
                     var28.matrix[var56][var65] = var28.matrix[var56][var65] + var29.matrix[var56][var44] * cT2.matrix[var44][var65];
                  }
               }
            }

            for (int var57 = var10; var57 < var31.rowCount; var57++) {
               for (int var66 = 0; var66 < var31.columnCount; var66++) {
                  cT2.matrix[var57][var66] = var28.matrix[var57][var66];
               }
            }

            var8--;
         }

         if (var9 > 2) {
            double var73 = 0.0;

            for (int var45 = 1; var45 < var9; var45++) {
               var73 += var31.matrix[var10][var10 + var45] * var31.matrix[var10][var10 + var45];
            }

            var73 = Math.sqrt(var73);
            if (var31.matrix[var10][var10 + 1] == 0.0) {
               var32[0] = var73;
            } else {
               var32[0] = var31.matrix[var10][var10 + 1] + copySign(var73, var31.matrix[var10][var10 + 1]);
            }

            for (int var46 = 1; var46 < var9 - 1; var46++) {
               var32[var46] = var31.matrix[var10][var10 + var46 + 1];
            }

            double var76 = 0.0;

            for (int var47 = 0; var47 < var9 - 1; var47++) {
               var76 += var32[var47] * var32[var47];
            }

            var76 = 2.0 / var76;

            for (int var58 = var10 + 1; var58 < var9; var58++) {
               for (int var67 = var10 + 1; var67 < var31.columnCount; var67++) {
                  var30.matrix[var58][var67] = -var76 * var32[var58 - var10 - 1] * var32[var67 - var10 - 1];
               }
            }

            for (int var48 = var10 + 1; var48 < var31.columnCount; var48++) {
               var30.matrix[var48][var48]++;
            }

            double var78 = 0.0;

            for (int var49 = var10; var49 < var31.columnCount; var49++) {
               var78 += var30.matrix[var49][var10 + 1] * var31.matrix[var10][var49];
            }

            var31.matrix[var10][var10 + 1] = var78;

            for (int var59 = var10 + 1; var59 < var31.rowCount; var59++) {
               for (int var68 = var10 + 1; var68 < var31.columnCount; var68++) {
                  var28.matrix[var59][var68] = 0.0;

                  for (int var50 = var10 + 1; var50 < var31.columnCount; var50++) {
                     var28.matrix[var59][var68] = var28.matrix[var59][var68] + var30.matrix[var50][var68] * var31.matrix[var59][var50];
                  }
               }
            }

            for (int var60 = var10 + 1; var60 < var31.rowCount; var60++) {
               for (int var69 = var10 + 1; var69 < var31.columnCount; var69++) {
                  var31.matrix[var60][var69] = var28.matrix[var60][var69];
               }
            }

            for (int var61 = 0; var61 < var31.rowCount; var61++) {
               for (int var70 = var10 + 1; var70 < var31.columnCount; var70++) {
                  var28.matrix[var61][var70] = 0.0;

                  for (int var51 = var10 + 1; var51 < var31.columnCount; var51++) {
                     var28.matrix[var61][var70] = var28.matrix[var61][var70] + var30.matrix[var51][var70] * cT4.matrix[var61][var51];
                  }
               }
            }

            for (int var62 = 0; var62 < var31.rowCount; var62++) {
               for (int var71 = var10 + 1; var71 < var31.columnCount; var71++) {
                  cT4.matrix[var62][var71] = var28.matrix[var62][var71];
               }
            }

            var9--;
         }
      }

      for (int var52 = 0; var52 < var26; var52++) {
         var33[var52] = var31.matrix[var52][var52];
      }

      for (int var53 = 0; var53 < var25; var53++) {
         var34[var53] = var31.matrix[var53][var53 + 1];
      }

      if (var31.rowCount == 2 && var31.columnCount == 2) {
         double[] var35 = new double[1];
         double[] var36 = new double[1];
         double[] var37 = new double[1];
         double[] var38 = new double[1];
         svd(var33[0], var34[0], var33[1], var33, var37, var35, var38, var36, 0);
         solveL(0, cT2, var35, var37);
         forwardSubstitute(0, cT4, var36, var38);
         return 2;
      } else {
         backSubstitute(0, var34.length - 1, var33, var34, cT2, cT4);
         return var33.length;
      }
   }

   static int svd(double double1, double double2, double double3, double[] arr4, double[] arr5, double[] arr6, double[] arr7, double[] arr8, int integer) {
      double var13 = 2.0;
      double var15 = 1.0;
      Tuple3f.getAxisNames();
      double var66 = arr4[0];
      double var64 = arr4[1];
      double var56 = 0.0;
      double var58 = 0.0;
      double var60 = 0.0;
      double var62 = 0.0;
      double var37 = 0.0;
      double var45 = double1;
      double var39 = Math.abs(var45);
      double var49 = double3;
      double var43 = Math.abs(double3);
      byte var19 = 1;
      boolean var22;
      if (var43 > var39) {
         var22 = true;
      } else {
         var22 = false;
      }

      if (var22) {
         var19 = 3;
         double var20 = var45;
         var45 = var49;
         var49 = var20;
         var20 = var39;
         var39 = var43;
         var43 = var20;
      }

      double var47 = double2;
      double var41 = Math.abs(var47);
      if (var41 == 0.0) {
         arr4[1] = var43;
         arr4[0] = var39;
         var56 = 1.0;
         var58 = 1.0;
         var60 = 0.0;
         var62 = 0.0;
      } else {
         boolean var53 = true;
         if (var41 > var39) {
            var19 = 2;
            if (var39 / var41 < 1.0E-10) {
               var53 = false;
               var66 = var41;
               if (var43 > 1.0) {
                  var64 = var39 / (var41 / var43);
               } else {
                  var64 = var39 / var41 * var43;
               }

               var56 = 1.0;
               var60 = var49 / var47;
               var62 = 1.0;
               var58 = var45 / var47;
            }
         }

         if (var53) {
            double var25 = var39 - var43;
            double var27;
            if (var25 == var39) {
               var27 = 1.0;
            } else {
               var27 = var25 / var39;
            }

            double var29 = var47 / var45;
            double var35 = 2.0 - var27;
            double var51 = var29 * var29;
            double var54 = var35 * var35;
            double var33 = Math.sqrt(var54 + var51);
            double var31;
            if (var27 == 0.0) {
               var31 = Math.abs(var29);
            } else {
               var31 = Math.sqrt(var27 * var27 + var51);
            }

            double var23 = (var33 + var31) * 0.5;
            if (var41 > var39) {
               var19 = 2;
               if (var39 / var41 < 1.0E-10) {
                  var53 = false;
                  var66 = var41;
                  if (var43 > 1.0) {
                     var64 = var39 / (var41 / var43);
                  } else {
                     var64 = var39 / var41 * var43;
                  }

                  var56 = 1.0;
                  var60 = var49 / var47;
                  var62 = 1.0;
                  var58 = var45 / var47;
               }
            }

            if (var53) {
               var25 = var39 - var43;
               if (var25 == var39) {
                  var27 = 1.0;
               } else {
                  var27 = var25 / var39;
               }

               var29 = var47 / var45;
               var35 = 2.0 - var27;
               var51 = var29 * var29;
               var54 = var35 * var35;
               var33 = Math.sqrt(var54 + var51);
               if (var27 == 0.0) {
                  var31 = Math.abs(var29);
               } else {
                  var31 = Math.sqrt(var27 * var27 + var51);
               }

               var23 = (var33 + var31) * 0.5;
               var64 = var43 / var23;
               var66 = var39 * var23;
               if (var51 == 0.0) {
                  if (var27 == 0.0) {
                     var35 = copySign(var13, var45) * copySign(var15, var47);
                  } else {
                     var35 = var47 / copySign(var25, var45) + var29 / var35;
                  }
               } else {
                  var35 = (var29 / (var33 + var35) + var29 / (var31 + var27)) * (var23 + 1.0);
               }

               var27 = Math.sqrt(var35 * var35 + 4.0);
               var58 = 2.0 / var27;
               var62 = var35 / var27;
               var56 = (var58 + var62 * var29) / var23;
               var60 = var49 / var45 * var62 / var23;
            }
         }

         if (var22) {
            arr6[0] = var62;
            arr5[0] = var58;
            arr8[0] = var60;
            arr7[0] = var56;
         } else {
            arr6[0] = var56;
            arr5[0] = var60;
            arr8[0] = var58;
            arr7[0] = var62;
         }

         if (var19 == 1) {
            var37 = copySign(var15, arr8[0]) * copySign(var15, arr6[0]) * copySign(var15, double1);
         }

         if (var19 == 2) {
            var37 = copySign(var15, arr7[0]) * copySign(var15, arr6[0]) * copySign(var15, double2);
         }

         if (var19 == 3) {
            var37 = copySign(var15, arr7[0]) * copySign(var15, arr5[0]) * copySign(var15, double3);
         }

         arr4[integer] = copySign(var66, var37);
         double var17 = var37 * copySign(var15, double1) * copySign(var15, double3);
         arr4[integer + 1] = copySign(var64, var17);
      }

      return 0;
   }

   public final void set(Matrix3d cV) {
      if (this.rowCount < 3 || this.columnCount < 3) {
         this.matrix = new double[3][3];
         this.rowCount = 3;
         this.columnCount = 3;
      }

      this.matrix[0][0] = cV.m00;
      this.matrix[0][1] = cV.m01;
      this.matrix[0][2] = cV.m02;
      this.matrix[1][0] = cV.m10;
      this.matrix[1][1] = cV.m11;
      this.matrix[1][2] = cV.m12;
      this.matrix[2][0] = cV.m20_old;
      this.matrix[2][1] = cV.m20;
      this.matrix[2][2] = cV.m22;

      for (int var3 = 3; var3 < this.rowCount; var3++) {
         for (int var4 = 3; var4 < this.columnCount; var4++) {
            this.matrix[var3][var4] = 0.0;
         }
      }
   }

   public GMatrix(GMatrix cT) {
      this.rowCount = cT.rowCount;
      Tuple3f.getAxisNames();
      this.columnCount = cT.columnCount;
      this.matrix = new double[this.rowCount][this.columnCount];

      for (int var3 = 0; var3 < this.rowCount; var3++) {
         for (int var4 = 0; var4 < this.columnCount; var4++) {
            this.matrix[var3][var4] = cT.matrix[var3][var4];
         }
      }
   }

   public final double get() {
      int var3;
      if (this.rowCount < this.columnCount) {
         var3 = this.rowCount;
      } else {
         var3 = this.columnCount;
      }

      double var4 = 0.0;

      for (int var2 = 0; var2 < var3; var2++) {
         var4 += this.matrix[var2][var2];
      }

      return var4;
   }

   public GMatrix(int integer1, int integer2, double[] arr) {
      Tuple3f.getAxisNames();
      this.matrix = new double[integer1][integer2];
      this.rowCount = integer1;
      this.columnCount = integer2;

      for (int var5 = 0; var5 < integer1; var5++) {
         for (int var6 = 0; var6 < integer2; var6++) {
            this.matrix[var5][var6] = arr[var5 * integer2 + var6];
         }
      }
   }

   public final void setRotation(Matrix4d cX) {
      if (this.rowCount < 4 || this.columnCount < 4) {
         this.matrix = new double[4][4];
         this.rowCount = 4;
         this.columnCount = 4;
      }

      this.matrix[0][0] = cX.m00;
      this.matrix[0][1] = cX.m10;
      this.matrix[0][2] = cX.m20;
      this.matrix[0][3] = cX.m30;
      this.matrix[1][0] = cX.m01;
      this.matrix[1][1] = cX.m11;
      this.matrix[1][2] = cX.m21;
      this.matrix[1][3] = cX.m31;
      this.matrix[2][0] = cX.m02;
      this.matrix[2][1] = cX.m12;
      this.matrix[2][2] = cX.m22;
      this.matrix[2][3] = cX.m32;
      this.matrix[3][0] = cX.m03;
      this.matrix[3][1] = cX.m13;
      this.matrix[3][2] = cX.m23;
      this.matrix[3][3] = cX.m33;

      for (int var3 = 4; var3 < this.rowCount; var3++) {
         for (int var4 = 4; var4 < this.columnCount; var4++) {
            this.matrix[var3][var4] = 0.0;
         }
      }
   }

   @Override
   public String toString() {
      Tuple3f.getAxisNames();
      StringBuffer var2 = new StringBuffer(this.rowCount * this.columnCount * 8);

      for (int var3 = 0; var3 < this.rowCount; var3++) {
         for (int var4 = 0; var4 < this.columnCount; var4++) {
            var2.append(this.matrix[var3][var4]).append(" ");
         }

         var2.append("\n");
      }

      return var2.toString();
   }

   static double hypot(double double1, double double2) {
      return double1 > double2 ? double1 : double2;
   }

   @Override
   public int hashCode() {
      long var2 = 1L;
      Tuple3f.getAxisNames();
      var2 = VecMathHash.hash(var2, this.rowCount);
      var2 = VecMathHash.hash(var2, this.columnCount);

      for (int var4 = 0; var4 < this.rowCount; var4++) {
         for (int var5 = 0; var5 < this.columnCount; var5++) {
            var2 = VecMathHash.hash(var2, this.matrix[var4][var5]);
         }
      }

      return VecMathHash.toInt(var2);
   }

   private static void solveLU(int integer1, int integer2, GMatrix cT3, double[] arr4, double[] arr5, GMatrix cT6, GMatrix cT7) {
      Tuple3f.getAxisNames();

      for (int var8 = 0; var8 < cT3.columnCount; var8++) {
         double var9 = cT3.matrix[integer1][var8];
         cT3.matrix[integer1][var8] = arr4[0] * var9 - arr5[0] * cT3.matrix[integer2][var8];
         cT3.matrix[integer2][var8] = arr5[0] * var9 + arr4[0] * cT3.matrix[integer2][var8];
      }

      System.out.println("\nm=");
      invert(cT7);
      System.out.println("\nu=");
      invert(cT6);
      cT7.m_do(cT6, cT7);
      System.out.println("\nt*m=");
      invert(cT7);
   }

   private static void backSubstituteLUP(double[] arr1, double[] arr2, int integer, GMatrix cT) {
      double[] var11 = new double[1];
      Tuple3f.getAxisNames();
      double[] var12 = new double[1];
      GMatrix var14 = new GMatrix(cT.rowCount, cT.columnCount);
      GMatrix var15 = new GMatrix(cT.rowCount, cT.columnCount);
      double var5 = arr2[integer];
      double var7 = arr1[integer];

      int var13;
      for (var13 = integer; var13 > 0; var13--) {
         double var9 = householderPivot(var5, var7, var12, var11);
         var5 = -arr2[var13 - 1] * var12[0];
         var7 = arr1[var13 - 1];
         arr1[var13] = var9;
         arr2[var13 - 1] = arr2[var13 - 1] * var11[0];
         solve(var13, integer + 1, cT, var11, var12, var14, var15);
      }

      arr1[var13 + 1] = householderPivot(var5, var7, var12, var11);
      solve(var13, integer + 1, cT, var11, var12, var14, var15);
   }

   public final void setScale(double double1) {
      int var6;
      if (this.rowCount < this.columnCount) {
         var6 = this.rowCount;
      } else {
         var6 = this.columnCount;
      }

      for (int var4 = 0; var4 < this.rowCount; var4++) {
         for (int var5 = 0; var5 < this.columnCount; var5++) {
            this.matrix[var4][var5] = 0.0;
         }
      }

      for (int var7 = 0; var7 < var6; var7++) {
         this.matrix[var7][var7] = double1;
      }
   }

   public final void getRotation(Matrix4d cX) {
      if (this.rowCount >= 4 && this.columnCount >= 4) {
         cX.m00 = this.matrix[0][0];
         cX.m10 = this.matrix[0][1];
         cX.m20 = this.matrix[0][2];
         cX.m30 = this.matrix[0][3];
         cX.m01 = this.matrix[1][0];
         cX.m11 = this.matrix[1][1];
         cX.m21 = this.matrix[1][2];
         cX.m31 = this.matrix[1][3];
         cX.m02 = this.matrix[2][0];
         cX.m12 = this.matrix[2][1];
         cX.m22 = this.matrix[2][2];
         cX.m32 = this.matrix[2][3];
         cX.m03 = this.matrix[3][0];
         cX.m13 = this.matrix[3][1];
         cX.m23 = this.matrix[3][2];
         cX.m33 = this.matrix[3][3];
      } else {
         cX.invert();
         if (this.columnCount > 0) {
            if (this.rowCount > 0) {
               cX.m00 = this.matrix[0][0];
               if (this.rowCount > 1) {
                  cX.m01 = this.matrix[1][0];
                  if (this.rowCount > 2) {
                     cX.m02 = this.matrix[2][0];
                     if (this.rowCount > 3) {
                        cX.m03 = this.matrix[3][0];
                     }
                  }
               }
            }

            if (this.columnCount > 1) {
               if (this.rowCount > 0) {
                  cX.m10 = this.matrix[0][1];
                  if (this.rowCount > 1) {
                     cX.m11 = this.matrix[1][1];
                     if (this.rowCount > 2) {
                        cX.m12 = this.matrix[2][1];
                        if (this.rowCount > 3) {
                           cX.m13 = this.matrix[3][1];
                        }
                     }
                  }
               }

               if (this.columnCount > 2) {
                  if (this.rowCount > 0) {
                     cX.m20 = this.matrix[0][2];
                     if (this.rowCount > 1) {
                        cX.m21 = this.matrix[1][2];
                        if (this.rowCount > 2) {
                           cX.m22 = this.matrix[2][2];
                           if (this.rowCount > 3) {
                              cX.m23 = this.matrix[3][2];
                           }
                        }
                     }
                  }

                  if (this.columnCount > 3 && this.rowCount > 0) {
                     cX.m30 = this.matrix[0][3];
                     if (this.rowCount > 1) {
                        cX.m31 = this.matrix[1][3];
                        if (this.rowCount > 2) {
                           cX.m32 = this.matrix[2][3];
                           if (this.rowCount > 3) {
                              cX.m33 = this.matrix[3][3];
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static void solveL(int integer, GMatrix cT, double[] arr3, double[] arr4) {
      Tuple3f.getAxisNames();

      for (int var5 = 0; var5 < cT.columnCount; var5++) {
         double var6 = cT.matrix[integer][var5];
         cT.matrix[integer][var5] = arr3[0] * var6 + arr4[0] * cT.matrix[integer + 1][var5];
         cT.matrix[integer + 1][var5] = -arr4[0] * var6 + arr3[0] * cT.matrix[integer + 1][var5];
      }
   }

   private static void transform(double[] arr1, double[] arr2, int integer, GMatrix cT) {
      double[] var11 = new double[1];
      Tuple3f.getAxisNames();
      double[] var12 = new double[1];
      GMatrix var14 = new GMatrix(cT.rowCount, cT.columnCount);
      GMatrix var15 = new GMatrix(cT.rowCount, cT.columnCount);
      double var7 = arr2[integer];
      double var5 = arr1[integer + 1];

      int var13;
      for (var13 = integer; var13 < cT.columnCount - 2; var13++) {
         double var9 = householderPivot(var5, var7, var12, var11);
         var7 = -arr2[var13 + 1] * var12[0];
         var5 = arr1[var13 + 2];
         arr1[var13 + 1] = var9;
         arr2[var13 + 1] = arr2[var13 + 1] * var11[0];
         solveLU(integer, var13 + 1, cT, var11, var12, var14, var15);
      }

      arr1[var13 + 1] = householderPivot(var5, var7, var12, var11);
      solveLU(integer, var13 + 1, cT, var11, var12, var14, var15);
   }

   private static void solve(int integer1, int integer2, GMatrix cT3, double[] arr4, double[] arr5, GMatrix cT6, GMatrix cT7) {
      Tuple3f.getAxisNames();

      for (int var8 = 0; var8 < cT3.rowCount; var8++) {
         double var9 = cT3.matrix[var8][integer1];
         cT3.matrix[var8][integer1] = arr4[0] * var9 - arr5[0] * cT3.matrix[var8][integer2];
         cT3.matrix[var8][integer2] = arr5[0] * var9 + arr4[0] * cT3.matrix[var8][integer2];
      }

      System.out.println("topr    =" + integer1);
      System.out.println("bottomr =" + integer2);
      System.out.println("cosr =" + arr4[0]);
      System.out.println("sinr =" + arr5[0]);
      System.out.println("\nm =");
      invert(cT7);
      System.out.println("\nv =");
      invert(cT6);
      cT7.m_do(cT7, cT6);
      System.out.println("\nt*m =");
      invert(cT7);
   }

   private static void copyArray(double[] arr1, double[] arr2) {
      System.out.println("\ns =" + arr1[0] + " " + arr1[1] + " " + arr1[2]);
      System.out.println("e =" + arr2[0] + " " + arr2[1]);
   }

   public final void setIdentity() {
      Tuple3f.getAxisNames();

      for (int var2 = 0; var2 < this.rowCount; var2++) {
         for (int var3 = 0; var3 < this.columnCount; var3++) {
            this.matrix[var2][var3] = 0.0;
         }
      }

      int var4;
      if (this.rowCount < this.columnCount) {
         var4 = this.rowCount;
      } else {
         var4 = this.columnCount;
      }

      for (int var5 = 0; var5 < var4; var5++) {
         this.matrix[var5][var5] = 1.0;
      }
   }

   public final void setColumn(int integer, GVector cU) {
      if (cU.getSize() < this.columnCount) {
         cU.resize(this.columnCount);
      }

      for (int var4 = 0; var4 < this.columnCount; var4++) {
         cU.values[var4] = this.matrix[integer][var4];
      }
   }

   public final void getSubMatrix(int integer1, int integer2, int integer3, int integer4, int integer5, int integer6, GMatrix cT) {
      if (this != cT) {
         for (int var9 = 0; var9 < integer3; var9++) {
            for (int var10 = 0; var10 < integer4; var10++) {
               cT.matrix[integer5 + var9][integer6 + var10] = this.matrix[integer1 + var9][integer2 + var10];
            }
         }
      } else {
         double[][] var11 = new double[integer3][integer4];

         for (int var12 = 0; var12 < integer3; var12++) {
            for (int var14 = 0; var14 < integer4; var14++) {
               var11[var12][var14] = this.matrix[integer1 + var12][integer2 + var14];
            }
         }

         for (int var13 = 0; var13 < integer3; var13++) {
            for (int var15 = 0; var15 < integer4; var15++) {
               cT.matrix[integer5 + var13][integer6 + var15] = var11[var13][var15];
            }
         }
      }
   }

   @Override
   public boolean equals(Object object) {
      try {
         GMatrix var3 = (GMatrix)object;
         if (this.rowCount == var3.rowCount && this.columnCount == var3.columnCount) {
            for (int var4 = 0; var4 < this.rowCount; var4++) {
               for (int var5 = 0; var5 < this.columnCount; var5++) {
                  if (this.matrix[var4][var5] != var3.matrix[var4][var5]) {
                     return false;
                  }
               }
            }

            return true;
         } else {
            return false;
         }
      } catch (ClassCastException var6) {
         return false;
      } catch (NullPointerException var7) {
         return false;
      }
   }

   public final void mulTransposeRight(GMatrix cT1, GMatrix cT2) {
      if (cT1.columnCount == cT2.columnCount && this.columnCount == cT2.rowCount && this.rowCount == cT1.rowCount) {
         if (cT1 != this && cT2 != this) {
            for (int var8 = 0; var8 < this.rowCount; var8++) {
               for (int var9 = 0; var9 < this.columnCount; var9++) {
                  this.matrix[var8][var9] = 0.0;

                  for (int var10 = 0; var10 < cT1.columnCount; var10++) {
                     this.matrix[var8][var9] = this.matrix[var8][var9] + cT1.matrix[var8][var10] * cT2.matrix[var9][var10];
                  }
               }
            }
         } else {
            double[][] var7 = new double[this.rowCount][this.columnCount];

            for (int var4 = 0; var4 < this.rowCount; var4++) {
               for (int var5 = 0; var5 < this.columnCount; var5++) {
                  var7[var4][var5] = 0.0;

                  for (int var6 = 0; var6 < cT1.columnCount; var6++) {
                     var7[var4][var5] = var7[var4][var5] + cT1.matrix[var4][var6] * cT2.matrix[var5][var6];
                  }
               }
            }

            this.matrix = var7;
         }
      } else {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GMatrix15"));
      }
   }

   public final void multiply(GMatrix cT1, GMatrix cT2) {
      if (cT2.rowCount != cT1.rowCount) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GMatrix10"));
      }

      if (cT2.columnCount != cT1.columnCount) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GMatrix11"));
      }

      if (this.rowCount == cT1.rowCount && this.columnCount == cT1.columnCount) {
         for (int var4 = 0; var4 < this.rowCount; var4++) {
            for (int var5 = 0; var5 < this.columnCount; var5++) {
               this.matrix[var4][var5] = cT1.matrix[var4][var5] - cT2.matrix[var4][var5];
            }
         }
      } else {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GMatrix12"));
      }
   }

   public final void identityMinus() {
      Tuple3f.getAxisNames();

      for (int var2 = 0; var2 < this.rowCount; var2++) {
         for (int var3 = 0; var3 < this.columnCount; var3++) {
            this.matrix[var2][var3] = 0.0;
         }
      }
   }

   static double copySign(double double1, double double2) {
      double var4 = double1 >= 0.0 ? double1 : -double1;
      return double2 >= 0.0 ? var4 : -var4;
   }

   @Override
   public Object clone() {
      Tuple3f.getAxisNames();
      GMatrix var2 = null;

      try {
         var2 = (GMatrix)super.clone();
      } catch (CloneNotSupportedException var5) {
         throw new InternalError();
      }

      var2.matrix = new double[this.rowCount][this.columnCount];

      for (int var3 = 0; var3 < this.rowCount; var3++) {
         for (int var4 = 0; var4 < this.columnCount; var4++) {
            var2.matrix[var3][var4] = this.matrix[var3][var4];
         }
      }

      return var2;
   }

   private static void invert(GMatrix cT) {
      Tuple3f.getAxisNames();

      for (int var2 = 0; var2 < cT.rowCount; var2++) {
         for (int var3 = 0; var3 < cT.columnCount; var3++) {
            if (Math.abs(cT.matrix[var2][var3]) < 1.0E-10) {
               System.out.print(" 0.0     ");
            } else {
               System.out.print(" " + cT.matrix[var2][var3]);
            }
         }

         System.out.print("\n");
      }
   }

   final void m_int(GMatrix cT) {
      int var3 = cT.rowCount * cT.columnCount;
      Tuple3f.getAxisNames();
      double[] var4 = new double[var3];
      double[] var5 = new double[var3];
      int[] var6 = new int[cT.rowCount];
      int[] var7 = new int[1];
      if (cT.rowCount != cT.columnCount) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GMatrix22"));
      }

      for (int var8 = 0; var8 < this.rowCount; var8++) {
         for (int var9 = 0; var9 < this.columnCount; var9++) {
            var4[var8 * this.columnCount + var9] = cT.matrix[var8][var9];
         }
      }

      if (!solve(cT.rowCount, var4, var6, var7)) {
         throw new OptiFineConfigurationException(VecMathI18n.getMessage("GMatrix21"));
      }

      for (int var10 = 0; var10 < var3; var10++) {
         var5[var10] = 0.0;
      }

      for (int var11 = 0; var11 < this.columnCount; var11++) {
         var5[var11 + var11 * this.columnCount] = 1.0;
      }

      validateSolve(cT.rowCount, var4, var6, var5);

      for (int var12 = 0; var12 < this.rowCount; var12++) {
         for (int var13 = 0; var13 < this.columnCount; var13++) {
            this.matrix[var12][var13] = var5[var12 * this.columnCount + var13];
         }
      }
   }

   public final void setColumn(int integer, double[] arr) {
      Tuple3f.getAxisNames();

      for (int var4 = 0; var4 < this.rowCount; var4++) {
         arr[var4] = this.matrix[var4][integer];
      }
   }

   public final void setRows(GVector cU1, GVector cU2) {
      if (this.rowCount < cU1.getSize()) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GMatrix2"));
      }

      if (this.columnCount < cU2.getSize()) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GMatrix3"));
      }

      for (int var4 = 0; var4 < cU1.getSize(); var4++) {
         for (int var5 = 0; var5 < cU2.getSize(); var5++) {
            this.matrix[var4][var5] = cU1.values[var4] * cU2.values[var5];
         }
      }
   }

   public final void negate() {
      this.m_int(this);
   }

   public GMatrix(int integer1, int integer2) {
      this.matrix = new double[integer1][integer2];
      Tuple3f.getAxisNames();
      this.rowCount = integer1;
      this.columnCount = integer2;

      for (int var4 = 0; var4 < integer1; var4++) {
         for (int var5 = 0; var5 < integer2; var5++) {
            this.matrix[var4][var5] = 0.0;
         }
      }

      int var6;
      if (integer1 < integer2) {
         var6 = integer1;
      } else {
         var6 = integer2;
      }

      for (int var7 = 0; var7 < var6; var7++) {
         this.matrix[var7][var7] = 1.0;
      }
   }

   static double atan2(double double1, double double2) {
      return double1 < double2 ? double1 : double2;
   }

   static void validateSolve(int integer, double[] arr2, int[] arr, double[] arr4) {
      Tuple3f.getAxisNames();
      byte var10 = 0;

      for (int var9 = 0; var9 < integer; var9++) {
         int var11 = var9;
         int var6 = -1;

         for (int var5 = 0; var5 < integer; var5++) {
            int var7 = arr[var10 + var5];
            double var16 = arr4[var11 + integer * var7];
            arr4[var11 + integer * var7] = arr4[var11 + integer * var5];
            if (var6 >= 0) {
               int var12 = var5 * integer;

               for (int var8 = var6; var8 <= var5 - 1; var8++) {
                  var16 -= arr2[var12 + var8] * arr4[var11 + integer * var8];
               }
            } else if (var16 != 0.0) {
               var6 = var5;
            }

            arr4[var11 + integer * var5] = var16;
         }

         for (int var18 = 0; var18 < integer; var18++) {
            int var13 = integer - 1 - var18;
            int var20 = integer * var13;
            double var14 = 0.0;

            for (int var19 = 1; var19 <= var18; var19++) {
               var14 += arr2[var20 + integer - var19] * arr4[var11 + integer * (integer - var19)];
            }

            arr4[var11 + integer * var13] = (arr4[var11 + integer * var13] - var14) / arr2[var20 + var13];
         }
      }
   }

   public final void solve(int integer, double[] arr) {
      Tuple3f.getAxisNames();

      for (int var4 = 0; var4 < this.columnCount; var4++) {
         arr[var4] = this.matrix[integer][var4];
      }
   }

   public final void setElement(int integer1, int integer2, double double3) {
      this.matrix[integer1][integer2] = double3;
   }

   public final void get(Matrix3f cW) {
      if (this.rowCount >= 3 && this.columnCount >= 3) {
         cW.m00 = (float)this.matrix[0][0];
         cW.m01 = (float)this.matrix[0][1];
         cW.m02 = (float)this.matrix[0][2];
         cW.m10 = (float)this.matrix[1][0];
         cW.m11 = (float)this.matrix[1][1];
         cW.m12 = (float)this.matrix[1][2];
         cW.m20 = (float)this.matrix[2][0];
         cW.m21 = (float)this.matrix[2][1];
         cW.m22 = (float)this.matrix[2][2];
      } else {
         cW.identity();
         if (this.columnCount > 0) {
            if (this.rowCount > 0) {
               cW.m00 = (float)this.matrix[0][0];
               if (this.rowCount > 1) {
                  cW.m10 = (float)this.matrix[1][0];
                  if (this.rowCount > 2) {
                     cW.m20 = (float)this.matrix[2][0];
                  }
               }
            }

            if (this.columnCount > 1) {
               if (this.rowCount > 0) {
                  cW.m01 = (float)this.matrix[0][1];
                  if (this.rowCount > 1) {
                     cW.m11 = (float)this.matrix[1][1];
                     if (this.rowCount > 2) {
                        cW.m21 = (float)this.matrix[2][1];
                     }
                  }
               }

               if (this.columnCount > 2 && this.rowCount > 0) {
                  cW.m02 = (float)this.matrix[0][2];
                  if (this.rowCount > 1) {
                     cW.m12 = (float)this.matrix[1][2];
                     if (this.rowCount > 2) {
                        cW.m22 = (float)this.matrix[2][2];
                     }
                  }
               }
            }
         }
      }
   }

   public final void copy(GMatrix cT) {
      if (this.rowCount < cT.rowCount || this.columnCount < cT.columnCount) {
         this.rowCount = cT.rowCount;
         this.columnCount = cT.columnCount;
         this.matrix = new double[this.rowCount][this.columnCount];
      }

      for (int var3 = 0; var3 < Math.min(this.rowCount, cT.rowCount); var3++) {
         for (int var4 = 0; var4 < Math.min(this.columnCount, cT.columnCount); var4++) {
            this.matrix[var3][var4] = cT.matrix[var3][var4];
         }
      }

      for (int var5 = cT.rowCount; var5 < this.rowCount; var5++) {
         for (int var6 = cT.columnCount; var6 < this.columnCount; var6++) {
            this.matrix[var5][var6] = 0.0;
         }
      }
   }

   private static void mul(GMatrix cT1, GMatrix cT2, GMatrix cT3) {
      GMatrix var3 = new GMatrix(cT1.columnCount, cT1.rowCount);
      var3.m_do(cT2, var3);
      var3.m_do(var3, cT3);
      System.out.println("\n m = \n" + toString(var3));
   }

   public final void transpose(GMatrix cT) {
      int var5;
      if (this.columnCount < cT.columnCount) {
         var5 = this.columnCount;
      } else {
         var5 = cT.columnCount;
      }

      int var6;
      if (this.rowCount < cT.rowCount) {
         var6 = this.rowCount;
      } else {
         var6 = cT.rowCount;
      }

      for (int var3 = 0; var3 < var6; var3++) {
         for (int var4 = 0; var4 < var5; var4++) {
            cT.matrix[var3][var4] = this.matrix[var3][var4];
         }
      }

      for (int var7 = var6; var7 < cT.rowCount; var7++) {
         for (int var9 = 0; var9 < cT.columnCount; var9++) {
            cT.matrix[var7][var9] = 0.0;
         }
      }

      for (int var10 = var5; var10 < cT.columnCount; var10++) {
         for (int var8 = 0; var8 < var6; var8++) {
            cT.matrix[var8][var10] = 0.0;
         }
      }
   }

   static void backSubstitute(int integer1, int integer2, double[] arr3, double[] arr4, GMatrix cT5, GMatrix cT6) {
      Tuple3f.getAxisNames();
      double[] var25 = new double[1];
      double[] var26 = new double[1];
      double[] var27 = new double[1];
      double[] var28 = new double[1];
      new GMatrix(cT5.columnCount, cT6.rowCount);
      byte var30 = 2;
      double var31 = 4.89E-15;
      double var33 = 1.0;
      double var35 = -1.0;
      boolean var12 = false;
      double var21 = 0.0;
      double var23 = 0.0;

      for (int var9 = 0; var9 < 2 && !var12; var9++) {
         int var7;
         for (var7 = integer1; var7 <= integer2; var7++) {
            if (var7 == integer1) {
               int var11;
               if (arr4.length == arr3.length) {
                  var11 = integer2;
               } else {
                  var11 = integer2 + 1;
               }

               double var13 = atan2(arr3[var11 - 1], arr4[integer2], arr3[var11]);
               var21 = (Math.abs(arr3[var7]) - var13) * (copySign(var33, arr3[var7]) + var13 / arr3[var7]);
               var23 = arr4[var7];
            }

            double var15 = householderPivot(var21, var23, var28, var26);
            if (var7 != integer1) {
               arr4[var7 - 1] = var15;
            }

            var21 = var26[0] * arr3[var7] + var28[0] * arr4[var7];
            arr4[var7] = var26[0] * arr4[var7] - var28[0] * arr3[var7];
            var23 = var28[0] * arr3[var7 + 1];
            arr3[var7 + 1] = var26[0] * arr3[var7 + 1];
            forwardSubstitute(var7, cT6, var26, var28);
            var15 = householderPivot(var21, var23, var27, var25);
            arr3[var7] = var15;
            var21 = var25[0] * arr4[var7] + var27[0] * arr3[var7 + 1];
            arr3[var7 + 1] = var25[0] * arr3[var7 + 1] - var27[0] * arr4[var7];
            if (var7 < integer2) {
               var23 = var27[0] * arr4[var7 + 1];
               arr4[var7 + 1] = var25[0] * arr4[var7 + 1];
            }

            solveL(var7, cT5, var25, var27);
         }

         if (arr3.length == arr4.length) {
            double var39 = householderPivot(var21, var23, var28, var26);
            var21 = var26[0] * arr3[var7] + var28[0] * arr4[var7];
            arr4[var7] = var26[0] * arr4[var7] - var28[0] * arr3[var7];
            arr3[var7 + 1] = var26[0] * arr3[var7 + 1];
            forwardSubstitute(var7, cT6, var26, var28);
         }

         while (integer2 - integer1 > 1 && Math.abs(arr4[integer2]) < 4.89E-15) {
            integer2--;
         }

         for (int var10 = integer2 - 2; var10 > integer1; var10--) {
            if (Math.abs(arr4[var10]) < 4.89E-15) {
               backSubstitute(var10 + 1, integer2, arr3, arr4, cT5, cT6);
               integer2 = var10 - 1;

               while (integer2 - integer1 > 1 && Math.abs(arr4[integer2]) < 4.89E-15) {
                  integer2--;
               }
            }
         }

         if (integer2 - integer1 <= 1 && Math.abs(arr4[integer1 + 1]) < 4.89E-15) {
            var12 = true;
         }
      }

      if (Math.abs(arr4[1]) < 4.89E-15) {
         svd(arr3[integer1], arr4[integer1], arr3[integer1 + 1], arr3, var27, var25, var28, var26, 0);
         arr4[integer1] = 0.0;
         arr4[integer1 + 1] = 0.0;
      }

      int var37 = integer1;
      solveL(var37, cT5, var25, var27);
      forwardSubstitute(var37, cT6, var26, var28);
   }

   public final void m_int(int integer, GVector cU) {
      Tuple3f.getAxisNames();

      for (int var4 = 0; var4 < this.columnCount; var4++) {
         this.matrix[integer][var4] = cU.values[var4];
      }
   }

   static double householderPivot(double double1, double double2, double[] arr3, double[] arr4) {
      double var26 = 2.002083095183101E-146;
      Tuple3f.getAxisNames();
      double var28 = 4.994797680505588E145;
      double var12;
      double var14;
      double var24;
      if (double2 == 0.0) {
         var12 = 1.0;
         var14 = 0.0;
         var24 = double1;
      } else if (double1 == 0.0) {
         var12 = 0.0;
         var14 = 1.0;
         var24 = double2;
      } else {
         double var20 = double1;
         double var22 = double2;
         double var17 = hypot(Math.abs(var20), Math.abs(var22));
         if (var17 >= 4.994797680505588E145) {
            int var31 = 0;

            while (var17 >= 4.994797680505588E145) {
               var31++;
               var20 *= 2.002083095183101E-146;
               var22 *= 2.002083095183101E-146;
               var17 = hypot(Math.abs(var20), Math.abs(var22));
            }

            var24 = Math.sqrt(var20 * var20 + var22 * var22);
            var12 = var20 / var24;
            var14 = var22 / var24;

            for (int var30 = 1; var30 <= var31; var30++) {
               var24 *= 4.994797680505588E145;
            }
         } else if (!(var17 <= 2.002083095183101E-146)) {
            var24 = Math.sqrt(var20 * var20 + var22 * var22);
            var12 = var20 / var24;
            var14 = var22 / var24;
         } else {
            int var19 = 0;

            while (var17 <= 2.002083095183101E-146) {
               var19++;
               var20 *= 4.994797680505588E145;
               var22 *= 4.994797680505588E145;
               var17 = hypot(Math.abs(var20), Math.abs(var22));
            }

            var24 = Math.sqrt(var20 * var20 + var22 * var22);
            var12 = var20 / var24;
            var14 = var22 / var24;

            for (int var16 = 1; var16 <= var19; var16++) {
               var24 *= 2.002083095183101E-146;
            }
         }

         if (Math.abs(double1) > Math.abs(double2) && var12 < 0.0) {
            var12 = -var12;
            var14 = -var14;
            var24 = -var24;
         }
      }

      arr3[0] = var14;
      arr4[0] = var12;
      return var24;
   }

   static double atan2(double double1, double double2, double double3) {
      Tuple3f.getAxisNames();
      double var17 = Math.abs(double1);
      double var19 = Math.abs(double2);
      double var21 = Math.abs(double3);
      double var11 = atan2(var17, var21);
      double var13 = hypot(var17, var21);
      double var29;
      if (var11 == 0.0) {
         var29 = 0.0;
         if (var13 != 0.0) {
            double var36 = atan2(var13, var19) / hypot(var13, var19);
         }
      } else if (var19 < var13) {
         double var23 = var11 / var13 + 1.0;
         double var25 = (var13 - var11) / var13;
         double var31 = var19 / var13;
         double var27 = var31 * var31;
         double var15 = 2.0 / (Math.sqrt(var23 * var23 + var27) + Math.sqrt(var25 * var25 + var27));
         var29 = var11 * var15;
      } else {
         double var36 = var13 / var19;
         if (var36 == 0.0) {
            var29 = var11 * var13 / var19;
         } else {
            double var34 = var11 / var13 + 1.0;
            double var35 = (var13 - var11) / var13;
            double var32 = var34 * var36;
            double var9 = var35 * var36;
            double var33 = 1.0 / (Math.sqrt(var32 * var32 + 1.0) + Math.sqrt(var9 * var9 + 1.0));
            var29 = var11 * var33 * var36;
            var29 += var29;
         }
      }

      return var29;
   }

   public final int getNumRows() {
      return this.columnCount;
   }

   public final void inPlaceTranspose() {
      if (this.rowCount != this.columnCount) {
         int var2 = this.rowCount;
         this.rowCount = this.columnCount;
         this.columnCount = var2;
         double[][] var4 = new double[this.rowCount][this.columnCount];

         for (int var6 = 0; var6 < this.rowCount; var6++) {
            for (int var3 = 0; var3 < this.columnCount; var3++) {
               var4[var6][var3] = this.matrix[var3][var6];
            }
         }

         this.matrix = var4;
      } else {
         for (int var7 = 0; var7 < this.rowCount; var7++) {
            for (int var8 = 0; var8 < var7; var8++) {
               double var9 = this.matrix[var7][var8];
               this.matrix[var7][var8] = this.matrix[var8][var7];
               this.matrix[var8][var7] = var9;
            }
         }
      }
   }

   public final double getElement(int integer1, int integer2) {
      return this.matrix[integer1][integer2];
   }

   public final void get(Matrix3d cV) {
      if (this.rowCount >= 3 && this.columnCount >= 3) {
         cV.m00 = this.matrix[0][0];
         cV.m01 = this.matrix[0][1];
         cV.m02 = this.matrix[0][2];
         cV.m10 = this.matrix[1][0];
         cV.m11 = this.matrix[1][1];
         cV.m12 = this.matrix[1][2];
         cV.m20_old = this.matrix[2][0];
         cV.m20 = this.matrix[2][1];
         cV.m22 = this.matrix[2][2];
      } else {
         cV.negate();
         if (this.columnCount > 0) {
            if (this.rowCount > 0) {
               cV.m00 = this.matrix[0][0];
               if (this.rowCount > 1) {
                  cV.m10 = this.matrix[1][0];
                  if (this.rowCount > 2) {
                     cV.m20_old = this.matrix[2][0];
                  }
               }
            }

            if (this.columnCount > 1) {
               if (this.rowCount > 0) {
                  cV.m01 = this.matrix[0][1];
                  if (this.rowCount > 1) {
                     cV.m11 = this.matrix[1][1];
                     if (this.rowCount > 2) {
                        cV.m20 = this.matrix[2][1];
                     }
                  }
               }

               if (this.columnCount > 2 && this.rowCount > 0) {
                  cV.m02 = this.matrix[0][2];
                  if (this.rowCount > 1) {
                     cV.m12 = this.matrix[1][2];
                     if (this.rowCount > 2) {
                        cV.m22 = this.matrix[2][2];
                     }
                  }
               }
            }
         }
      }
   }

   private static void forwardSubstitute(int integer, GMatrix cT, double[] arr3, double[] arr4) {
      Tuple3f.getAxisNames();

      for (int var5 = 0; var5 < cT.rowCount; var5++) {
         double var6 = cT.matrix[var5][integer];
         cT.matrix[var5][integer] = arr3[0] * var6 + arr4[0] * cT.matrix[var5][integer + 1];
         cT.matrix[var5][integer + 1] = -arr4[0] * var6 + arr3[0] * cT.matrix[var5][integer + 1];
      }
   }

   public final void setSize(int integer1, int integer2) {
      Tuple3f.getAxisNames();
      double[][] var4 = new double[integer1][integer2];
      int var7;
      if (this.rowCount < integer1) {
         var7 = this.rowCount;
      } else {
         var7 = integer1;
      }

      int var8;
      if (this.columnCount < integer2) {
         var8 = this.columnCount;
      } else {
         var8 = integer2;
      }

      for (int var5 = 0; var5 < var7; var5++) {
         for (int var6 = 0; var6 < var8; var6++) {
            var4[var5][var6] = this.matrix[var5][var6];
         }
      }

      this.rowCount = integer1;
      this.columnCount = integer2;
      this.matrix = var4;
   }

   public final void setRow(int integer, double[] arr) {
      Tuple3f.getAxisNames();

      for (int var4 = 0; var4 < this.rowCount; var4++) {
         this.matrix[var4][integer] = arr[var4];
      }
   }

   public final void m_byte(GMatrix cT) {
      if (this.rowCount == cT.rowCount && this.columnCount == cT.columnCount) {
         for (int var3 = 0; var3 < this.rowCount; var3++) {
            for (int var4 = 0; var4 < this.columnCount; var4++) {
               this.matrix[var3][var4] = -cT.matrix[var3][var4];
            }
         }
      } else {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GMatrix13"));
      }
   }

   public final void negate(GMatrix cT) {
      this.m_int(cT);
   }

   public final void invert(int integer, double[] arr) {
      Tuple3f.getAxisNames();

      for (int var4 = 0; var4 < this.columnCount; var4++) {
         this.matrix[integer][var4] = arr[var4];
      }
   }

   private static void backSubstitute(double[] arr1, double[] arr2, GMatrix cT3, GMatrix cT4) {
      GMatrix var6 = new GMatrix(cT3.columnCount, cT4.rowCount);
      Tuple3f.getAxisNames();
      System.out.println(" \ns = ");

      for (int var5 = 0; var5 < arr1.length; var5++) {
         System.out.println(" " + arr1[var5]);
      }

      System.out.println(" \ne = ");

      for (int var7 = 0; var7 < arr2.length; var7++) {
         System.out.println(" " + arr2[var7]);
      }

      System.out.println(" \nu  = \n" + cT3.toString());
      System.out.println(" \nv  = \n" + cT4.toString());
      var6.setIdentity();

      for (int var8 = 0; var8 < arr1.length; var8++) {
         var6.matrix[var8][var8] = arr1[var8];
      }

      for (int var9 = 0; var9 < arr2.length; var9++) {
         var6.matrix[var9][var9 + 1] = arr2[var9];
      }

      System.out.println(" \nm  = \n" + var6.toString());
      var6.m_new(cT3, var6);
      var6.mulTransposeRight(var6, cT4);
      System.out.println(" \n u.transpose*m*v.transpose  = \n" + var6.toString());
   }

   public final int rank(GMatrix cT, GVector cU) {
      Tuple3f.getAxisNames();
      int var4 = cT.rowCount * cT.columnCount;
      double[] var5 = new double[var4];
      int[] var6 = new int[1];
      int[] var7 = new int[cT.rowCount];
      if (this.rowCount != this.columnCount) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GMatrix19"));
      }

      if (this.rowCount != cT.rowCount) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GMatrix27"));
      }

      if (this.columnCount != cT.columnCount) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GMatrix27"));
      }

      if (cT.rowCount != cU.getSize()) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GMatrix20"));
      }

      for (int var8 = 0; var8 < this.rowCount; var8++) {
         for (int var9 = 0; var9 < this.columnCount; var9++) {
            var5[var8 * this.columnCount + var9] = this.matrix[var8][var9];
         }
      }

      if (!solve(cT.rowCount, var5, var7, var6)) {
         throw new OptiFineConfigurationException(VecMathI18n.getMessage("GMatrix21"));
      }

      for (int var10 = 0; var10 < this.rowCount; var10++) {
         for (int var12 = 0; var12 < this.columnCount; var12++) {
            cT.matrix[var10][var12] = var5[var10 * this.columnCount + var12];
         }
      }

      for (int var11 = 0; var11 < cT.rowCount; var11++) {
         cU.values[var11] = var7[var11];
      }

      return var6[0];
   }

   private static String toString(GMatrix cT) {
      Tuple3f.getAxisNames();
      StringBuffer var2 = new StringBuffer(cT.rowCount * cT.columnCount * 8);

      for (int var3 = 0; var3 < cT.rowCount; var3++) {
         for (int var4 = 0; var4 < cT.columnCount; var4++) {
            if (Math.abs(cT.matrix[var3][var4]) < 1.0E-9) {
               var2.append("0.0000 ");
            } else {
               var2.append(cT.matrix[var3][var4]).append(" ");
            }
         }

         var2.append("\n");
      }

      return var2.toString();
   }

   public final int svd(GMatrix cT1, GMatrix cT2, GMatrix cT3) {
      if (this.columnCount != cT3.columnCount || this.columnCount != cT3.rowCount) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GMatrix18"));
      }

      if (this.rowCount != cT1.rowCount || this.rowCount != cT1.columnCount) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GMatrix25"));
      }

      if (this.rowCount == cT2.rowCount && this.columnCount == cT2.columnCount) {
         if (this.rowCount == 2 && this.columnCount == 2 && this.matrix[1][0] == 0.0) {
            cT1.setIdentity();
            cT3.setIdentity();
            if (this.matrix[0][1] == 0.0) {
               return 2;
            }

            double[] var4 = new double[1];
            double[] var5 = new double[1];
            double[] var6 = new double[1];
            double[] var7 = new double[1];
            double[] var8 = new double[]{this.matrix[0][0], this.matrix[1][1]};
            svd(this.matrix[0][0], this.matrix[0][1], this.matrix[1][1], var8, var4, var6, var5, var7, 0);
            solveL(0, cT1, var6, var4);
            forwardSubstitute(0, cT3, var7, var5);
            return 2;
         } else {
            return computeLUD(this, cT1, cT2, cT3);
         }
      } else {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GMatrix26"));
      }
   }

   public final void set(double[] arr) {
      Tuple3f.getAxisNames();

      for (int var3 = 0; var3 < this.rowCount; var3++) {
         for (int var4 = 0; var4 < this.columnCount; var4++) {
            this.matrix[var3][var4] = arr[this.columnCount * var3 + var4];
         }
      }
   }

   public final void set(GMatrix cT) {
      if (this.rowCount != cT.rowCount) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GMatrix9"));
      }

      if (this.columnCount != cT.columnCount) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GMatrix28"));
      }

      for (int var3 = 0; var3 < this.rowCount; var3++) {
         for (int var4 = 0; var4 < this.columnCount; var4++) {
            this.matrix[var3][var4] = this.matrix[var3][var4] - cT.matrix[var3][var4];
         }
      }
   }

   public final void invert(GMatrix cT1, GMatrix cT2) {
      if (cT2.rowCount != cT1.rowCount) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GMatrix6"));
      }

      if (cT2.columnCount != cT1.columnCount) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GMatrix7"));
      }

      if (this.columnCount == cT1.columnCount && this.rowCount == cT1.rowCount) {
         for (int var4 = 0; var4 < this.rowCount; var4++) {
            for (int var5 = 0; var5 < this.columnCount; var5++) {
               this.matrix[var4][var5] = cT1.matrix[var4][var5] + cT2.matrix[var4][var5];
            }
         }
      } else {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GMatrix8"));
      }
   }

   public final void clear() {
      Tuple3f.getAxisNames();

      for (int var2 = 0; var2 < this.rowCount; var2++) {
         for (int var3 = 0; var3 < this.columnCount; var3++) {
            this.matrix[var2][var3] = -this.matrix[var2][var3];
         }
      }

      int var4;
      if (this.rowCount < this.columnCount) {
         var4 = this.rowCount;
      } else {
         var4 = this.columnCount;
      }

      for (int var5 = 0; var5 < var4; var5++) {
         this.matrix[var5][var5]++;
      }
   }

   public final void set(Matrix4f cY) {
      if (this.rowCount < 4 || this.columnCount < 4) {
         this.matrix = new double[4][4];
         this.rowCount = 4;
         this.columnCount = 4;
      }

      this.matrix[0][0] = cY.m00;
      this.matrix[0][1] = cY.m01;
      this.matrix[0][2] = cY.m02;
      this.matrix[0][3] = cY.m03;
      this.matrix[1][0] = cY.m10;
      this.matrix[1][1] = cY.m11;
      this.matrix[1][2] = cY.m12;
      this.matrix[1][3] = cY.m13;
      this.matrix[2][0] = cY.m20;
      this.matrix[2][1] = cY.m21;
      this.matrix[2][2] = cY.m22;
      this.matrix[2][3] = cY.m23;
      this.matrix[3][0] = cY.m30;
      this.matrix[3][1] = cY.m31;
      this.matrix[3][2] = cY.m32;
      this.matrix[3][3] = cY.m33;

      for (int var3 = 4; var3 < this.rowCount; var3++) {
         for (int var4 = 4; var4 < this.columnCount; var4++) {
            this.matrix[var3][var4] = 0.0;
         }
      }
   }

   public final void m_goto(GMatrix cT) {
      if (this.rowCount != cT.rowCount) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GMatrix4"));
      }

      if (this.columnCount != cT.columnCount) {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GMatrix5"));
      }

      for (int var3 = 0; var3 < this.rowCount; var3++) {
         for (int var4 = 0; var4 < this.columnCount; var4++) {
            this.matrix[var3][var4] = this.matrix[var3][var4] + cT.matrix[var3][var4];
         }
      }
   }

   static boolean solve(int integer, double[] arr, int[] arr3, int[] arr4) {
      double[] var5 = new double[integer];
      int var8 = 0;
      Tuple3f.getAxisNames();
      int var9 = 0;
      arr4[0] = 1;
      int var6 = integer;

      while (var6-- != 0) {
         double var11 = 0.0;
         int var7 = integer;

         while (var7-- != 0) {
            double var13 = arr[var8++];
            var13 = Math.abs(var13);
            if (var13 > var11) {
               var11 = var13;
            }
         }

         if (var11 == 0.0) {
            return false;
         }

         var5[var9++] = 1.0 / var11;
      }

      byte var10 = 0;

      for (int var25 = 0; var25 < integer; var25++) {
         for (int var22 = 0; var22 < var25; var22++) {
            int var17 = var10 + integer * var22 + var25;
            double var20 = arr[var17];
            int var16 = var22;
            int var18 = var10 + integer * var22;

            for (int var19 = var10 + var25; var16-- != 0; var19 += integer) {
               var20 -= arr[var18] * arr[var19];
               var18++;
            }

            arr[var17] = var20;
         }

         double var26 = 0.0;
         int var15 = -1;

         for (int var23 = var25; var23 < integer; var23++) {
            int var33 = var10 + integer * var23 + var25;
            double var39 = arr[var33];
            int var31 = var25;
            int var35 = var10 + integer * var23;

            for (int var37 = var10 + var25; var31-- != 0; var37 += integer) {
               var39 -= arr[var35] * arr[var37];
               var35++;
            }

            arr[var33] = var39;
            double var28;
            if ((var28 = var5[var23] * Math.abs(var39)) >= var26) {
               var26 = var28;
               var15 = var23;
            }
         }

         if (var15 < 0) {
            throw new RuntimeException(VecMathI18n.getMessage("GMatrix24"));
         }

         if (var25 != var15) {
            int var32 = integer;
            int var36 = var10 + integer * var15;
            int var38 = var10 + integer * var25;

            while (var32-- != 0) {
               double var29 = arr[var36];
               arr[var36++] = arr[var38];
               arr[var38++] = var29;
            }

            var5[var15] = var5[var25];
            arr4[0] = -arr4[0];
         }

         arr3[var25] = var15;
         if (arr[var10 + integer * var25 + var25] == 0.0) {
            return false;
         }

         if (var25 != integer - 1) {
            double var30 = 1.0 / arr[var10 + integer * var25 + var25];
            int var34 = var10 + integer * (var25 + 1) + var25;

            for (int var24 = integer - 1 - var25; var24-- != 0; var34 += integer) {
               arr[var34] *= var30;
            }
         }
      }

      return true;
   }

   public final void m_long(GMatrix cT) {
      if (this.columnCount == cT.rowCount && this.columnCount == cT.columnCount) {
         double[][] var6 = new double[this.rowCount][this.columnCount];

         for (int var3 = 0; var3 < this.rowCount; var3++) {
            for (int var4 = 0; var4 < this.columnCount; var4++) {
               var6[var3][var4] = 0.0;

               for (int var5 = 0; var5 < this.columnCount; var5++) {
                  var6[var3][var4] = var6[var3][var4] + this.matrix[var3][var5] * cT.matrix[var5][var4];
               }
            }
         }

         this.matrix = var6;
      } else {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GMatrix0"));
      }
   }

   public final void zero() {
      Tuple3f.getAxisNames();

      for (int var2 = 0; var2 < this.rowCount; var2++) {
         for (int var3 = 0; var3 < this.columnCount; var3++) {
            this.matrix[var2][var3] = -this.matrix[var2][var3];
         }
      }
   }

   public final void m_new(GMatrix cT1, GMatrix cT2) {
      if (cT1.rowCount == cT2.rowCount && this.columnCount == cT2.columnCount && this.rowCount == cT1.columnCount) {
         if (cT1 != this && cT2 != this) {
            for (int var8 = 0; var8 < this.rowCount; var8++) {
               for (int var9 = 0; var9 < this.columnCount; var9++) {
                  this.matrix[var8][var9] = 0.0;

                  for (int var10 = 0; var10 < cT1.rowCount; var10++) {
                     this.matrix[var8][var9] = this.matrix[var8][var9] + cT1.matrix[var10][var8] * cT2.matrix[var10][var9];
                  }
               }
            }
         } else {
            double[][] var7 = new double[this.rowCount][this.columnCount];

            for (int var4 = 0; var4 < this.rowCount; var4++) {
               for (int var5 = 0; var5 < this.columnCount; var5++) {
                  var7[var4][var5] = 0.0;

                  for (int var6 = 0; var6 < cT1.rowCount; var6++) {
                     var7[var4][var5] = var7[var4][var5] + cT1.matrix[var6][var4] * cT2.matrix[var6][var5];
                  }
               }
            }

            this.matrix = var7;
         }
      } else {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GMatrix16"));
      }
   }

   public final void mul(GMatrix cT1, GMatrix cT2) {
      if (cT1.rowCount == cT2.columnCount && this.rowCount == cT1.columnCount && this.columnCount == cT2.rowCount) {
         if (cT1 != this && cT2 != this) {
            for (int var8 = 0; var8 < this.rowCount; var8++) {
               for (int var9 = 0; var9 < this.columnCount; var9++) {
                  this.matrix[var8][var9] = 0.0;

                  for (int var10 = 0; var10 < cT1.rowCount; var10++) {
                     this.matrix[var8][var9] = this.matrix[var8][var9] + cT1.matrix[var10][var8] * cT2.matrix[var9][var10];
                  }
               }
            }
         } else {
            double[][] var7 = new double[this.rowCount][this.columnCount];

            for (int var4 = 0; var4 < this.rowCount; var4++) {
               for (int var5 = 0; var5 < this.columnCount; var5++) {
                  var7[var4][var5] = 0.0;

                  for (int var6 = 0; var6 < cT1.rowCount; var6++) {
                     var7[var4][var5] = var7[var4][var5] + cT1.matrix[var6][var4] * cT2.matrix[var5][var6];
                  }
               }
            }

            this.matrix = var7;
         }
      } else {
         throw new OptiFineRuntimeException(VecMathI18n.getMessage("GMatrix14"));
      }
   }
}
