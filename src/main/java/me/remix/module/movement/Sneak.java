package me.remix.module.movement;

import me.remix.client.RemixClientBootstrap;
import me.remix.event.EventHandler;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.module.render.Rotation;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.enums.BlockUpdateStrategy;
import me.remix.util.enums.PhaseMode;
import me.remix.util.enumval.EventEnumOrdinalTable;
import me.remix.util.movement.PlayerMovementCalculator;
import net.minecraft.network.play.client.C0BPacketEntityAction;
import net.minecraft.network.play.client.C0BPacketEntityAction.Action;
import xyz.vladymyr.velix.event.PositionPhasedEventListener;

public final class Sneak extends ToggleableModule {
   private boolean sneaking;
   private Setting<PhaseMode> modeSetting = new Setting<>("Mode", this, PhaseMode.SOLID);

   public Sneak() {
      super("Sneak", CategoryPanelState.create(ClientModuleCategory.HIDDEN));
   }

   @Override
   public void onToggle() {
      BlockUpdateStrategy.getOrdinalTable();
      super.onToggle();
      Rotation var2 = RemixClientBootstrap.moduleManager.rotation;
      if (this.modeSetting.getModeValue() == PhaseMode.PACKET) {
         if (minecraft.gameSettings.keyBindCommand.pressed) {
            minecraft.gameSettings.keyBindCommand.pressed = false;
            var2.sneaking = false;
         }
      } else {
         if (this.sneaking) {
            this.onKeyInput(new C0BPacketEntityAction(minecraft.thePlayer, Action.STOP_SNEAKING));
            this.sneaking = false;
         }

         minecraft.gameSettings.keyBindCommand.pressed = true;
         var2.sneaking = true;
         minecraft.gameSettings.keyBindCommand.pressed = false;
         var2.sneaking = false;
      }
   }

   @Override
   public String getSuffix() {
      return this.modeSetting.getModeValue().getDisplayName();
   }

   @EventHandler(mc = PositionPhasedEventListener.class)
   public void onPositionPhase(PositionPhasedEventListener hz) {
      BlockUpdateStrategy.getOrdinalTable();
      Rotation var3 = RemixClientBootstrap.moduleManager.rotation;
      switch (EventEnumOrdinalTable.EVENT_PHASE_ORDINALS[hz.getEventPhase().ordinal()]) {
         case 1:
            switch (EventEnumOrdinalTable.EVENT_TYPE_ORDINALS[this.modeSetting.getModeValue().ordinal()]) {
               case 1:
                  if (!minecraft.gameSettings.keyBindCommand.isPressed()) {
                     minecraft.gameSettings.keyBindCommand.pressed = true;
                     var3.sneaking = true;
                  }

                  return;
               case 2:
                  if (PlayerMovementCalculator.isSprinting()) {
                     this.onKeyInput(new C0BPacketEntityAction(minecraft.thePlayer, Action.STOP_SNEAKING));
                     this.sneaking = false;
                     var3.sneaking = false;
                  }
               case 3:
                  this.onKeyInput(new C0BPacketEntityAction(minecraft.thePlayer, Action.START_SNEAKING));
                  this.sneaking = true;
                  var3.sneaking = true;
                  return;
               default:
                  return;
            }
         case 2:
            switch (EventEnumOrdinalTable.EVENT_TYPE_ORDINALS[this.modeSetting.getModeValue().ordinal()]) {
               case 1:
                  if (!minecraft.gameSettings.keyBindCommand.isPressed()) {
                     minecraft.gameSettings.keyBindCommand.pressed = true;
                     var3.sneaking = true;
                  }
                  break;
               case 2:
                  this.onKeyInput(new C0BPacketEntityAction(minecraft.thePlayer, Action.START_SNEAKING));
                  this.sneaking = true;
                  var3.sneaking = true;
            }
      }
   }
}
