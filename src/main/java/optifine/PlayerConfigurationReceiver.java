package optifine;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import optifine.Config;
import optifine.IFileDownloadListener;
import optifine.PlayerConfiguration;
import optifine.PlayerConfigurationParser;
import optifine.PlayerConfigurations;

public class PlayerConfigurationReceiver implements IFileDownloadListener {
   private String player = null;

   public PlayerConfigurationReceiver(String s) {
      this.player = s;
   }

   public void fileDownloadFinished(String s, byte[] abyte, Throwable var3) {
      if(abyte != null) {
         try {
            String s1 = new String(abyte, "ASCII");
            JsonParser jsonparser = new JsonParser();
            JsonElement jsonelement = jsonparser.parse(s1);
            PlayerConfigurationParser playerconfigurationparser = new PlayerConfigurationParser(this.player);
            PlayerConfiguration playerconfiguration = playerconfigurationparser.parsePlayerConfiguration(jsonelement);
            if(playerconfiguration != null) {
               playerconfiguration.setInitialized(true);
               PlayerConfigurations.setPlayerConfiguration(this.player, playerconfiguration);
            }
         } catch (Exception exception) {
            Config.dbg("Error parsing configuration: " + s + ", " + exception.getClass().getName() + ": " + exception.getMessage());
         }

      }
   }
}
