package me.remix.module.render;

import me.remix.event.EventHandler;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.module.render.enums.FullbrightMode;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.enums.TrajectoryShapeMode;
import me.remix.util.enumval.FullbrightModeEnumOrdinals;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.WorldProvider;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class Fullbright extends ToggleableModule {
   private final Setting<FullbrightMode> modeSetting = new Setting<>("Mode", this, FullbrightMode.WORLD);
   private final PotionEffect nightVisionEffect = new PotionEffect(Potion.nightVision.id, 2147483647, 0);
   private boolean potionApplied;

   public Fullbright() {
      super("FullBright", new CategoryPanelState(ClientModuleCategory.RENDER).setVisible(false));
      this.setDisplayName("Full Bright");
      this.nightVisionEffect.setPotionDurationMax(true);
   }

   @Override
   public void onToggle() {
      label14: {
         super.onToggle();
         String var10000 = TrajectoryShapeMode.getDecryptionKey();
         WorldClient var2 = minecraft.theWorld;
         String var1 = var10000;
         if (this.potionApplied) {
            minecraft.thePlayer.removePotionEffect(Potion.nightVision.id);
            if (var1 != null) {
               break label14;
            }
         }

         if (var2 != null) {
            var2.provider.registerWorld(var2);
         }
      }

      this.potionApplied = false;
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      String var10000 = TrajectoryShapeMode.getDecryptionKey();
      WorldClient var3 = minecraft.theWorld;
      EntityPlayerSP var4 = minecraft.thePlayer;
      String var2 = var10000;
      WorldProvider var5 = var3.provider;
      switch (FullbrightModeEnumOrdinals.FULLBRIGHT_MODE_ORDINALS[this.modeSetting.getModeValue().ordinal()]) {
         case 1:
            if (!var4.isPotionActive(Potion.nightVision)) {
               float[] var6 = var5.getLightBrightnessTable();
               int var7 = 0;
               int var8 = var6.length;

               while (var7 < var8) {
                  float var9 = var6[var7];
                  if (var9 != 10.0F) {
                     var6[var7] = 10.0F;
                  }

                  var7++;
                  if (var2 == null) {
                     break;
                  }
               }
            }

            if (this.potionApplied || var4.isPotionActive(Potion.nightVision)) {
               var4.removePotionEffect(Potion.nightVision.id);
            }

            this.potionApplied = false;
            if (var2 != null) {
               break;
            }
         case 2:
            var4.addPotionEffect(this.nightVisionEffect);
            if (!this.potionApplied) {
               var5.registerWorld(var3);
            }

            this.potionApplied = true;
      }
   }
}
