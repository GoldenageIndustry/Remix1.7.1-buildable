package optifine;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.model.ModelBiped;
import optifine.FileDownloadThread;
import optifine.HttpUtils;
import optifine.PlayerConfiguration;
import optifine.PlayerConfigurationReceiver;

public class PlayerConfigurations {
   private static Map mapConfigurations = null;
   private static boolean reloadPlayerItems = Boolean.getBoolean("player.models.reload");
   private static long timeReloadPlayerItemsMs = System.currentTimeMillis();

   public static void renderPlayerItems(ModelBiped modelbiped, AbstractClientPlayer abstractclientplayer, float f, float f1) {
      PlayerConfiguration playerconfiguration = getPlayerConfiguration(abstractclientplayer);
      if(playerconfiguration != null) {
         playerconfiguration.renderPlayerItems(modelbiped, abstractclientplayer, f, f1);
      }

   }

   public static synchronized PlayerConfiguration getPlayerConfiguration(AbstractClientPlayer abstractclientplayer) {
      if(reloadPlayerItems && System.currentTimeMillis() > timeReloadPlayerItemsMs + 5000L) {
         EntityPlayerSP entityplayersp = Minecraft.getMinecraft().thePlayer;
         if(entityplayersp != null) {
            setPlayerConfiguration(entityplayersp.getNameClear(), (PlayerConfiguration)null);
            timeReloadPlayerItemsMs = System.currentTimeMillis();
         }
      }

      String s1 = abstractclientplayer.getNameClear();
      if(s1 == null) {
         return null;
      } else {
         PlayerConfiguration playerconfiguration = (PlayerConfiguration)getMapConfigurations().get(s1);
         if(playerconfiguration == null) {
            playerconfiguration = new PlayerConfiguration();
            getMapConfigurations().put(s1, playerconfiguration);
            PlayerConfigurationReceiver playerconfigurationreceiver = new PlayerConfigurationReceiver(s1);
            String s = HttpUtils.getPlayerItemsUrl() + "/users/" + s1 + ".cfg";
            FileDownloadThread filedownloadthread = new FileDownloadThread(s, playerconfigurationreceiver);
            filedownloadthread.start();
         }

         return playerconfiguration;
      }
   }

   public static synchronized void setPlayerConfiguration(String s, PlayerConfiguration playerconfiguration) {
      getMapConfigurations().put(s, playerconfiguration);
   }

   private static Map getMapConfigurations() {
      if(mapConfigurations == null) {
         mapConfigurations = new HashMap();
      }

      return mapConfigurations;
   }
}
