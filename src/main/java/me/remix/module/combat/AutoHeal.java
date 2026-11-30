package me.remix.module.combat;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import me.remix.client.RemixClientBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.EventPhase;
import me.remix.event.EventPriority;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.module.player.InventoryActionsModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.InventorySlotEntry;
import me.remix.util.InventoryUtils;
import me.remix.util.MovementUtils;
import me.remix.util.RayCastUtils;
import me.remix.util.RotationUtils;
import me.remix.util.Stopwatch;
import me.remix.util.enums.LegitMode;
import me.remix.util.enums.VerticalMovementMode;
import me.remix.util.movement.PlayerMovementCalculator;
import net.minecraft.block.Block;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.Container;
import net.minecraft.item.Item;
import net.minecraft.item.ItemAppleGold;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemSkull;
import net.minecraft.item.ItemSoup;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C02PacketUseEntity.Action;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.EnumOrdinalMaps;
import xyz.vladymyr.velix.event.PositionPhasedEventListener;
import xyz.vladymyr.velix.util.event.PhasedTripleDoubleState;

public final class AutoHeal extends ToggleableModule {
   private final Setting healDelaySetting;
   private final Comparator<InventorySlotEntry> potionEffectComparator;
   private boolean inventoryOpened;
   private int previousHeldSlot;
   private final Setting grabDelaySetting;
   private final Setting noTargetSetting;
   private Action interactionType;
   private boolean gappleUsePending;
   private final Setting<LegitMode> modeSetting = new Setting<>("Mode", this, LegitMode.LEGIT);
   public boolean jumpBoosted;
   private final Setting hotbarSlotSetting;
   private final Setting fromInventorySetting;
   private List<InventorySlotEntry> headSlots;
   private final Setting<VerticalMovementMode> throwModeSetting = new Setting<>("Throw", this, VerticalMovementMode.JUMP);
   private final Setting healthSetting;
   private final Setting soupsSetting;
   private float[] lastRotations;
   private final Setting jumpBoostSetting;
   private final Setting potionsSetting;
   private final Setting gappleSetting;
   private List<InventorySlotEntry> potionSlots;
   private List<InventorySlotEntry> gappleSlots;
   private final Setting headsSetting;
   public InventorySlotEntry selectedSlot;
   private List<InventorySlotEntry> soupSlots;
   public Stopwatch gappleStopwatch;
   private List<InventorySlotEntry> effectPotionSlots;
   private final Setting effectPotionsSetting;
   private final Setting predictSetting;

