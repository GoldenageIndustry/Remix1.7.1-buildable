package net.optifine.entity.model.anim;

import net.minecraft.client.model.ModelRenderer;
import optifine.Config;

public enum ModelVariableType {
   POS_X("tx"),
   POS_Y("ty"),
   POS_Z("tz"),
   ANGLE_X("rx"),
   ANGLE_Y("ry"),
   ANGLE_Z("rz"),
   OFFSET_X("ox"),
   OFFSET_Y("oy"),
   OFFSET_Z("oz"),
   SCALE_X("sx"),
   SCALE_Y("sy"),
   SCALE_Z("sz");

   private String name;
   public static ModelVariableType[] VALUES = values();

   private ModelVariableType(String s1) {
      this.name = s1;
   }

   public String getName() {
      return this.name;
   }

   public float getFloat(ModelRenderer modelrenderer) {
      switch(this) {
      case POS_X:
         return modelrenderer.rotationPointX;
      case POS_Y:
         return modelrenderer.rotationPointY;
      case POS_Z:
         return modelrenderer.rotationPointZ;
      case ANGLE_X:
         return modelrenderer.rotateAngleX;
      case ANGLE_Y:
         return modelrenderer.rotateAngleY;
      case ANGLE_Z:
         return modelrenderer.rotateAngleZ;
      case OFFSET_X:
         return modelrenderer.offsetX;
      case OFFSET_Y:
         return modelrenderer.offsetY;
      case OFFSET_Z:
         return modelrenderer.offsetZ;
      case SCALE_X:
         return modelrenderer.scaleX;
      case SCALE_Y:
         return modelrenderer.scaleY;
      case SCALE_Z:
         return modelrenderer.scaleZ;
      default:
         Config.warn("GetFloat not supported for: " + this);
         return 0.0F;
      }
   }

   public void setFloat(ModelRenderer modelrenderer, float f) {
      switch(this) {
      case POS_X:
         modelrenderer.rotationPointX = f;
         return;
      case POS_Y:
         modelrenderer.rotationPointY = f;
         return;
      case POS_Z:
         modelrenderer.rotationPointZ = f;
         return;
      case ANGLE_X:
         modelrenderer.rotateAngleX = f;
         return;
      case ANGLE_Y:
         modelrenderer.rotateAngleY = f;
         return;
      case ANGLE_Z:
         modelrenderer.rotateAngleZ = f;
         return;
      case OFFSET_X:
         modelrenderer.offsetX = f;
         return;
      case OFFSET_Y:
         modelrenderer.offsetY = f;
         return;
      case OFFSET_Z:
         modelrenderer.offsetZ = f;
         return;
      case SCALE_X:
         modelrenderer.scaleX = f;
         return;
      case SCALE_Y:
         modelrenderer.scaleY = f;
         return;
      case SCALE_Z:
         modelrenderer.scaleZ = f;
         return;
      default:
         Config.warn("SetFloat not supported for: " + this);
      }
   }

   public static ModelVariableType parse(String s) {
      for(int i = 0; i < VALUES.length; ++i) {
         ModelVariableType modelvariabletype = VALUES[i];
         if(modelvariabletype.getName().equals(s)) {
            return modelvariabletype;
         }
      }

      return null;
   }
}
