package me.remix.module.combat;

import java.util.UUID;
import me.remix.module.Module;
import me.remix.module.ModuleCategory;
import net.minecraft.entity.player.EntityPlayer;

public class ImpossiblePitchModule extends Module {
   public ImpossiblePitchModule() {
      super("ImpossiblePitch", "AimImpossiblePitch", "Aim (Impossible Pitch)", ModuleCategory.MISC);
   }

   @Override
   public int getKeyBind() {
      return 1;
   }

   @Override
   public int getModuleId() {
      return 1;
   }

   @Override
   public boolean isGroundSpoofing(EntityPlayer iu, UUID uUID) {
      return Math.abs(iu.rotationPitch) > 90.0F;
   }
}
