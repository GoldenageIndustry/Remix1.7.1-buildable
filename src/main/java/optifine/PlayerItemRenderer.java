package optifine;

import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import optifine.PlayerItemModel;

public class PlayerItemRenderer {
   private int attachTo = 0;
   private ModelRenderer modelRenderer = null;

   public PlayerItemRenderer(int i, ModelRenderer modelrenderer) {
      this.attachTo = i;
      this.modelRenderer = modelrenderer;
   }

   public ModelRenderer getModelRenderer() {
      return this.modelRenderer;
   }

   public void render(ModelBiped modelbiped, float f) {
      ModelRenderer modelrenderer = PlayerItemModel.getAttachModel(modelbiped, this.attachTo);
      if(modelrenderer != null) {
         modelrenderer.postRender(f);
      }

      this.modelRenderer.render(f);
   }
}
