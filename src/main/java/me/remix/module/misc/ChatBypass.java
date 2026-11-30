package me.remix.module.misc;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import me.remix.event.EventHandler;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.HypixelDetector;
import me.remix.util.enums.FreecamMode;
import me.remix.util.enums.FriendFilterMode;
import me.remix.util.enums.PacketEventType;
import me.remix.util.enumval.EnumNametagModeMapping;
import net.minecraft.network.play.client.C01PacketChatMessage;

public final class ChatBypass extends ToggleableModule {
   private final Setting<FreecamMode> bypassModeSetting;
   private static final List<String> BLOCKED_WORDS = Lists.newArrayList(
      "nigger",
      "fuck",
      "nigga",
      "fucking",
      "niggers",
      "faggots",
      "faggot",
      "cunt",
      "retard",
      "hypixel",
      "mineplex",
      "dumbass",
      "bitch",
      "fucker",
      "shit",
      "dick",
      "clit",
      "penis",
      "hitler",
      "asshole",
      "ass",
      "herpes",
      "kkk",
      "fags",
      "fag",
      "porn",
      "redtube",
      "pornhub",
      "remixclient.xyz",
      "twat",
      "ez",
      "sex",
      "egirl",
      "pussy",
      "cock",
      "moron",
      "cum",
      "rape",
      "whore",
      "e-girl",
      "egirl"
   );
   private final String SAFE_SYMBOLS;
   private final Setting<FriendFilterMode> filterModeSetting = new Setting<>("Mode", this, FriendFilterMode.WHITELIST);

   private String obfuscateWithUnicode(String string) {
      PacketEventType.getEventId();
      String var3 = "";

      for (char var7 : string.toCharArray()) {
         var3 = var3 + this.obfuscateCharacter(var7);
      }

      return var3;
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacket(DirectionalPacketEntry iq) {
      if (iq.getPacketDirection() == PacketDirection.SENT && iq.getPacket() instanceof C01PacketChatMessage) {
         C01PacketChatMessage var3 = (C01PacketChatMessage)iq.getPacket();
         String var4 = var3.getMessage();
         if (!var4.startsWith(remixClient.dataDirectoryName)) {
            String[] var5 = var4.split(" ");
            StringBuilder var6 = new StringBuilder();

            for (String var10 : var5) {
               var6.append(this.shouldBypassWord(var10) ? this.obfuscateWord(var10) : var10).append(" ");
            }

            C01PacketChatMessage var11 = new C01PacketChatMessage(var6.toString());
            iq.setPacket(var11);
         }
      }
   }

   public static String randomInvisibleCharacter() {
      String var3;
      do {
         int var1;
         if (HypixelDetector.isHypixelServer()) {
            var1 = ThreadLocalRandom.current().nextInt(10000, 20000);
         } else {
            var1 = ThreadLocalRandom.current().nextInt(0, 45000);
         }

         char var2 = (char)var1;
         var3 = String.valueOf(var2);
      } while (minecraft.fontRendererObj.getStringWidth(var3) > 0);

      return var3;
   }

   public ChatBypass() {
      super("ChatBypass", new CategoryPanelState(ClientModuleCategory.MOVEMENT).setVisible(false));
      this.bypassModeSetting = new Setting<>("BypassMode", this, FreecamMode.INVISIBLE);
      this.SAFE_SYMBOLS = "(){}[]|";
      this.setDisplayName("Chat Bypass");
   }

   private boolean shouldBypassWord(String string) {
      return BLOCKED_WORDS.contains(string.toLowerCase()) || this.filterModeSetting.getModeValue() == FriendFilterMode.ALL && !string.startsWith("/");
   }

   private String obfuscateWord(String string) {
      PacketEventType.getDefaultEventId();
      StringBuilder var3 = new StringBuilder();
      switch (EnumNametagModeMapping.ORDINAL_LOOKUP[this.bypassModeSetting.getModeValue().ordinal()]) {
         case 1:
            String[] var4 = string.split("");

            for (String var8 : var4) {
               var3.append(var8).append(randomInvisibleCharacter());
            }
            break;
         case 2:
            var3.append(this.obfuscateWithUnicode(string));
      }

      return var3.toString();
   }

   private String obfuscateCharacter(char character) {
      if (character >= '!' && character <= 128) {
         return "(){}[]|".contains(Character.toString(character)) ? "" + character : new String(Character.toChars(character + 'ﻠ'));
      } else {
         return "" + character;
      }
   }
}
