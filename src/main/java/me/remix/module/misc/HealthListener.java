package me.remix.module.misc;

import java.util.List;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.config.EnumConfigModeLookup;
import me.remix.event.EventHandler;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.module.movement.Blink;
import me.remix.module.movement.Flight;
import me.remix.module.render.HudModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.enums.RenderMode;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.DataWatcher.WatchableObject;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S1CPacketEntityMetadata;

public final class HealthListener extends ToggleableModule {
   public HealthListener() {
      super("HealthListener", new CategoryPanelState(ClientModuleCategory.WORLD).setVisible(false).withScrollOffset(0));
      RemixClientSecurityBootstrap.subscriberRegistry.unregisterSubscriber(this);
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacketReceive(DirectionalPacketEntry iq) {
      if (iq.getPacketDirection() == PacketDirection.RECEIVED) {
         Packet var3 = iq.getPacket();
         if (var3 instanceof S1CPacketEntityMetadata) {
            S1CPacketEntityMetadata var4 = (S1CPacketEntityMetadata)iq.getPacket();
            int var5 = var4.getEntityId();
            List var6 = var4.func_149376_c();
            if (var6 != null && !var6.isEmpty()) {
               for (Object _obj_38 : var6) {
                  WatchableObject var8 = (WatchableObject)_obj_38;
                  if (var8 != null && var8.getDataValueId() == 6) {
                     Object var9 = var8.getObject();
                     if (var9 instanceof Float) {
                        float var10 = (Float)var9;
                        HudModule var11 = RemixClientBootstrap.moduleManager.hud;
                        boolean var12 = var11.isVisible() && RemixClientBootstrap.moduleManager.hud.damageIndicatorsSetting.getBooleanValue();
                        if (var10 <= 0.0F) {
                           if (var12 && minecraft.theWorld != null) {
                              Entity var13 = minecraft.theWorld.getEntityByID(var5);
                              if (var13 != null) {
                                 RemixClientBootstrap.moduleManager.hud.addDamageParticle(var13, "Death!", -43691);
                              }
                           }
                        } else if (minecraft.theWorld != null) {
                           Entity var18 = minecraft.theWorld.getEntityByID(var5);
                           if (var18 instanceof EntityLivingBase) {
                              EntityLivingBase var14 = (EntityLivingBase)var18;
                              float var15 = var10 - var14.getHealth();
                              if (var15 != 0.0F) {
                                 if (var12) {
                                    var11.spawnDamageParticle(var18, var15);
                                 }

                                 if (var15 < 0.0F && minecraft.thePlayer.getEntityId() == var5) {
                                    Flight var16 = RemixClientBootstrap.moduleManager.flight;
                                    if (var16.isVisible() && var16.blinkModeSetting.getModeValue() == RenderMode.DAMAGE) {
                                       var16.flushBlinkPackets();
                                    }

                                    Blink var17 = RemixClientBootstrap.moduleManager.blink;
                                    if (var17.isVisible()) {
                                       switch (EnumConfigModeLookup.CONFIG_MODE_LOOKUP[var17.onDamageStrategySetting.getModeValue().ordinal()]) {
                                          case 1:
                                             var17.updateBlinkState(false, true);
                                             break;
                                          case 2:
                                             var17.updateBlinkState(true, false);
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
