package me.remix.module.misc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringJoiner;
import me.remix.command.CommandManager;
import me.remix.event.EventHandler;
import me.remix.event.impl.PacketDirection;
import me.remix.event.impl.PacketEventTargetType;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.EnumTypeLookup;
import me.remix.util.MathUtils;
import me.remix.util.enums.PacketEventType;
import me.remix.util.enums.TextMode;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.play.client.C14PacketTabComplete;
import net.minecraft.network.play.server.S3APacketTabComplete;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class Spammer extends ToggleableModule {
   private Setting<PacketEventTargetType> targetPlayerModeSetting;
   private Setting<TextMode> antiSpamModeSetting;
   public static String chatMessageTemplate = "Smega Client by LeakingPeePee";
   private List<String> targetPlayerNames;
   private Setting antiSpamEnabledSetting;
   private int nextPlayerIndex;
   private Setting delaySetting;

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      if (this.stopwatch.hasElapsedAndReset((long)this.delaySetting.getNumberValue())) {
         if (chatMessageTemplate.contains("%player%")) {
            switch (EnumTypeLookup.ENTITY_TYPE_LOOKUP[this.targetPlayerModeSetting.getModeValue().ordinal()]) {
               case 1:
                  if (!this.targetPlayerNames.isEmpty()) {
                     this.targetPlayerNames.clear();
                  }

                  for (Entity var7 : minecraft.theWorld.getLoadedEntityList()) {
                     if (var7 != minecraft.thePlayer && var7 instanceof EntityPlayer && !var7.getName().contains("§")) {
                        this.targetPlayerNames.add(var7.getName());
                     }
                  }
                  break;
               case 2:
                  this.onRender(new C14PacketTabComplete("/"));
                  break;
               case 3:
                  if (!this.targetPlayerNames.isEmpty()) {
                     this.targetPlayerNames.clear();
                  }

                  for (NetworkPlayerInfo var4 : minecraft.getNetHandler().getPlayerInfoMap()) {
                     if (!var4.getGameProfile().getName().equalsIgnoreCase(minecraft.thePlayer.getName()) && !var4.getGameProfile().getName().contains("§")) {
                        this.targetPlayerNames.add(var4.getGameProfile().getName());
                     }
                  }
            }

            if (!this.targetPlayerNames.isEmpty()) {
               if (this.nextPlayerIndex >= this.targetPlayerNames.size()) {
                  this.nextPlayerIndex = 0;
               }

               String var6 = chatMessageTemplate.replaceAll("%player%", this.targetPlayerNames.get(this.nextPlayerIndex));
               minecraft.thePlayer.sendChatMessage(this.antiSpamEnabledSetting.getBooleanValue() ? this.applyAntiSpamFormatting(var6) : var6);
               this.nextPlayerIndex++;
               if (this.nextPlayerIndex >= this.targetPlayerNames.size()) {
                  this.nextPlayerIndex = 0;
               }
            } else {
               CommandManager.logError("There are currently no players!");
            }
         } else {
            minecraft.thePlayer
               .sendChatMessage(this.antiSpamEnabledSetting.getBooleanValue() ? this.applyAntiSpamFormatting(chatMessageTemplate) : chatMessageTemplate);
         }
      }
   }

   private String applyAntiSpamFormatting(String string) {
      PacketEventType.getEventId();
      String var3 = "";
      switch (EnumTypeLookup.CHAT_TYPE_LOOKUP[this.antiSpamModeSetting.getModeValue().ordinal()]) {
         case 1:
            var3 = "[" + (int)MathUtils.randomBetween(0.0F, 10000.0F) + "] " + string + " [" + (int)MathUtils.randomBetween(0.0F, 10000.0F) + "]";
            break;
         case 2:
            String[] var4 = string.split("(?<=\\G...)");
            String var5 = this.joinWithZeroWidthSeparator(var4);
            var3 = var5;
      }

      return var3;
   }

   private String joinWithZeroWidthSeparator(CharSequence... arr) {
      StringJoiner var3 = new StringJoiner(ChatBypass.randomInvisibleCharacter());
      CharSequence[] var4 = arr;
      PacketEventType.getDefaultEventId();

      for (CharSequence var7 : var4) {
         var3.add(var7);
      }

      return var3.toString();
   }

   public Spammer() {
      super("Spammer", CategoryPanelState.create(ClientModuleCategory.MOVEMENT));
      PacketEventType.getEventId();
      this.targetPlayerNames = new ArrayList<>();
      this.antiSpamModeSetting = new Setting<>("AntiSpam", this, TextMode.NUMBERS);
      this.targetPlayerModeSetting = new Setting<>("Player", this, PacketEventTargetType.LOADED_ENTITY);
      this.delaySetting = new Setting("Delay", this, 500.0, 50.0, 10000.0, 50.0);
      this.antiSpamEnabledSetting = new Setting("Anti Spam", this, true);
      this.nextPlayerIndex = 0;
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacketReceive(DirectionalPacketEntry iq) {
      if (iq.getPacketDirection() == PacketDirection.RECEIVED
         && this.targetPlayerModeSetting.getModeValue() == PacketEventTargetType.TAB_LIST
         && iq.getPacket() instanceof S3APacketTabComplete) {
         S3APacketTabComplete var2 = (S3APacketTabComplete)iq.getPacket();
         this.targetPlayerNames = Arrays.asList(var2.func_149630_c());
      }
   }
}