   private boolean isHealingSplashPotion(ItemStack nZ) {
      if (nZ.getItem() instanceof ItemPotion && ItemPotion.isSplash(nZ.getItemDamage())) {
         List var3 = ((ItemPotion)nZ.getItem()).getEffects(nZ);
         Potion[] var4 = Potion.potionTypes;

         for (Object _obj_84 : var3) {
            PotionEffect var6 = (PotionEffect)_obj_84;
            if (var4[var6.getPotionID()] == Potion.heal) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean isGoldenApple(ItemStack nZ) {
      return nZ.getItem() instanceof ItemAppleGold;
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacket(DirectionalPacketEntry iq) {
      if (iq.getPacketDirection() == PacketDirection.SENT && iq.getPacket() instanceof C09PacketHeldItemChange && this.gappleUsePending) {
         iq.setEnabled(true);
      }
   }

   public AutoHeal() {
      super("AutoHeal", CategoryPanelState.create(ClientModuleCategory.COMBAT));
      this.healDelaySetting = new Setting("HealDelay", this, 300.0, 0.0, 1000.0, 50.0);
      this.grabDelaySetting = new Setting("GrabDelay", this, 300.0, 0.0, 1000.0, 50.0);
      this.healthSetting = new Setting("Health", this, 13.0, 0.0, 20.0, 1.0);
      this.hotbarSlotSetting = new Setting("Slot", this, 9.0, 1.0, 9.0, 1.0);
      this.fromInventorySetting = new Setting("FromInventory", this, true);
      this.predictSetting = new Setting("Predict", this, true);
      this.noTargetSetting = new Setting("NoTarget", this, true);
      this.potionsSetting = new Setting("Potions", this, true);
      this.soupsSetting = new Setting("Soups", this, true);
      this.headsSetting = new Setting("Heads", this, true);
      this.effectPotionsSetting = new Setting("EffectPotions", this, true);
      this.gappleSetting = new Setting("Gapple", this, true);
      this.jumpBoostSetting = new Setting("JumpBoost", this, true);
      this.potionEffectComparator = Comparator.comparingInt(this::getPotionPriority);
      this.gappleStopwatch = new Stopwatch();
      this.setDisplayName("Auto Heal");
   }

   private boolean hasStrongerActiveEffect(PotionEffect tO) {
      for (PotionEffect var5 : minecraft.thePlayer.getActivePotionEffects()) {
         if (var5.getEffectName().equals(tO.getEffectName()) && var5.getAmplifier() >= tO.getAmplifier()) {
            return true;
         }
      }

      return false;
   }

   @EventHandler(mc = PositionPhasedEventListener.class, afS = EventPriority.HIGHEST)
   public void onRotationUpdate(PositionPhasedEventListener hz) {
      EntityPlayerSP var3 = minecraft.thePlayer;
      InventoryPlayer var4 = var3.inventory;
      VerticalMovementMode var5 = this.throwModeSetting.getModeValue();
      switch (EnumOrdinalMaps.ENUM_BLOCK_FACES[hz.getEventPhase().ordinal()]) {
         case 1:
            if (var3.onGround) {
               this.jumpBoosted = false;
            }

            GuiScreen var6 = minecraft.currentScreen;
            if (this.stopwatch.hasElapsed((long)this.healDelaySetting.getNumberValue())
               && var3.onGround
               && (minecraft.inGameHasFocus || var6 instanceof GuiInventory)
               && !RemixClientBootstrap.moduleManager.scaffold.isVisible()
               && (!this.noTargetSetting.getBooleanValue() || RemixClientBootstrap.moduleManager.killAura.targetEntity == null)) {
               GuiInventory var18 = new GuiInventory(var3);
               this.collectHealingSlots();
               double var21 = this.healthSetting.getNumberValue();
               double var24 = var3.getHealth() + var3.getAbsorptionAmount();
               boolean var12 = var24 <= var21;
               List var13 = this.headSlots;
               List var14 = this.gappleSlots;
               List var15 = this.soupSlots;
               List var16 = this.potionSlots;
               if (var12) {
                  if (this.potionsSetting.getBooleanValue() && !var16.isEmpty()) {
                     this.selectedSlot = (InventorySlotEntry)var16.get(0);
                  } else if (this.soupsSetting.getBooleanValue() && !var15.isEmpty()) {
                     this.selectedSlot = (InventorySlotEntry)var15.get(0);
                  } else if (this.headsSetting.getBooleanValue() && !var13.isEmpty()) {
                     this.selectedSlot = (InventorySlotEntry)var13.get(0);
                  } else if (this.gappleSetting.getBooleanValue() && !var14.isEmpty()) {
                     this.selectedSlot = (InventorySlotEntry)var14.get(0);
                  }
               } else if (this.effectPotionsSetting.getBooleanValue()) {
                  List var17 = this.effectPotionSlots;
                  if (!var17.isEmpty()) {
                     var17.sort(this.potionEffectComparator);
                     this.selectedSlot = (InventorySlotEntry)var17.get(0);
                  }
               }

               if (this.selectedSlot != null) {
                  if (this.selectedSlot.slotIndex < 36) {
                     if (!InventoryActionsModule.INVENTORY_ACTION_STOPWATCH.hasElapsed((long)this.grabDelaySetting.getNumberValue())) {
                        this.selectedSlot = null;
                        return;
                     }

                     if (!InventoryActionsModule.inventoryOpen) {
                        this.inventoryOpened = true;
                     }

                     InventoryUtils.clickContainerSlot(var18, this.selectedSlot.slotIndex, (int)this.hotbarSlotSetting.getNumberValue() - 1, 2);
                     this.selectedSlot.slotIndex = 35 + (int)this.hotbarSlotSetting.getNumberValue();
                     if (this.modeSetting.getModeValue() == LegitMode.NCP) {
                        this.interactionType = Action.INTERACT;
                     }
                  }

                  if (this.selectedSlot.itemStack.getItem() instanceof ItemPotion
                     && ItemPotion.isSplash(this.selectedSlot.itemStack.getItemDamage())
                     && (this.modeSetting.getModeValue() != LegitMode.NCP || this.interactionType == Action.INTERACT)) {
                     if (var5 == VerticalMovementMode.JUMP) {
                        if (PlayerMovementCalculator.isEntityMoving(var3, 0.0) && this.predictSetting.getBooleanValue()) {
                           float[] var25 = RotationUtils.getRotationsToVec(MovementUtils.getInterpolatedPosition(var3, 3.0F));
                           hz.setCurrentY(var25[0]);
                           hz.setCurrentX(var25[1]);
                        } else {
                           hz.setCurrentX(90.0F);
                        }
                     } else {
                        hz.setCurrentX(-90.0F);
                     }
                  }

                  this.stopwatch.reset();
               }
            }

            if (this.selectedSlot != null && this.selectedSlot.itemStack != null && this.modeSetting.getModeValue() == LegitMode.NCP) {
               int var19 = this.selectedSlot.slotIndex;
               KillAura var22 = RemixClientBootstrap.moduleManager.killAura;
               if (var22.isVisible()) {
                  var22.attackTicks = -1;
               }

               switch (EnumOrdinalMaps.ENUM_HAND_STATES[this.interactionType.ordinal()]) {
                  case 1:
                     this.previousHeldSlot = var4.currentItem;
                     var4.currentItem = var19 - 36;
                     minecraft.playerController.updateController();
                     this.interactionType = Action.ATTACK;
                     break;
                  case 2:
                     if (var5 == VerticalMovementMode.DOWN && this.isHealingSplashPotion(this.selectedSlot.itemStack)) {
                        var3.motionY = 0.41999998688697815;
                        this.jumpBoosted = true;
                     }

                     minecraft.objectMouseOver = RayCastUtils.rayTrace(this.lastRotations, 4.5, false, 1.0F);
                     boolean var23 = this.isGoldenApple(this.selectedSlot.itemStack)
                        && minecraft.thePlayer.getCurrentEquippedItem() == this.selectedSlot.itemStack;
                     if (var23) {
                        minecraft.gameSettings.keyBindTogglePerspective.pressed = true;
                     } else {
                        minecraft.rightClickMouse();
                     }

                     this.interactionType = var23 ? Action.ATTACK : Action.INTERACT_AT;
                     break;
                  case 3:
                     minecraft.gameSettings.keyBindTogglePerspective.pressed = false;
                     var4.currentItem = this.previousHeldSlot;
                     this.selectedSlot = null;
                     this.stopwatch.reset();
                     this.interactionType = Action.INTERACT;
               }
            }

            this.lastRotations = new float[]{hz.getPreviousX(), hz.getCurrentX()};
            break;
         case 2:
            int var7 = var4.currentItem;
            if (this.selectedSlot != null && this.selectedSlot.itemStack != null && this.modeSetting.getModeValue() != LegitMode.NCP) {
               if (!this.gappleUsePending) {
                  int var8 = this.selectedSlot.slotIndex;
                  ItemStack var9 = this.selectedSlot.itemStack;
                  if (var8 - 36 == var7) {
                     this.onRender(new C08PacketPlayerBlockPlacement(var9));
                  } else {
                     this.onKeyInput(new C09PacketHeldItemChange(var8 - 36));
                     minecraft.playerController.updateController();
                     this.onRender(new C08PacketPlayerBlockPlacement(var9));
                     boolean var10 = this.isGoldenApple(this.selectedSlot.itemStack)
                        && this.selectedSlot.itemStack == minecraft.thePlayer.inventory.getStackInSlot(this.selectedSlot.slotIndex - 36);
                     if (var10) {
                        this.gappleUsePending = true;
                        this.gappleStopwatch.reset();
                        return;
                     }

                     this.onKeyInput(new C09PacketHeldItemChange(var7));
                  }

                  if (var5 == VerticalMovementMode.DOWN && this.isHealingSplashPotion(this.selectedSlot.itemStack)) {
                     var3.motionY = PlayerMovementCalculator.getJumpMotion();
                     this.jumpBoosted = true;
                  }

                  this.selectedSlot = null;
               } else {
                  boolean var20 = this.selectedSlot.itemStack != minecraft.thePlayer.inventory.getStackInSlot(this.selectedSlot.slotIndex - 36);
                  if (this.gappleStopwatch.hasElapsedAndReset(2000L) || var20) {
                     this.onKeyInput(new C09PacketHeldItemChange(var7));
                     this.gappleUsePending = false;
                  }
               }
            }
      }
   }

   private boolean isFoodItem(ItemStack nZ) {
      if (this.isSplashPotion(nZ)) {
         return false;
      }

      int var3 = 0;
      if (nZ.getItem() instanceof ItemPotion && ItemPotion.isSplash(nZ.getItemDamage())) {
         EntityPlayerSP var4 = minecraft.thePlayer;
         List var5 = ((ItemPotion)nZ.getItem()).getEffects(nZ);
         boolean var6 = this.jumpBoostSetting.getBooleanValue();
         Potion[] var7 = Potion.potionTypes;
         int var8 = Potion.regeneration.id;
         int var9 = Potion.jump.id;

         for (Object _obj_318 : var5) {
            PotionEffect var11 = (PotionEffect)_obj_318;
            int var12 = var11.getPotionID();
            if (!this.hasStrongerActiveEffect(var11) && (var12 != var8 || var4.getHealth() < var4.getMaxHealth())) {
               if (var7[var12].isBadEffect()) {
                  var3--;
               } else if (var12 == var9 && !var6) {
                  var3 = -69;
               } else {
                  var3 = 1;
               }
            }
         }
      }

      return var3 > 0;
   }

   private void collectHealingSlots() {
      List var2 = this.potionSlots = new ArrayList<>();
      List var3 = this.soupSlots = new ArrayList<>();
      List var4 = this.headSlots = new ArrayList<>();
      List var5 = this.effectPotionSlots = new ArrayList<>();
      List var6 = this.gappleSlots = new ArrayList<>();
      boolean var7 = this.potionsSetting.getBooleanValue();
      boolean var8 = this.soupsSetting.getBooleanValue();
      boolean var9 = this.headsSetting.getBooleanValue();
      boolean var10 = this.effectPotionsSetting.getBooleanValue();
      boolean var11 = this.gappleSetting.getBooleanValue();
      int var12 = this.fromInventorySetting.getBooleanValue() ? 9 : 36;
      Container var13 = minecraft.thePlayer.inventoryContainer;

      for (int var14 = 44; var14 >= var12; var14--) {
         ItemStack var15 = var13.getSlot(var14).getStack();
         if (!this.isSplashPotion(var15)) {
            boolean var16 = this.isHealingSplashPotion(var15);
            if (var7 && var16) {
               var2.add(new InventorySlotEntry(var15, var14));
            } else if (var8 && this.isValidHealingItem(var15)) {
               var3.add(new InventorySlotEntry(var15, var14));
            } else if (var9 && this.isPotionItem(var15)) {
               var4.add(new InventorySlotEntry(var15, var14));
            } else if (var10 && this.isFoodItem(var15) && !var16) {
               var5.add(new InventorySlotEntry(var15, var14));
            } else if (var11 && this.isGoldenApple(var15)) {
               var6.add(new InventorySlotEntry(var15, var14));
            }
         }
      }
   }

   private boolean isValidHealingItem(ItemStack nZ) {
      return nZ.getItem() instanceof ItemSoup;
   }

   @Override
   public void initializeModule() {
      this.interactionType = Action.INTERACT;
      this.gappleUsePending = false;
      super.initializeModule();
   }

   private int getPotionPriority(InventorySlotEntry cD) {
      return -this.getHealingItemPriority(cD.itemStack);
   }

   @EventHandler(mc = PhasedTripleDoubleState.class, afS = EventPriority.HIGH)
   public void onMotion(PhasedTripleDoubleState hA) {
      if (hA.getEventPhase() == EventPhase.ENUM_VALUES && this.jumpBoosted) {
         if (hA.getThirdValue() > 0.0) {
            hA.setFirstValue(0.0);
            hA.setSecondValue(0.0);
         } else {
            this.jumpBoosted = false;
         }
      }
   }

   private boolean isSplashPotion(ItemStack nZ) {
      if (nZ != null && nZ.stackSize > 0) {
         Item var2 = nZ.getItem();
         if (var2 != null && var2 != Item.getItemFromBlock(Blocks.air)) {
            int var3 = nZ.getItemDamage();
            return var3 < -32768 || var3 > 65535;
         } else {
            return true;
         }
      } else {
         return true;
      }
   }

   private int getHealingItemPriority(ItemStack nZ) {
      if (this.isSplashPotion(nZ)) {
         return 0;
      }

      int var3 = 0;
      if (nZ.getItem() instanceof ItemPotion && ItemPotion.isSplash(nZ.getItemDamage())) {
         Potion[] var4 = Potion.potionTypes;

         for (PotionEffect var7 : ((ItemPotion)nZ.getItem()).getEffects(nZ)) {
            if (!this.hasStrongerActiveEffect(var7)) {
               if (var4[var7.getPotionID()].isBadEffect()) {
                  var3 -= var7.getAmplifier();
               } else {
                  var3 = var7.getAmplifier();
               }
            }
         }
      }

      return var3;
   }

   private boolean isPotionItem(ItemStack nZ) {
      return nZ.getItem() instanceof ItemSkull;
   }
}
