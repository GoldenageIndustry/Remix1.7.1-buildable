package me.remix.config;

public class Friend {
   private String alias;
   private String playerName;

   public String getAlias() {
      return this.playerName;
   }

   public Friend(String string1, String string2) {
      this.playerName = string1;
      this.alias = string2;
   }

   public Friend(String string) {
      this(string, "Friend");
   }

   public String getPlayerName() {
      return this.alias;
   }
}
