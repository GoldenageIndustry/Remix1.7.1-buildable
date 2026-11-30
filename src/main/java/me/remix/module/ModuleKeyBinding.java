package me.remix.module;

public final class ModuleKeyBinding {
   public int keyCode;
   public Module module;

   public ModuleKeyBinding(Module cOM2, int integer) {
      Module.getWorldEntities();
      this.module = cOM2;
      this.keyCode = integer;
   }
}
