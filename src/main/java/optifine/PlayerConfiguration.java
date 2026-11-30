package optifine;

import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.model.ModelBiped;
import optifine.Config;
import optifine.PlayerItemModel;

public class PlayerConfiguration {
   private PlayerItemModel[] playerItemModels = new PlayerItemModel[0];
   private boolean initialized = false;

   public void renderPlayerItems(ModelBiped modelbiped, AbstractClientPlayer abstractclientplayer, float f, float f1) {
      if(this.initialized) {
         for(int i = 0; i < this.playerItemModels.length; ++i) {
            PlayerItemModel playeritemmodel = this.playerItemModels[i];
            playeritemmodel.render(modelbiped, abstractclientplayer, f, f1);
         }

      }
   }

   public boolean isInitialized() {
      return this.initialized;
   }

   public void setInitialized(boolean flag) {
      this.initialized = flag;
   }

   public PlayerItemModel[] getPlayerItemModels() {
      return this.playerItemModels;
   }

   public void addPlayerItemModel(PlayerItemModel playeritemmodel) {
      this.playerItemModels = (PlayerItemModel[])((PlayerItemModel[])Config.addObjectToArray(this.playerItemModels, playeritemmodel));
   }
}
