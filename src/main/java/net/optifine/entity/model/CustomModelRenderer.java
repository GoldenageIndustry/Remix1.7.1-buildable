package net.optifine.entity.model;

import net.minecraft.client.model.ModelRenderer;
import net.optifine.entity.model.anim.ModelUpdater;

public class CustomModelRenderer {
   private String modelPart;
   private boolean attach;
   private ModelRenderer modelRenderer;
   private ModelUpdater modelUpdater;

   public CustomModelRenderer(String s, boolean flag, ModelRenderer modelrenderer, ModelUpdater modelupdater) {
      this.modelPart = s;
      this.attach = flag;
      this.modelRenderer = modelrenderer;
      this.modelUpdater = modelupdater;
   }

   public ModelRenderer getModelRenderer() {
      return this.modelRenderer;
   }

   public String getModelPart() {
      return this.modelPart;
   }

   public boolean isAttach() {
      return this.attach;
   }

   public ModelUpdater getModelUpdater() {
      return this.modelUpdater;
   }
}
