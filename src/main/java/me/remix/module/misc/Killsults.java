package me.remix.module.misc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import me.remix.client.RemixClientBootstrap;
import me.remix.command.CommandManager;
import me.remix.event.EventHandler;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.network.play.client.C01PacketChatMessage;
import net.minecraft.network.play.server.S02PacketChat;
import net.minecraft.util.ChatComponentText;

public final class Killsults extends ToggleableModule {
   private final String[] killMessageTemplates;
   public static List<String> activeKillsults = new ArrayList<>();
   private int unusedCounter;
   public static List<String> defaultKillsults = new ArrayList<>();
   private static ScheduledExecutorService SCHEDULER = Executors.newSingleThreadScheduledExecutor();
   private final Setting delaySetting = new Setting("Delay", this, 3000.0, 0.0, 5000.0, 50.0);
   private final Setting allowRepetitionsSetting = new Setting("AllowRepetitions", this, true);

   @Override
   public void initializeModule() {
      super.initializeModule();
      GuiNewChat var1 = minecraft.ingameGUI.getChatGUI();
      if (minecraft.theWorld != null && minecraft.thePlayer != null && var1 != null && RemixClientBootstrap.commandManager != null) {
         CommandManager.logError("Don't forget that you can use the .kst command to add your own killsults!");
      }
   }

   private static void sendDelayedKillsult(String string) {
      minecraft.thePlayer.sendChatMessage(string);
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacket(DirectionalPacketEntry iq) {
      if (iq.getPacketDirection() == PacketDirection.SEND && iq.getPacket() instanceof C01PacketChatMessage) {
         this.stopwatch.reset();
      }

      if (iq.getPacketDirection() == PacketDirection.RECEIVED && iq.getPacket() instanceof S02PacketChat) {
         S02PacketChat var3 = (S02PacketChat)iq.getPacket();
         List var4 = var3.getChatComponent().getSiblings();
         if (var4.size() == 4) {
            String var5 = ((ChatComponentText)var4.get(var4.size() - 4)).getChatComponentText_TextValue().replace(" ", "");
            String var6 = ((ChatComponentText)var4.get(var4.size() - 3)).getChatComponentText_TextValue();
            String var7 = ((ChatComponentText)var4.get(var4.size() - 2)).getChatComponentText_TextValue();
            if (var6.endsWith("by ") && var7.equalsIgnoreCase(minecraft.thePlayer.getName())) {
               boolean var8 = this.allowRepetitionsSetting.getBooleanValue();
               if (!var8 && activeKillsults.isEmpty()) {
                  activeKillsults = new ArrayList<>(defaultKillsults);
               }

               int var9 = ThreadLocalRandom.current().nextInt(activeKillsults.size());
               String var10 = activeKillsults.get(var9);
               String var11 = String.format(var10, var5);
               if (!this.stopwatch.hasElapsed((long)this.delaySetting.getNumberValue())) {
                  Runnable var12 = () -> sendDelayedKillsult(var11);
                  SCHEDULER.schedule(var12, (long)this.delaySetting.getNumberValue() - this.stopwatch.elapsedMs(), TimeUnit.MILLISECONDS);
               } else {
                  minecraft.thePlayer.sendChatMessage(var11);
                  this.stopwatch.reset();
               }

               if (!var8) {
                  activeKillsults.remove(var9);
               }
            }
         }
      }
   }

   public Killsults() {
      super("KillSults", CategoryPanelState.create(ClientModuleCategory.EXPLOIT));
      this.killMessageTemplates = new String[]{
         " was struck down by %s.", " was filled full of lead by %s.", " was thrown into the void by %s.", " was killed by %s."
      };
      this.setDisplayName("Kill Sult");
   }

   static {
      activeKillsults.addAll(
         Arrays.asList(
            "Do you practise being this ugly %s?",
            "Buy Remix-Client, slave . . .",
            "So hows it like being in spectator, %s?",
            "Did your parents ever ask you to run away from home %s?",
            "Is your ass jealous of the amount of shit that just came out of your mouth %s?",
            "How did you get here %s? Did someone leave your cage open?",
            "Keep barking %s, someday u might say something intelligent.",
            "I can understand why your parents abused you %s.",
            "%s I'm gonna rip you apart, tear out your heart and then bringing back california 2."
         )
      );
      defaultKillsults.addAll(activeKillsults);
   }
}
