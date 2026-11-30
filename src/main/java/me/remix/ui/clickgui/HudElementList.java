package me.remix.ui.clickgui;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.config.ConfigElementType;
import me.remix.module.ClientModule;
import me.remix.module.ClientModuleCategory;
import me.remix.module.render.ClickGuiModule;
import me.remix.setting.Setting;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.ui.hud.button.HudCategoryButton;
import me.remix.ui.hud.button.HudModuleButton;
import me.remix.ui.hud.button.HudSettingButton;
import me.remix.ui.hud.element.AbstractHudButton;
import me.remix.util.RenderUtils;
import me.remix.util.animation.SmoothVectorAnimation;
import me.remix.util.enums.HudStyle;
import me.remix.util.vecmath.Vector2f;
import net.minecraft.client.gui.Gui;
import org.lwjgl.input.Keyboard;

public class HudElementList {
   private final float height;
   private final float y;
   private int selectedIndex;
   private SmoothVectorAnimation scrollAnimation;
   private List<AbstractHudButton> buttons;
   private final Setting<HudStyle> themeSetting;
   private final List<?> elements;
   private final float width;
   private final float x;
   private final ConfigElementType elementType;
   private final UnicodeFontRenderer fontRenderer;

   private void buildButtons() {
      ConfigElementType.getOrdinals();
      float var2 = 0.0F;
      this.buttons = new ArrayList<>();

      for (int var3 = 0; var3 < this.elements.size(); var3++) {
         Object var4 = this.elements.get(var3);
         boolean var5 = true;
         switch (ClickGuiEnumSwitchTable.CLICKGUI_TARGET_TABLE[this.elementType.ordinal()]) {
            case 1:
               this.buttons
                  .add(
                     new HudCategoryButton(
                        this.themeSetting, this.fontRenderer, this.x, this.y + var2, this.width, this.height, (ClientModuleCategory)var4, -14606047
                     )
                  );
               break;
            case 2:
               this.buttons
                  .add(new HudModuleButton(this.themeSetting, this.fontRenderer, this.x, this.y + var2, this.width, this.height, (ClientModule)var4, -14606047));
               break;
            case 3:
               this.buttons
                  .add(new HudSettingButton(this.themeSetting, this.fontRenderer, this.x, this.y + var2, this.width, this.height, (Setting)var4, -14606047));
         }

         if (var5) {
            var2 += this.height;
         }
      }
   }

   public void init() {
      this.scrollAnimation = new SmoothVectorAnimation(
         5.0F, new Vector2f(0.0F, this.y + this.height * this.selectedIndex), new Vector2f(0.0F, this.y + this.height * this.selectedIndex)
      );
      this.buildButtons();
   }

   private float getMaxLabelWidth() {
      ConfigElementType.getOrdinals();
      UnicodeFontRenderer var2 = RemixClientSecurityBootstrap.fontManager.roboto16Alt;
      float var3 = 0.0F;

      for (AbstractHudButton var5 : this.buttons) {
         float var6 = var2.getTextWidth(var5.getLabel());
         if (var6 > var3) {
            var3 = var6;
         }
      }

      return var3;
   }

   public void handleKey(int integer) {
      if (this.buttons.get(this.selectedIndex).hovered) {
         this.buttons.get(this.selectedIndex).handleElementAction(integer);
      } else {
         Keyboard.enableRepeatEvents(true);
         switch (integer) {
            case 200:
               this.selectedIndex--;
               if (this.selectedIndex < 0) {
                  this.selectedIndex = this.elements.size() - 1;
               }

               this.scrollAnimation.setTargetValue(new Vector2f(0.0F, this.y + this.height * this.selectedIndex));
               break;
            case 208:
               this.selectedIndex++;
               if (this.selectedIndex > this.elements.size() - 1) {
                  this.selectedIndex = 0;
               }

               this.scrollAnimation.setTargetValue(new Vector2f(0.0F, this.y + this.height * this.selectedIndex));
               break;
            default:
               this.buttons.get(this.selectedIndex).handleElementAction(integer);
         }
      }
   }

   public HudElementList(
      Setting<HudStyle> aA, UnicodeFontRenderer da, float float3, float float4, float float5, float float6, List<?> list, ConfigElementType coM7
   ) {
      ConfigElementType.getOrdinals();
      this.themeSetting = aA;
      this.fontRenderer = da;
      this.x = float3;
      this.y = float4;
      this.width = float5;
      this.height = float6;
      this.elements = list;
      this.elements.removeIf(HudElementList::isClickGuiModule);
      this.elementType = coM7;
      this.init();
   }

   public void render() {
      ConfigElementType.getOrdinals();
      int var2 = RemixClientSecurityBootstrap.INSTANCE.getTuple().getIdentifierChecksum();
      Color var3 = new Color(var2);
      float var4 = this.getMaxLabelWidth();
      float var5 = this.width;
      if (var4 > var5 - 10.0F) {
         var5 = var4 + 10.0F;
      }

      switch (ClickGuiEnumSwitchTable.CLICKGUI_THEME_TABLE[this.themeSetting.getModeValue().ordinal()]) {
         case 1:
            Gui.drawRect(this.x, this.y, this.x + var5, this.y + this.elements.size() * this.height, -15001573);
            Gui.drawRect(this.x, this.scrollAnimation.getAnimatedX(), this.x + var5, this.scrollAnimation.getAnimatedX() + this.height, var2);
            break;
         case 2:
            RenderUtils.drawRoundedRectWithSegments(this.x, this.y, this.x + var5, this.y + this.elements.size() * this.height, 0.5, -1769963392, 1677721600);
            Gui.drawRect(
               this.x + 0.5,
               this.scrollAnimation.getAnimatedX() + 0.5,
               this.x + var5 - 0.5,
               this.scrollAnimation.getAnimatedX() + this.height - 0.5,
               new Color(var3.getRed(), var3.getGreen(), var3.getBlue(), 150).getRGB()
            );
      }

      this.buttons.forEach(AbstractHudButton::renderLabel);
   }

   private static boolean isClickGuiModule(Object object) {
      return object instanceof ClickGuiModule;
   }
}
