package me.remix.module.player;

import java.util.Collection;
import me.remix.event.EventHandler;
import me.remix.event.EventPhase;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.movement.PlayerMovementCalculator;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import xyz.vladymyr.velix.event.PositionPhasedEventListener;

public final class PotionSaverModule extends ToggleableModule {
   private int goodEffectCount;
   private boolean potionSavingActive;
   private int badEffectCount;

   @EventHandler(mc = PositionPhasedEventListener.class)
   public void onPositionPhase(PositionPhasedEventListener hz) {
      if (hz.getEventPhase() == EventPhase.ENUM_VALUES) {
         EntityPlayerSP var3 = minecraft.thePlayer;
         Collection var4 = var3.getActivePotionEffects();
         this.potionSavingActive = !PlayerMovementCalculator.isSprinting()
            && var4.size() > 0
            && !var3.isUsingItem()
            && !var3.isSwingInProgress
            && !hz.hasPositionChanged();
         Potion[] var5 = Potion.potionTypes;

         for (Object _obj_32 : var4) {
            PotionEffect var7 = (PotionEffect)_obj_32;
            Potion var8 = var5[var7.getPotionID()];
            if (var8.isUsable()) {
               this.goodEffectCount++;
            } else if (var8.isBadEffect()) {
               this.badEffectCount++;
            }
         }

         hz.setEnabled(this.shouldCancelPositionUpdate());
         if (!this.potionSavingActive) {
            this.goodEffectCount = 0;
            this.badEffectCount = 0;
         }
      }
   }

   @Override
   public void onToggle() {
      super.onToggle();
      this.potionSavingActive = false;
      this.goodEffectCount = 0;
      this.badEffectCount = 0;
   }

   public boolean shouldCancelPositionUpdate() {
      return this.goodEffectCount >= this.badEffectCount && this.potionSavingActive;
   }

   public PotionSaverModule() {
      super("PotionSaver", CategoryPanelState.create(ClientModuleCategory.EXPLOIT));
      this.setDisplayName("Potion Saver");
   }
}
