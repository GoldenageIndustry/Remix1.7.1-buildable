package me.remix.module.player;

import me.remix.event.EventHandler;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.InventoryUtils;
import me.remix.util.MathUtils;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C10PacketCreativeInventoryAction;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class CreativeDrop extends ToggleableModule {
   public Setting delaySetting = new Setting("Delay", this, 0.0, 0.0, 1000.0, 50.0);
   public Setting amountSetting = new Setting("Amount", this, 1.0, 1.0, 10.0, 1.0);

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onUpdate(UnusedMarkerInterfaceImpl lpt3) {
      if (this.stopwatch.hasElapsedAndReset((long)this.delaySetting.getNumberValue())) {
         GuiInventory var3 = minecraft.currentScreen instanceof GuiInventory ? (GuiInventory)minecraft.currentScreen : new GuiInventory(minecraft.thePlayer);

         for (int var4 = 0; var4 <= this.amountSetting.getNumberValue(); var4++) {
            Item var5 = Item.getItemById((int)MathUtils.randomBetween(1.0F, 431.0F));
            if (var5 != null) {
               minecraft.getNetHandler().addToSendQueue(new C10PacketCreativeInventoryAction(36, new ItemStack(var5, 64)));
               InventoryUtils.clickContainerSlot(var3, 36, 1, 4);
            }
         }
      }
   }

   public CreativeDrop() {
      super("CreativeDrop", CategoryPanelState.create(ClientModuleCategory.MOVEMENT));
      this.setDisplayName("Creative Drop");
   }
}
