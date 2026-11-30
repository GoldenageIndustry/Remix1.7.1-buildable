package me.remix.util.hypixel;

import me.remix.util.Stopwatch;

public enum HypixelGameType {
   SPEED_UHC(""),
   ARCADE_GAMES("BEDWARS"),
   SMASH_HEROES("SKYWARS"),
   BED_WARS("PROTOTYPE"),
   TNT_GAMES("SKYBLOCK"),
   PROTOTYPE("MAIN"),
   UNKNOWN("MURDER_MYSTERY"),
   MAIN("HOUSING"),
   HOUSING("ARCADE"),
   UHC_CHAMPIONS("BUILD_BATTLE"),
   BUILD_BATTLE("DUELS"),
   COPS_AND_CRIMS("PIT"),
   SKY_WARS("UHC"),
   MURDER_MYSTERY("SPEED_UHC"),
   SKYBLOCK("TNTGAMES"),
   BLITZ_SG("LEGACY"),
   PIT("MCGO"),
   WARLORDS("SURVIVAL_GAMES"),
   DUELS("WALLS3"),
   MEGA_WALLS("SUPER_SMASH"),
   CLASSIC_GAMES("BATTLEGROUND");

   private final String apiName;
   private static final HypixelGameType[] DISPLAY_ORDER = new HypixelGameType[]{
      SPEED_UHC,
      ARCADE_GAMES,
      SMASH_HEROES,
      BED_WARS,
      TNT_GAMES,
      PROTOTYPE,
      UNKNOWN,
      MAIN,
      HOUSING,
      UHC_CHAMPIONS,
      BUILD_BATTLE,
      COPS_AND_CRIMS,
      SKY_WARS,
      MURDER_MYSTERY,
      SKYBLOCK,
      BLITZ_SG,
      PIT,
      WARLORDS,
      DUELS,
      MEGA_WALLS,
      CLASSIC_GAMES
   };
   private static final HypixelGameType[] VALUES = values();

   public String getApiName() {
      return this.apiName;
   }

   public static HypixelGameType fromApiName(String string) {
      Stopwatch.getHistory();

      for (HypixelGameType var5 : VALUES) {
         if (var5.apiName.equals(string)) {
            return var5;
         }
      }

      return SPEED_UHC;
   }

   HypixelGameType(String string3) {
      this.apiName = string3;
   }
}
