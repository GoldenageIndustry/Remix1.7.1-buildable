package me.remix.module.combat;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import me.remix.client.RemixClientBootstrap;
import me.remix.event.EventHandler;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.module.movement.Flight;
import me.remix.module.movement.Speed;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.enums.KeepSprintMode;
import me.remix.util.movement.PlayerMovementCalculator;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class Regen extends ToggleableModule {
   private final List<Packet> queuedPackets;
   private final Setting healthSetting;
   private final Setting<KeepSprintMode> modeSetting = new Setting<>("Mode", this, KeepSprintMode.FLAG);
   private final Setting packetsSetting;

   private boolean canRegen() {
      return minecraft.thePlayer.onGround
         && minecraft.thePlayer.getHealth() < this.healthSetting.getNumberValue()
         && minecraft.thePlayer.getFoodStats().getFoodLevel() > 17
         && minecraft.thePlayer.isCollidedVertically;
   }

   public Regen() {
      super("Regen", CategoryPanelState.create(ClientModuleCategory.COMBAT));
      this.healthSetting = new Setting("Health", this, 16.0, 1.0, 20.0, 1.0);
      this.packetsSetting = new Setting("Packets", this, 60.0, 1.0, 500.0, 1.0);
      this.queuedPackets = new ArrayList<>();
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      if (this.canRegen()) {
         Speed var3 = RemixClientBootstrap.moduleManager.speed;
         Flight var4 = RemixClientBootstrap.moduleManager.flight;
         int var5 = (int)this.packetsSetting.getNumberValue();
         if (!var3.isVisible() && !var4.isVisible() && !PlayerMovementCalculator.isSprinting()) {
            for (int var6 = 0; var6 < var5; var6++) {
               this.onRender(
                  new C04PacketPlayerPosition(minecraft.thePlayer.posX, minecraft.thePlayer.posY, minecraft.thePlayer.posZ, minecraft.thePlayer.onGround)
               );
               if (this.modeSetting.getModeValue() == KeepSprintMode.VANILLA) {
                  double var7 = minecraft.thePlayer.motionY >= 0.0
                     ? 10.0F + ThreadLocalRandom.current().nextFloat()
                     : -10.0F - ThreadLocalRandom.current().nextFloat();
                  this.onRender(
                     new C04PacketPlayerPosition(
                        minecraft.thePlayer.posX, minecraft.thePlayer.posY + var7, minecraft.thePlayer.posZ, minecraft.thePlayer.onGround
                     )
                  );
               }
            }
         }
      }
   }
}
