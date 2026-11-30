package me.remix.util.hypixel;

import com.google.gson.annotations.SerializedName;

public final class HypixelServerInfo {
   @SerializedName("map")
   private String mapName;
   @SerializedName("gametype")
   private String rawGameType;
   @SerializedName("server")
   private String server;
   @SerializedName("mode")
   private String mode = "lobby";
   private HypixelGameType gameType;

   public String getRawGameType() {
      return this.rawGameType;
   }

   public void setGameType(HypixelGameType cOM1) {
      this.gameType = cOM1;
   }

   public String getServer() {
      return this.server;
   }

   public String getMapName() {
      return this.mode;
   }

   public String getMode() {
      return this.mapName;
   }

   public HypixelGameType getGameType() {
      return this.gameType;
   }
}
