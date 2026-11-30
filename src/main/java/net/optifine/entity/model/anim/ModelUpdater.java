package net.optifine.entity.model.anim;

import net.optifine.entity.model.anim.IModelResolver;
import net.optifine.entity.model.anim.ModelVariableUpdater;

public class ModelUpdater {
   private ModelVariableUpdater[] modelVariableUpdaters;

   public ModelUpdater(ModelVariableUpdater[] amodelvariableupdater) {
      this.modelVariableUpdaters = amodelvariableupdater;
   }

   public void update() {
      for(int i = 0; i < this.modelVariableUpdaters.length; ++i) {
         ModelVariableUpdater modelvariableupdater = this.modelVariableUpdaters[i];
         modelvariableupdater.update();
      }

   }

   public boolean initialize(IModelResolver imodelresolver) {
      for(int i = 0; i < this.modelVariableUpdaters.length; ++i) {
         ModelVariableUpdater modelvariableupdater = this.modelVariableUpdaters[i];
         if(!modelvariableupdater.initialize(imodelresolver)) {
            return false;
         }
      }

      return true;
   }
}
