package me.remix.ui.hud.element;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import me.remix.config.ConfigElementType;
import me.remix.event.PacketHandler;
import me.remix.module.ClientModuleCategory;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.HudElementList;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.util.enums.HudStyle;
import net.minecraft.client.gui.ScaledResolution;

public final class ArrayListHudElement implements PacketHandler {
   private static int[] padding;
   public List<HudElementList> moduleCategoryButtons;

   public void setLastButtonState(int integer) {
      getDefaultPadding();
      this.moduleCategoryButtons.get(this.moduleCategoryButtons.size() - 1).handleKey(integer);
   }

   public static int[] getDefaultPadding() {
      return padding;
   }

   @Override
   public void render(ScaledResolution qM) {
      this.moduleCategoryButtons.forEach(HudElementList::render);
   }

   public static void setPadding(int[] arr) {
      padding = arr;
   }

   public ArrayListHudElement(Setting<HudStyle> aA, UnicodeFontRenderer da) {
      getDefaultPadding();
      this.moduleCategoryButtons = new ArrayList<>();
      List var4 = Arrays.asList(Arrays.copyOfRange(ClientModuleCategory.values(), 1, ClientModuleCategory.values().length));
      this.moduleCategoryButtons.add(new HudElementList(aA, da, 5.0F, 20.0F, 80.0F, 12.0F, var4, ConfigElementType.enumSelf1));
   }
}
