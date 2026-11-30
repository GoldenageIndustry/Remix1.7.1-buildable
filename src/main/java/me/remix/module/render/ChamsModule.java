package me.remix.module.render;

import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.chat.ChatBypassScope;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityGolem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;

public final class ChamsModule extends ToggleableModule {
   public final Setting localPlayerSetting;
   private final Setting hostileMobsSetting;
   private final Setting animalsSetting;
   private final Setting neutralEntitiesSetting;
   public final Setting storageSetting;
   public final Setting alphaSetting;
   public final Setting<ChatBypassScope> colorModeSetting = new Setting<>("Color", this, ChatBypassScope.CLIENT);
   public final Setting playersSetting;
   public final Setting coloredSetting;
   public final Setting textureSetting;

   public boolean shouldRenderChams(EntityLivingBase iC) {
      boolean var2 = true;
      boolean var3 = this.localPlayerSetting.getBooleanValue();
      boolean var4 = iC == minecraft.thePlayer;
      if (!var3 && var4) {
         var2 = false;
      }

      return iC instanceof EntityPlayer && var2 && this.playersSetting.getBooleanValue()
         || iC instanceof EntityAnimal && this.animalsSetting.getBooleanValue()
         || (iC instanceof EntityMob || iC instanceof EntityGolem || iC instanceof EntitySlime) && this.hostileMobsSetting.getBooleanValue()
         || (iC instanceof EntityBat || iC instanceof EntitySquid || iC instanceof EntityVillager) && this.neutralEntitiesSetting.getBooleanValue();
   }

   public ChamsModule() {
      super("Chams", CategoryPanelState.create(ClientModuleCategory.RENDER));
      this.alphaSetting = new Setting("Alpha", this, 0.3, 0.1, 1.0, 0.1);
      this.localPlayerSetting = new Setting("LocalPlayer", this, false);
      this.playersSetting = new Setting("Players", this, true);
      this.hostileMobsSetting = new Setting("Mobs", this, false);
      this.animalsSetting = new Setting("Animals", this, false);
      this.storageSetting = new Setting("Storage", this, false);
      this.neutralEntitiesSetting = new Setting("Neutral", this, false);
      this.coloredSetting = new Setting("Colored", this, true);
      this.textureSetting = new Setting("Texture", this, false);
      this.setVisible(false);
   }
}
