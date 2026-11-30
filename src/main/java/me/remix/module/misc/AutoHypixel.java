package me.remix.module.misc;

import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.command.CommandManager;
import me.remix.event.EventHandler;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.HypixelDetector;
import me.remix.util.enums.LanguageType;
import me.remix.util.enumval.MinigamePacketEnumOrdinalTable;
import me.remix.util.hypixel.HypixelGameType;
import me.remix.util.hypixel.HypixelServerInfo;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.Entity;
import net.minecraft.network.Packet;
import net.minecraft.network.login.server.S03PacketEnableCompression;
import net.minecraft.network.play.client.C01PacketChatMessage;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import xyz.vladymyr.velix.util.Logger;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class AutoHypixel extends ToggleableModule {
   private final Setting autoGgSetting;
   private final Setting connectedMessageSetting;
   private final Setting delaySetting;
   private String[] autoGgTriggers;
   private final Setting<LanguageType> languageTypeSetting = new Setting<>("Language", this, LanguageType.KOREAN);
   public final Setting pitAntiLagSetting;
   public String spectatorCommandMessage;
   private boolean compressionEnabled;
   public String shoutGameFinishedMessage;
   public String shoutBeforeGameMessage;
   private long nextShoutTime;
   private final Pattern advertisementPattern;
   public Pattern connectedMessagePattern;
   public double parsedNumericValue;
   private final Setting adBlockerSetting;
   private final DecimalFormat cooldownDecimalFormat;
   public final Setting bountyHunterSetting;
   public final Setting shoutBlockerSetting;
   private final List<String> rankKeywords;
   public final Setting npcHiderSetting;
   private final Setting autoPlayAgainSetting;
   private final List<String> advertisementKeywords;
   private final ScheduledExecutorService scheduler;
   public String shoutNotStartedMessage;
   public static final int CHAT_COLOR_CONSTANT = -662245;
   private String currentChatMessage;
   private final Setting languageSetting;

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onDirectionalPacket(DirectionalPacketEntry iq) {
      Packet var3 = iq.getPacket();
      switch (MinigamePacketEnumOrdinalTable.PACKET_DIRECTION_ORDINALS[iq.getPacketDirection().ordinal()]) {
         case 1:
            if (var3 instanceof S02PacketChat) {
               S02PacketChat var13 = (S02PacketChat)var3;
               IChatComponent var14 = var13.getChatComponent();
               if (var14 != null) {
                  if (this.shoutBlockerSetting.getBooleanValue()) {
                     String var15 = var14.getFormattedText();
                     RemixClientBootstrap var28 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
                     HypixelServerInfo var7 = RemixClientBootstrap.moduleManager.locrawListener.getServerInfo();
                     if (var7 != null
                        && (
                           var7.getGameType() == HypixelGameType.SMASH_HEROES && var15.equals(this.shoutNotStartedMessage)
                              || var15.equals(this.shoutGameFinishedMessage)
                              || var15.equals(this.shoutBeforeGameMessage)
                              || var15.equals(this.spectatorCommandMessage)
                        )) {
                        long var33 = -7257845822622817075L;
                        this.nextShoutTime = 0L;
                     }
                  }

                  String var16 = var14.getUnformattedText();
                  if (this.connectedMessageSetting.getBooleanValue() && this.connectedMessagePattern.matcher(var16).matches()) {
                     iq.toggle();
                  }

                  if (this.adBlockerSetting.getBooleanValue()) {
                     String var17 = var16.toLowerCase(Locale.ENGLISH);
                     if (this.advertisementPattern.matcher(var17).find(0)) {
                        iq.toggle();
                        return;
                     }

                     label96:
                     for (String var9 : this.advertisementKeywords) {
                        if (var17.contains(var9)) {
                           for (String var11 : this.rankKeywords) {
                              if (var17.contains(var11)) {
                                 iq.toggle();
                                 break label96;
                              }
                           }
                           break;
                        }
                     }
                  }

                  if (this.autoGgSetting.getBooleanValue()) {
                     String var18 = var16;
                     boolean var20 = false;

                     for (String var12 : this.autoGgTriggers) {
                        if (var18.contains(var12)) {
                           var20 = true;
                           break;
                        }
                     }

                     if (var18.startsWith(" ") && var20) {
                        ScheduledExecutorService var29 = this.scheduler;
                        Runnable var31 = AutoHypixel::sendGgMessage;
                        long var34 = (long)this.delaySetting.getNumberValue();
                        long var36 = 382619788238264673L;
                        var29.schedule(var31, var34 / 2L, TimeUnit.MILLISECONDS);
                     }
                  }

                  if (this.autoPlayAgainSetting.getBooleanValue()) {
                     List var19 = var14.getSiblings();
                     int var21 = var19.size();
                     if (var21 == 2) {
                        String var23 = ((ChatComponentText)var19.get(0)).getChatComponentText_TextValue();
                        ChatComponentText var25 = (ChatComponentText)var19.get(var21 - 1);
                        if (var23.equalsIgnoreCase("Want to play again?")) {
                           this.scheduler.schedule(() -> clickPlayAgain(var25), (long)this.delaySetting.getNumberValue(), TimeUnit.MILLISECONDS);
                        }
                     }
                  }
               }
            } else if (var3 instanceof S03PacketEnableCompression && this.languageSetting.getBooleanValue()) {
               this.compressionEnabled = true;
            }
            break;
         case 2:
            if (this.shoutBlockerSetting.getBooleanValue() && var3 instanceof C01PacketChatMessage) {
               C01PacketChatMessage var4 = (C01PacketChatMessage)var3;
               String var5 = var4.getMessage();
               if (var5.startsWith("/shout ")) {
                  if (this.nextShoutTime < System.currentTimeMillis()) {
                     long var10001 = System.currentTimeMillis();
                     long var10002 = this.getShoutCooldownMillis();
                     this.nextShoutTime = var10001 + var10002 * 1000L;
                  } else {
                     long var10000 = this.nextShoutTime - System.currentTimeMillis();
                     long var32 = 9031245004232849975L;
                     long var6 = var10000 / 1000L;
                     Logger var27 = CommandManager.LOGGER;
                     StringBuilder var30 = new StringBuilder()
                        .append("§eShout command is on cooldown. Please wait ")
                        .append(this.cooldownDecimalFormat.format(var6))
                        .append(" more second");
                     long var35 = -6585040380020548379L;
                     var27.logError(var30.append(var6 == 1L ? "." : "s.").toString());
                     iq.toggle();
                  }
               }
            }
      }
   }

   public int parseGoldAmount(String string) {
      if (string != null && !string.isEmpty()) {
         int var2 = string.lastIndexOf(" ");
         if (var2 != -1) {
            string = string.substring(var2 + 1);
            int var3 = string.length() - 1;
            if (!string.isEmpty() && string.charAt(var3) == 'g') {
               String var4 = "§6§l";
               int var5 = string.lastIndexOf("§6§l");
               if (var5 != -1) {
                  var5 += "§6§l".length();
                  String var6 = string.substring(var5, var3);

                  try {
                     return Integer.parseInt(var6);
                  } catch (Exception var8) {
                  }
               }
            }
         }
      }

      return -1;
   }

   private long getShoutCooldownMillis() {
      RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      HypixelServerInfo var1 = RemixClientBootstrap.moduleManager.locrawListener.getServerInfo();
      if (var1 != null) {
         String var2 = var1.getMapName();
         if (!"LOBBY".equals(var2)) {
            switch (MinigamePacketEnumOrdinalTable.MINIGAME_ORDINALS[var1.getGameType().ordinal()]) {
               case 1:
                  if (!var2.equals("BEDWARS_EIGHT_ONE")) {
                     long var6 = -2234154671628072591L;
                     return 60L;
                  }
                  break;
               case 2:
                  long var4 = -3775490796801632138L;
                  return 3L;
               case 3:
                  if (var2.equals("PVP_CTW")) {
                     long var3 = 1633059040477992742L;
                     return 10L;
                  }
                  break;
               case 4:
                  if (var2.equals("TEAMS")) {
                     return 90L;
                  }
            }
         }
      }

      long var5 = 6907642804746804807L;
      return 0L;
   }

   private static void clickPlayAgain(ChatComponentText wh) {
      minecraft.thePlayer.sendChatMessage(wh.getChatStyle().getChatClickEvent().getValue());
   }

   private static void sendGgMessage() {
      minecraft.thePlayer.sendChatMessage("gg");
   }

   public boolean hasGoldAmount(Entity gL) {
      return this.extractGoldAmount(gL) != -1;
   }

   public AutoHypixel() {
      super("AutoHypixel", CategoryPanelState.create(ClientModuleCategory.EXPLOIT));
      this.delaySetting = new Setting("Delay", this, 3000.0, 0.0, 5000.0, 50.0);
      this.autoPlayAgainSetting = new Setting("Play", this, true);
      this.bountyHunterSetting = new Setting("BountyHunter", this, true);
      this.languageSetting = new Setting("Language", this, true);
      this.connectedMessageSetting = new Setting("ConnectedMsg", this, false);
      this.adBlockerSetting = new Setting("AdBlocker", this, false);
      this.npcHiderSetting = new Setting("NPCHider", this, false);
      this.pitAntiLagSetting = new Setting("PitAntiLag", this, false);
      this.shoutBlockerSetting = new Setting("ShoutBlocker", this, false);
      this.autoGgSetting = new Setting("GG", this, true);
      this.spectatorCommandMessage = "You are not allowed to use commands as a spectator!";
      this.shoutNotStartedMessage = "You can't shout until the game has started!";
      this.shoutBeforeGameMessage = "You can't use /shout before the game has started.";
      this.shoutGameFinishedMessage = "You can't use /shout after the game has finished.";
      this.advertisementPattern = Pattern.compile(
         "(?:/?)(((party join|join party)|p join|(guild join)|(join guild)|g join) \\w{1,16})|(twitch.tv)|(youtube.com|youtu.be)|(/(visit|ah) \\w{1,16}|(visit /\\w{1,16})|(/gift))",
         2
      );
      this.nextShoutTime = 0L;
      this.cooldownDecimalFormat = new DecimalFormat("#.#");
      this.rankKeywords = Arrays.asList("mvp", "vip");
      this.advertisementKeywords = Arrays.asList("give", "please", "pls", "plz", "gift");
      this.scheduler = Executors.newSingleThreadScheduledExecutor();
      this.autoGgTriggers = new String[]{
         "1st Killer - ",
         "1st Place - ",
         "Winner: ",
         " - Damage Dealt - ",
         "Winning Team -",
         "1st - ",
         "Winners: ",
         "Winner: ",
         "Winning Team: ",
         " won the game!",
         "Top Seeker: ",
         "1st Place: ",
         "Last team standing!",
         "Winner #1 (",
         "Top Survivors",
         "Winners - ",
         "Sumo Duel -"
      };
      this.setDisplayName("Auto Hypixel");
      this.setVisible(false);
      this.currentChatMessage = "You are currently connected to server \\S+|Sending to server \\S+\\.{3}";
      this.connectedMessagePattern = Pattern.compile(this.currentChatMessage);
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onPacket(UnusedMarkerInterfaceImpl lpt3) {
      if (this.languageSetting.getBooleanValue() && this.compressionEnabled && HypixelDetector.isHypixelServer()) {
         minecraft.thePlayer.sendChatMessage("/language " + this.languageTypeSetting.getModeValue().toString());
         this.compressionEnabled = false;
      }
   }

   public int extractGoldAmount(Entity gL) {
      NetworkPlayerInfo var2 = minecraft.getNetHandler().getPlayerInfo(gL.getUniqueID());
      if (var2 == null) {
         return -1;
      }

      ScorePlayerTeam var3 = var2.getPlayerTeam();
      return var3 == null ? -1 : this.parseGoldAmount(var3.getColorSuffix());
   }
}
