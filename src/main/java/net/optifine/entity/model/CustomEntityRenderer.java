package net.optifine.entity.model;

import net.minecraft.util.ResourceLocation;
import net.optifine.entity.model.CustomModelRenderer;

public class CustomEntityRenderer {
   private String name = null;
   private String basePath = null;
   private ResourceLocation textureLocation = null;
   private CustomModelRenderer[] customModelRenderers = null;
   private float shadowSize = 0.0F;

   public CustomEntityRenderer(String s, String s1, ResourceLocation resourcelocation, CustomModelRenderer[] acustommodelrenderer, float f) {
      this.name = s;
      this.basePath = s1;
      this.textureLocation = resourcelocation;
      this.customModelRenderers = acustommodelrenderer;
      this.shadowSize = f;
   }

   public String getName() {
      return this.name;
   }

   public String getBasePath() {
      return this.basePath;
   }

   public ResourceLocation getTextureLocation() {
      return this.textureLocation;
   }

   public CustomModelRenderer[] getCustomModelRenderers() {
      return this.customModelRenderers;
   }

   public float getShadowSize() {
      return this.shadowSize;
   }
}
