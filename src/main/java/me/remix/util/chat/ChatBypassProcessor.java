package me.remix.util.chat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.Minecraft;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.IChatComponent;

public final class ChatBypassProcessor {
   private final String[] modeNames;
   private static final int MODE_COUNT = 4;
   private static String encodedKey = "The Green Wither has died!";
   private final ArrayList<String> scoreboardEntries;
   private static int encryptionOffset;
   private static String[] encodedRules = new String[]{"c", "a", "e", "9"};
   private static String encodedReplacements = "Your wither has died. You can no longer respawn!";
   private static String[] encodedPrefixes = new String[]{
      "(\\w+) was shot and killed by (\\w+).*",
      "(\\w+) was snowballed to death by (\\w+).*",
      "(\\w+) was killed by (\\w+).*",
      "(\\w+) was killed with a potion by (\\w+).*",
      "(\\w+) was killed with an explosion by (\\w+).*",
      "(\\w+) was killed with magic by (\\w+).*",
      "(\\w+) was filled full of lead by (\\w+).*",
      "(\\w+) was iced by (\\w+).*",
      "(\\w+) met their end by (\\w+).*",
      "(\\w+) lost a drinking contest with (\\w+).*",
      "(\\w+) was killed with dynamite by (\\w+).*",
      "(\\w+) lost the draw to (\\w+).*",
      "(\\w+) was struck down by (\\w+).*",
      "(\\w+) was turned to dust by (\\w+).*",
      "(\\w+) was turned to ash by (\\w+).*",
      "(\\w+) was melted by (\\w+).*",
      "(\\w+) was incinerated by (\\w+).*",
      "(\\w+) was vaporized by (\\w+).*",
      "(\\w+) was struck with Cupid's arrow by (\\w+).*",
      "(\\w+) was given the cold shoulder by (\\w+).*",
      "(\\w+) was hugged too hard by (\\w+).*",
      "(\\w+) drank a love potion from (\\w+).*",
      "(\\w+) was hit by a love bomb from (\\w+).*",
      "(\\w+) was no match for (\\w+).*",
      "(\\w+) was smote from afar by (\\w+).*",
      "(\\w+) was justly ended by (\\w+).*",
      "(\\w+) was purified by (\\w+).*",
      "(\\w+) was killed with holy water by (\\w+).*",
      "(\\w+) was dealt vengeful justice by (\\w+).*",
      "(\\w+) was returned to dust by (\\w+).*",
      "(\\w+) be shot and killed by (\\w+).*",
      "(\\w+) be snowballed to death by (\\w+).*",
      "(\\w+) be sent to Davy Jones' locker by (\\w+).*",
      "(\\w+) be killed with rum by (\\w+).*",
      "(\\w+) be shot with cannon by (\\w+).*",
      "(\\w+) be killed with magic by (\\w+).*",
      "(\\w+) was glazed in BBQ sauce by (\\w+).*",
      "(\\w+) was sprinked in chilli poweder by (\\w+).*",
      "(\\w+) was sliced up by (\\w+).*",
      "(\\w+) was overcooked by (\\w+).*",
      "(\\w+) was deep fried by (\\w+).*",
      "(\\w+) was boiled by (\\w+).*",
      "(\\w+) was injected with malware by (\\w+).*",
      "(\\w+) was DDoS'd by (\\w+).*",
      "(\\w+) was deleted by (\\w+).*",
      "(\\w+) was purged by an antivirus owned by (\\w+).*",
      "(\\w+) was fragmented by (\\w+).*",
      "(\\w+) was squeaked from a distance by (\\w+).*",
      "(\\w+) was hit by frozen cheese from (\\w+).*",
      "(\\w+) was chewed up by (\\w+).*",
      "(\\w+) was chemically cheesed by (\\w+).*",
      "(\\w+) was turned into cheese wiz by (\\w+).*",
      "(\\w+) was magically squeaked by (\\w+).*",
      "(\\w+) was corrupted by (\\w+).*"
   };
   private static String encodedPrefix = "All withers are dead! 10 seconds till deathmatch!";
   private static String encodedCipher = "The Red Wither has died!";
   public static final int INDEX_REPLACE = 3;
   private static String[] obfuscatedPatterns = new String[]{"[R]", "[G]", "[Y]", "[B]"};
   private static String encodedTable = "The Yellow Wither has died!";
   private final HashMap<String, Integer>[] replacementTables;
   private static String encodedSuffix = "Prepare your defenses!";
   private static String encodedSeparator = "The Blue Wither has died!";
   public static final int INDEX_NORMAL = 0;
   public static final int INDEX_MODE = 2;
   private final boolean[] modeEnabled;
   public static final int INDEX_SEPARATOR = 1;

   private static List<String> getScoreboardLines() {
      getCurrentMode();
      ArrayList var1 = new ArrayList();

      try {
         Scoreboard var2 = Minecraft.getMinecraft().theWorld.getScoreboard();
         ScoreObjective var3 = var2.getObjectiveInDisplaySlot(1);

         for (Object _obj_50 : var2.getSortedScores(var3)) {
            Score var6 = (Score)_obj_50;
            String var7 = var6.getPlayerName();
            ScorePlayerTeam var8 = var2.getPlayersTeam(var7);
            var1.add(ScorePlayerTeam.formatPlayerName(var8, var7));
         }
      } catch (Exception var9) {
         var9.printStackTrace();
      }

      return var1;
   }

