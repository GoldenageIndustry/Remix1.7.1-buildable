package me.remix.module.movement;

import me.remix.event.EventHandler;
import me.remix.event.EventPriority;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.enums.BlockUpdateStrategy;
import me.remix.util.enumval.PacketDirectionOrdinalTable;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import xyz.vladymyr.velix.util.event.PhasedTripleDoubleState;

public final class Unstuck extends ToggleableModule {
   private int flagCount;
   private final Setting automatedSetting;
   private final Setting delaySetting = new Setting("Delay", this, 500.0, 50.0, 1000.0, 50.0);

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacket(DirectionalPacketEntry iq) {
      BlockUpdateStrategy.getOrdinalTable();
      Packet var3 = iq.getPacket();
      switch (PacketDirectionOrdinalTable.PACKET_DIRECTION_ORDINALS[iq.getPacketDirection().ordinal()]) {
         case 1:
            if (var3 instanceof C03PacketPlayer && (this.isStuck() || !this.automatedSetting.getBooleanValue())) {
               iq.setEnabled(true);
            }
            break;
         case 2:
            if (var3 instanceof S08PacketPlayerPosLook) {
               if (!this.stopwatch.hasElapsed((long)this.delaySetting.getNumberValue())) {
                  this.flagCount++;
               } else {
                  this.flagCount = 0;
               }

               this.stopwatch.reset();
            }
      }
   }

   private boolean isStuck() {
      return this.flagCount > 5 && !this.stopwatch.hasElapsed((long)this.delaySetting.getNumberValue());
   }

   public Unstuck() {
      super("Unstuck", CategoryPanelState.create(ClientModuleCategory.HIDDEN));
      this.automatedSetting = new Setting("Automated", this, true);
   }

   @EventHandler(mc = PhasedTripleDoubleState.class, afS = EventPriority.HIGHEST)
   public void onMove(PhasedTripleDoubleState hA) {
      if (this.isStuck() || !this.automatedSetting.getBooleanValue()) {
         EntityPlayerSP var2 = minecraft.thePlayer;
         hA.setFirstValue(var2.motionX = 0.0);
         hA.setThirdValue(var2.motionY = 0.0);
         hA.setSecondValue(var2.motionZ = 0.0);
      }
   }
}
