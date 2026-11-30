package shadersmod.client;

import net.minecraft.client.renderer.culling.ClippingHelper;
import net.minecraft.util.MathHelper;
import shadersmod.client.SMath;
import shadersmod.client.Shaders;

public class ClippingHelperShadow extends ClippingHelper {
   private static ClippingHelperShadow instance = new ClippingHelperShadow();
   float[] frustumTest = new float[6];
   float[][] shadowClipPlanes = new float[10][4];
   int shadowClipPlaneCount;
   float[] matInvMP = new float[16];
   float[] vecIntersection = new float[4];

   public boolean isBoxInFrustum(double d0, double d1, double d2, double d3, double d4, double d5) {
      for(int i = 0; i < this.shadowClipPlaneCount; ++i) {
         float[] afloat = this.shadowClipPlanes[i];
         if(this.dot4(afloat, d0, d1, d2) <= 0.0D && this.dot4(afloat, d3, d1, d2) <= 0.0D && this.dot4(afloat, d0, d4, d2) <= 0.0D && this.dot4(afloat, d3, d4, d2) <= 0.0D && this.dot4(afloat, d0, d1, d5) <= 0.0D && this.dot4(afloat, d3, d1, d5) <= 0.0D && this.dot4(afloat, d0, d4, d5) <= 0.0D && this.dot4(afloat, d3, d4, d5) <= 0.0D) {
            return false;
         }
      }

      return true;
   }

   private double dot4(float[] afloat, double d0, double d1, double d2) {
      return (double)afloat[0] * d0 + (double)afloat[1] * d1 + (double)afloat[2] * d2 + (double)afloat[3];
   }

   private double dot3(float[] afloat, float[] afloat1) {
      return (double)afloat[0] * (double)afloat1[0] + (double)afloat[1] * (double)afloat1[1] + (double)afloat[2] * (double)afloat1[2];
   }

   public static ClippingHelper getInstance() {
      instance.init();
      return instance;
   }

   private void normalizePlane(float[] afloat) {
      float f = MathHelper.sqrt_float(afloat[0] * afloat[0] + afloat[1] * afloat[1] + afloat[2] * afloat[2]);
      afloat[0] /= f;
      afloat[1] /= f;
      afloat[2] /= f;
      afloat[3] /= f;
   }

   private void normalize3(float[] afloat) {
      float f = MathHelper.sqrt_float(afloat[0] * afloat[0] + afloat[1] * afloat[1] + afloat[2] * afloat[2]);
      if(f == 0.0F) {
         f = 1.0F;
      }

      afloat[0] /= f;
      afloat[1] /= f;
      afloat[2] /= f;
   }

   private void assignPlane(float[] afloat, float f, float f1, float f2, float f3) {
      float f4 = (float)Math.sqrt((double)(f * f + f1 * f1 + f2 * f2));
      afloat[0] = f / f4;
      afloat[1] = f1 / f4;
      afloat[2] = f2 / f4;
      afloat[3] = f3 / f4;
   }

   private void copyPlane(float[] afloat, float[] afloat1) {
      afloat[0] = afloat1[0];
      afloat[1] = afloat1[1];
      afloat[2] = afloat1[2];
      afloat[3] = afloat1[3];
   }

   private void cross3(float[] afloat, float[] afloat1, float[] afloat2) {
      afloat[0] = afloat1[1] * afloat2[2] - afloat1[2] * afloat2[1];
      afloat[1] = afloat1[2] * afloat2[0] - afloat1[0] * afloat2[2];
      afloat[2] = afloat1[0] * afloat2[1] - afloat1[1] * afloat2[0];
   }

