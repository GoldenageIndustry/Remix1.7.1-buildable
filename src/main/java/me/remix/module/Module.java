package me.remix.module;

import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;

public abstract class Module {
   private ModuleCategory category;
   private static Entity[] loadedEntities;
   private final String description;
   private final String name;
   private final String suffix;

   public abstract boolean isGroundSpoofing(EntityPlayer var1, UUID var2);

   public ModuleCategory getCategory() {
      return this.category;
   }

   public static Entity[] getWorldEntities() {
      return loadedEntities;
   }

   public static void setLoadedEntities(Entity[] arr) {
      loadedEntities = arr;
   }

   public abstract int getKeyBind();

   public String getName() {
      return this.description;
   }

   public String getSuffix() {
      return this.suffix;
   }

   public Module(String string1, String string2, String string3, ModuleCategory r) {
      getWorldEntities();
      this.name = string1;
      this.suffix = string2;
      this.description = string3;
      this.category = r;
   }

   public abstract int getModuleId();

   public String getDescription() {
      return this.name;
   }
}
