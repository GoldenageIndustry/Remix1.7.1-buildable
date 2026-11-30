package me.remix.module.misc;

import java.util.List;
import me.remix.client.RemixClientBootstrap;
import me.remix.event.EventHandler;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.module.combat.AntiBot;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.BlockPos;
import net.minecraft.world.WorldSettings.GameType;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class HackerDetector extends ToggleableModule {
   private final Setting noSlowdownSetting;
   private final Setting autoArmorSetting;
   private final Setting flightHoverSetting = new Setting("FlightHover", this, true);
   private final Setting sprintDirectionSetting = new Setting("SprintDirection", this, false);
   private final Setting impossiblePitchSetting;
   private final Setting groundSpoofSetting;
   private final Setting predictionSetting;

   public HackerDetector() {
      super("HackerDetector", CategoryPanelState.create(ClientModuleCategory.EXPLOIT));
      this.noSlowdownSetting = new Setting("NoSlowdown", this, false);
      this.predictionSetting = new Setting("Prediction", this, false);
      this.groundSpoofSetting = new Setting("GroundSpoof", this, false);
      this.impossiblePitchSetting = new Setting("ImpossiblePitch", this, false);
      this.autoArmorSetting = new Setting("AutoArmor", this, false);
      this.setDisplayName("Hacker Detector");
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      AntiBot var3 = RemixClientBootstrap.moduleManager.antiBot;
      NetHandlerPlayClient var4 = minecraft.getNetHandler();
      List var5 = minecraft.theWorld.playerEntities;
      int var6 = 0;

      for (int var7 = var5.size(); var6 < var7; var6++) {
         EntityPlayer var8 = (EntityPlayer)var5.get(var6);
         NetworkPlayerInfo var9 = var4.getPlayerInfo(var8.getUniqueID());
         GameType var10 = var9 != null ? var9.getGameType() : GameType.NOT_SET;
         if (!var8.isInvisible()
            && var10.isSurvivalOrAdventure()
            && var8.isEntityAlive()
            && var8 != minecraft.thePlayer
            && (!var3.isVisible() || !var3.isBot(var8))) {
            RemixClientBootstrap.cheatDetectionManager
               .detectModules(
                  var8,
                  this.flightHoverSetting,
                  this.predictionSetting,
                  this.impossiblePitchSetting,
                  this.sprintDirectionSetting,
                  this.groundSpoofSetting,
                  this.noSlowdownSetting,
                  this.autoArmorSetting
               );
         }
      }
   }
}