   private void addShadowClipPlane(float[] afloat) {
      this.copyPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], afloat);
   }

   private float length(float f, float f1, float f2) {
      return (float)Math.sqrt((double)(f * f + f1 * f1 + f2 * f2));
   }

   private float distance(float f, float f1, float f2, float f3, float f4, float f5) {
      return this.length(f - f3, f1 - f4, f2 - f5);
   }

   private void makeShadowPlane(float[] afloat, float[] afloat1, float[] afloat2, float[] afloat3) {
      this.cross3(this.vecIntersection, afloat1, afloat2);
      this.cross3(afloat, this.vecIntersection, afloat3);
      this.normalize3(afloat);
      float f = (float)this.dot3(afloat1, afloat2);
      float f1 = (float)this.dot3(afloat, afloat2);
      float f2 = this.distance(afloat[0], afloat[1], afloat[2], afloat2[0] * f1, afloat2[1] * f1, afloat2[2] * f1);
      float f3 = this.distance(afloat1[0], afloat1[1], afloat1[2], afloat2[0] * f, afloat2[1] * f, afloat2[2] * f);
      float f4 = f2 / f3;
      float f5 = (float)this.dot3(afloat, afloat1);
      float f6 = this.distance(afloat[0], afloat[1], afloat[2], afloat1[0] * f5, afloat1[1] * f5, afloat1[2] * f5);
      float f7 = this.distance(afloat2[0], afloat2[1], afloat2[2], afloat1[0] * f, afloat1[1] * f, afloat1[2] * f);
      float f8 = f6 / f7;
      afloat[3] = afloat1[3] * f4 + afloat2[3] * f8;
   }

   public void init() {
      float[] afloat = this.projectionMatrix;
      float[] afloat1 = this.modelviewMatrix;
      float[] afloat2 = this.clippingMatrix;
      System.arraycopy(Shaders.faProjection, 0, afloat, 0, 16);
      System.arraycopy(Shaders.faModelView, 0, afloat1, 0, 16);
      SMath.multiplyMat4xMat4(afloat2, afloat1, afloat);
      this.assignPlane(this.frustum[0], afloat2[3] - afloat2[0], afloat2[7] - afloat2[4], afloat2[11] - afloat2[8], afloat2[15] - afloat2[12]);
      this.assignPlane(this.frustum[1], afloat2[3] + afloat2[0], afloat2[7] + afloat2[4], afloat2[11] + afloat2[8], afloat2[15] + afloat2[12]);
      this.assignPlane(this.frustum[2], afloat2[3] + afloat2[1], afloat2[7] + afloat2[5], afloat2[11] + afloat2[9], afloat2[15] + afloat2[13]);
      this.assignPlane(this.frustum[3], afloat2[3] - afloat2[1], afloat2[7] - afloat2[5], afloat2[11] - afloat2[9], afloat2[15] - afloat2[13]);
      this.assignPlane(this.frustum[4], afloat2[3] - afloat2[2], afloat2[7] - afloat2[6], afloat2[11] - afloat2[10], afloat2[15] - afloat2[14]);
      this.assignPlane(this.frustum[5], afloat2[3] + afloat2[2], afloat2[7] + afloat2[6], afloat2[11] + afloat2[10], afloat2[15] + afloat2[14]);
      float[] afloat3 = Shaders.shadowLightPositionVector;
      float f = (float)this.dot3(this.frustum[0], afloat3);
      float f1 = (float)this.dot3(this.frustum[1], afloat3);
      float f2 = (float)this.dot3(this.frustum[2], afloat3);
      float f3 = (float)this.dot3(this.frustum[3], afloat3);
      float f4 = (float)this.dot3(this.frustum[4], afloat3);
      float f5 = (float)this.dot3(this.frustum[5], afloat3);
      this.shadowClipPlaneCount = 0;
      if(f >= 0.0F) {
         this.copyPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[0]);
         if(f > 0.0F) {
            if(f2 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[0], this.frustum[2], afloat3);
            }

            if(f3 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[0], this.frustum[3], afloat3);
            }

            if(f4 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[0], this.frustum[4], afloat3);
            }

            if(f5 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[0], this.frustum[5], afloat3);
            }
         }
      }

      if(f1 >= 0.0F) {
         this.copyPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[1]);
         if(f1 > 0.0F) {
            if(f2 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[1], this.frustum[2], afloat3);
            }

            if(f3 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[1], this.frustum[3], afloat3);
            }

            if(f4 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[1], this.frustum[4], afloat3);
            }

            if(f5 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[1], this.frustum[5], afloat3);
            }
         }
      }

      if(f2 >= 0.0F) {
         this.copyPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[2]);
         if(f2 > 0.0F) {
            if(f < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[2], this.frustum[0], afloat3);
            }

            if(f1 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[2], this.frustum[1], afloat3);
            }

            if(f4 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[2], this.frustum[4], afloat3);
            }

            if(f5 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[2], this.frustum[5], afloat3);
            }
         }
      }

      if(f3 >= 0.0F) {
         this.copyPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[3]);
         if(f3 > 0.0F) {
            if(f < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[3], this.frustum[0], afloat3);
            }

            if(f1 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[3], this.frustum[1], afloat3);
            }

            if(f4 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[3], this.frustum[4], afloat3);
            }

            if(f5 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[3], this.frustum[5], afloat3);
            }
         }
      }

      if(f4 >= 0.0F) {
         this.copyPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[4]);
         if(f4 > 0.0F) {
            if(f < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[4], this.frustum[0], afloat3);
            }

            if(f1 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[4], this.frustum[1], afloat3);
            }

            if(f2 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[4], this.frustum[2], afloat3);
            }

            if(f3 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[4], this.frustum[3], afloat3);
            }
         }
      }

      if(f5 >= 0.0F) {
         this.copyPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[5]);
         if(f5 > 0.0F) {
            if(f < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[5], this.frustum[0], afloat3);
            }

            if(f1 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[5], this.frustum[1], afloat3);
            }

            if(f2 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[5], this.frustum[2], afloat3);
            }

            if(f3 < 0.0F) {
               this.makeShadowPlane(this.shadowClipPlanes[this.shadowClipPlaneCount++], this.frustum[5], this.frustum[3], afloat3);
            }
         }
      }

   }
}
