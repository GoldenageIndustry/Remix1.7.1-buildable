package me.remix.module.render;

import java.time.LocalDateTime;
import me.remix.event.EventHandler;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.RotationModeOrdinalMap;
import me.remix.util.enums.BlockUpdateMode;
import net.minecraft.network.play.server.S03PacketTimeUpdate;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class WorldTime extends ToggleableModule {
   private final Setting worldTimeSetting;
   private final Setting<BlockUpdateMode> blockUpdateModeSetting = new Setting<>("Mode", this, BlockUpdateMode.CUSTOM);
   private final Setting<Boolean> disableWeatherSetting;

   public WorldTime() {
      super("WorldTime", new CategoryPanelState(ClientModuleCategory.PLAYER).setVisible(false));
      this.worldTimeSetting = new Setting("WorldTime", this, 6.0, 0.0, 23.0, 1.0);
      this.disableWeatherSetting = new Setting<>("DisableWeather", this, true);
      this.setDisplayName("Day Time");
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      if (minecraft.theWorld != null) {
         if (this.disableWeatherSetting.getBooleanValue()) {
            minecraft.theWorld.loadedEntityList.clear();
            minecraft.theWorld.setRainStrength(0.0F);
         }

         switch (RotationModeOrdinalMap.ORDINAL_LOOKUP[this.blockUpdateModeSetting.getModeValue().ordinal()]) {
            case 1:
            default:
               long var2 = (long)(this.worldTimeSetting.getNumberValue() * 1000.0);
            case 2:
               LocalDateTime var5 = LocalDateTime.now();
               long var6 = var5.getHour() * 1000;
               long var8 = (long)(var5.getMinute() / 60.0 * 1000.0);
               long var10 = (long)(var5.getSecond() / 60.0 * 100.0);
               long var12 = var6 + var8 + var10;
               minecraft.theWorld.setWorldTime(var12);
         }
      }
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacket(DirectionalPacketEntry iq) {
      if (minecraft.theWorld != null && iq.getPacketDirection() == PacketDirection.RECEIVED && iq.getPacket() instanceof S03PacketTimeUpdate) {
         iq.toggle();
      }
   }
}
