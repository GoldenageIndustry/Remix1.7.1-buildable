package optifine;

import java.util.Map;
import java.util.Set;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.EntityLivingBase;
import optifine.Config;
import optifine.PlayerConfigurations;

public class PlayerItemsLayer implements LayerRenderer {
   private RenderPlayer renderPlayer = null;

   public PlayerItemsLayer(RenderPlayer renderplayer) {
      this.renderPlayer = renderplayer;
   }

   public void doRenderLayer(EntityLivingBase entitylivingbase, float var2, float var3, float f, float var5, float var6, float var7, float f1) {
      this.renderEquippedItems(entitylivingbase, f1, f);
   }

   protected void renderEquippedItems(EntityLivingBase entitylivingbase, float f, float f1) {
      if(Config.isShowCapes()) {
         if(entitylivingbase instanceof AbstractClientPlayer) {
            AbstractClientPlayer abstractclientplayer = (AbstractClientPlayer)entitylivingbase;
            GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
            GlStateManager.disableRescaleNormal();
            GlStateManager.enableCull();
            ModelBiped modelbiped = (ModelBiped)this.renderPlayer.getMainModel();
            PlayerConfigurations.renderPlayerItems(modelbiped, abstractclientplayer, f, f1);
            GlStateManager.disableCull();
         }
      }
   }

   public boolean shouldCombineTextures() {
      return false;
   }

   public static void register(Map map) {
      Set set = map.keySet();
      boolean flag = false;

      for(Object object : set) {
         Object object1 = map.get(object);
         if(object1 instanceof RenderPlayer) {
            RenderPlayer renderplayer = (RenderPlayer)object1;
            renderplayer.addLayer(new PlayerItemsLayer(renderplayer));
            flag = true;
         }
      }

      if(!flag) {
         Config.warn("PlayerItemsLayer not registered");
      }

   }
}