   private boolean isModeEnabled(String string) {
      int var2 = this.getModeIndex(string);
      return this.isValidMode(var2) && this.modeEnabled[var2];
   }

   private int getModeIndex(String string) {
      getCurrentMode();

      for (int var3 = 0; var3 < 4; var3++) {
         if (this.modeNames[var3].equalsIgnoreCase(string)) {
            return var3;
         }
      }

      return -1;
   }

   public static int getDefaultMode() {
      return 0;
   }

   public ChatBypassProcessor() {
      getCurrentMode();
      this.modeEnabled = new boolean[4];
      this.modeNames = new String[4];
      this.replacementTables = new HashMap[4];
      this.scoreboardEntries = new ArrayList<>();

      for (int var2 = 0; var2 < 4; var2++) {
         this.modeNames[var2] = encodedRules[var2];
         this.replacementTables[var2] = new HashMap<>();
      }
   }

   public void processChatLine(S02PacketChat qR) {
      getDefaultMode();
      IChatComponent var3 = qR.getChatComponent();
      String var4 = var3.getUnformattedTextForChat();
      String var5 = var3.getFormattedText();
      if (var4.equals("Prepare your defenses!")) {
         this.initialize();
      }

      String var6 = var4;
      switch (var6) {
         case "The Red Wither has died!":
            this.modeEnabled[0] = true;
         case "The Green Wither has died!":
            this.modeEnabled[1] = true;
         case "The Yellow Wither has died!":
            this.modeEnabled[2] = true;
         case "The Blue Wither has died!":
            this.modeEnabled[3] = true;
         case "Your wither has died. You can no longer respawn!":
            String var9 = Minecraft.getMinecraft().theWorld.getScoreboard().getObjectiveInDisplaySlot(1).getDisplayName().split("§")[1].substring(0, 1);
            this.setModeByName(var9);
         case "All withers are dead! 10 seconds till deathmatch!":
            for (int var19 = 0; var19 < 4; var19++) {
               this.modeEnabled[var19] = true;
            }
         default:
            for (String var12 : encodedPrefixes) {
               Matcher var13 = Pattern.compile(var12).matcher(var4);
               if (var13.matches()) {
                  String var14 = var13.group(1);
                  String var15 = var13.group(2);
                  String[] var16 = var5.split("§");
                  String var17 = var16[2].substring(0, 1);
                  String var18 = var16[8].substring(0, 1);
                  this.registerReplacement(var14, var17);
                  if (this.isModeEnabled(var17)) {
                     this.addReplacement(var15, var18);
                  }
                  break;
               }
            }
      }
   }

   private void registerReplacement(String string1, String string2) {
      int var3 = this.getModeIndex(string2);
      if (this.isValidMode(var3) && this.modeEnabled[var3]) {
         this.replacementTables[var3].remove(string1);
         this.scoreboardEntries.add(string1);
      }
   }

   private boolean isValidMode(int integer) {
      return integer >= 0 && integer < 4;
   }

   private void setModeByName(String string) {
      int var2 = this.getModeIndex(string);
      if (this.isValidMode(var2)) {
         this.modeEnabled[var2] = true;
      }
   }

   private void addReplacement(String string1, String string2) {
      getCurrentMode();
      int var4 = this.getModeIndex(string2);
      if (this.isValidMode(var4) && !this.scoreboardEntries.contains(string1)) {
         if (this.replacementTables[var4].containsKey(string1)) {
            this.replacementTables[var4].put(string1, this.replacementTables[var4].get(string1) + 1);
         } else {
            this.replacementTables[var4].put(string1, 1);
         }

         this.selectMode(var4);
      }
   }

   public static int getCurrentMode() {
      return encryptionOffset;
   }

   public HashMap<String, Integer> getReplacementTable(int integer) {
      return !this.isValidMode(integer) ? new HashMap<>() : this.replacementTables[integer];
   }

   public static void setMode(int integer) {
      encryptionOffset = integer;
   }

   public int normalizeMode(int integer) {
      if (!this.isValidMode(integer)) {
         return 0;
      }

      int var3 = 0;

      for (int var5 : this.replacementTables[integer].values()) {
         var3 += var5;
      }

      return var3;
   }

   private void selectMode(int integer) {
      if (this.isValidMode(integer)) {
         ArrayList var3 = new ArrayList();

         for (Entry var5 : this.replacementTables[integer].entrySet()) {
            var3.add(var5);
         }

         var3.sort(Entry.comparingByValue().reversed());
         LinkedHashMap var7 = new LinkedHashMap();

         for (Object _obj_401 : var3) {
            Entry var6 = (Entry)_obj_401;
            var7.putIfAbsent(var6.getKey(), var6.getValue());
         }

         this.replacementTables[integer] = var7;
      }
   }

   private void initialize() {
      getCurrentMode();

      for (String var3 : getScoreboardLines()) {
         String[] var4 = var3.split("§");

         for (int var5 = 0; var5 < 4; var5++) {
            if (var3.contains(obfuscatedPatterns[var5])) {
               this.modeNames[var5] = var4[1].substring(0, 1);
            }
         }
      }
   }

   static {
      setMode(78);
   }
}
