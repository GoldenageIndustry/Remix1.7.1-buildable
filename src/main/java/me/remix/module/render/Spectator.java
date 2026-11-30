package me.remix.module.render;

import me.remix.client.RemixClientBootstrap;
import me.remix.command.CommandManager;
import me.remix.event.EventHandler;
import me.remix.event.holder.InputPacketHolder;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.InputButtonType;
import me.remix.util.enums.TrajectoryShapeMode;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;

public final class Spectator extends ToggleableModule {
   private Entity spectatedEntity;

   @EventHandler(mc = InputPacketHolder.class)
   public void onInputPacket(InputPacketHolder im) {
      String var10000 = TrajectoryShapeMode.getDecryptionKey();
      InputButtonType var3 = im.getInputButtonType();
      String var2 = var10000;
      if (var3 == InputButtonType.ENUM_4 && minecraft.getRenderViewEntity() == minecraft.thePlayer) {
         MovingObjectPosition var4 = minecraft.objectMouseOver;
         if (var4.typeOfHit == MovingObjectType.ENTITY && this.canSpectate(var4.entityHit)) {
            this.spectatedEntity = var4.entityHit;
            minecraft.setRenderViewEntity(this.spectatedEntity);
         }

         if (var2 != null) {
            return;
         }
      }

      if (var3 == InputButtonType.ENUM_3 && this.spectatedEntity != null) {
         minecraft.setRenderViewEntity(minecraft.thePlayer);
         this.spectatedEntity = null;
      }
   }

   @Override
   public void initializeModule() {
      super.initializeModule();
      GuiNewChat var1 = Minecraft.getMinecraft().ingameGUI.getChatGUI();
      if (var1 != null && RemixClientBootstrap.commandManager != null) {
         CommandManager.logError("Click someone to spectate them.");
      }
   }

   public Spectator() {
      super("Spectator", new CategoryPanelState(ClientModuleCategory.RENDER).setVisible(false));
   }

   @Override
   public void onToggle() {
      super.onToggle();
      minecraft.setRenderViewEntity(minecraft.thePlayer);
      this.spectatedEntity = null;
   }

   private boolean canSpectate(Entity gL) {
      return gL instanceof EntityPlayer
         && gL != minecraft.thePlayer
         && gL != RemixClientBootstrap.moduleManager.freecam.fakePlayer
         && gL != RemixClientBootstrap.moduleManager.blink.blinkGhostPlayer;
   }
}
