package me.remix.ui.clickgui;

import java.awt.Color;
import java.text.Collator;
import java.util.ArrayList;
import java.util.List;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.module.ClientModule;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ModuleManager;
import me.remix.module.ToggleableModule;
import me.remix.ui.font.UnicodeFontRenderer;
import me.remix.util.BoundingArea;
import me.remix.util.MathUtils;
import me.remix.util.RenderUtils;
import me.remix.util.enums.HudThemeOrdinalTable;
import net.minecraft.client.gui.Gui;
import net.minecraft.entity.EntityCreature;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public final class CategoryPanelArea extends BoundingArea {
   public boolean dragging;
   public final double headerHeight = 20.0;
   private final double moduleEntryHeight = 20.0;
   private final ClientModuleCategory category;
   private double dragOffsetX;
   private static final UnicodeFontRenderer FONT_RENDERER = RemixClientSecurityBootstrap.fontManager.roboto19;
   private VerticalScrollbarArea scrollbar;
   private double dragOffsetY;
   private final List<BoundingArea> moduleAreas = new ArrayList<>();
   private final ResourceLocation categoryIcon;
   private static final ResourceLocation COLLAPSED_ICON = new ResourceLocation("remix/gui/clickgui/Closed.png");
   private static final ResourceLocation EXPANDED_ICON = new ResourceLocation("remix/gui/clickgui/Expanded.png");
   private double contentHeight;
   public boolean expanded;

   private static int compareModuleNames(ClientModule y1, ClientModule y2) {
      return Collator.getInstance().compare(y1.getName(), y2.getName());
   }

   @Override
   public void rebuildSettingAreas() {
      ArrayList<ClientModule> var2 = new ArrayList<>(ModuleManager.getModulesByCategory(this.category));
      var2.sort(CategoryPanelArea::compareModuleNames);
      double var3 = this.getMaxX() + 20.0;

      for (Object _obj_50 : var2) {
         ClientModule var6 = (ClientModule)_obj_50;
         ModuleButtonArea var7 = new ModuleButtonArea(this, (ToggleableModule)var6, this.minX, var3, this.maxZ, 20.0);
         this.moduleAreas.add(var7);
         var3 += var7.getMaxZ();
      }

      this.scrollbar = new VerticalScrollbarArea(
         this.category.getColor(), this.minX + this.maxZ - 2.0, this.minZ + 20.0, 2.0, this.maxX, this.calculateContentHeight()
      );
      this.layoutModuleAreas();
   }

   public double calculateContentHeight() {
      double var2 = 0.0;

      for (BoundingArea var5 : this.moduleAreas) {
         var2 += var5.getMaxZ();
      }

      return var2;
   }

   @Override
   public boolean containsBlock(int integer1, int integer2) {
      return MathUtils.isWithinDistance(this.minX, this.minZ, this.maxZ, 20.0 + (this.expanded ? this.maxX : 0.0), integer1, integer2);
   }

   @Override
   public void render(int integer1, int integer2) {
      if (this.dragging) {
         double var4 = this.minX;
         double var6 = this.minZ;
         this.minX = integer1 + this.dragOffsetX;
         this.minZ = integer2 + this.dragOffsetY;
         double var8 = this.minX - var4;
         double var10 = this.minZ - var6;

         for (BoundingArea var13 : this.moduleAreas) {
            var13.setBounds(var8, var10);
         }

         if (this.scrollbar != null) {
            this.scrollbar.minX += var8;
            this.scrollbar.minZ += var10;
         }
      }

      Gui.drawRect(this.minX - 2.0, this.minZ - 2.0, this.minX + this.maxZ + 2.0, this.minZ + 20.0, this.category.getColor());
      Gui.drawRect(this.minX - 2.0, this.minZ + 10.0, this.minX + this.maxZ + 2.0, this.minZ + 20.0, new Color(this.category.getColor()).darker().getRGB());
      boolean var15 = RemixClientBootstrap.moduleManager.clickGui.iconSetting.getBooleanValue();
      float var5 = (float)(this.minX + this.maxZ / 2.0) - (var15 ? 10 : 0);
      float var16 = (float)(this.minZ + 10.0 - FONT_RENDERER.getFontHeight() / 2.0F);
      String var7 = this.category.getDisplayName();
      int var17 = FONT_RENDERER.getTextWidth(var7) / 2;
      if (var15) {
         RenderUtils.drawScaledTexture(this.categoryIcon, (float)this.minX + 8.0F, (float)(this.minZ + 4.2), 25.0F, 25.0F);
      }

      FONT_RENDERER.drawCenteredString(this.category.getDisplayName(), var5, var16, -1);
      RenderUtils.drawScaledTexture(
         this.expanded ? EXPANDED_ICON : COLLAPSED_ICON, (float)(this.minX + this.maxZ) - 17.99F, (float)(this.minZ + 4.2), 25.0F, 25.0F
      );
      if (this.expanded) {
         GL11.glPushMatrix();
         GL11.glEnable(3089);
         RenderUtils.drawRect2D(this.minX, this.minZ + 20.0, this.minX + this.maxZ, this.minZ + 20.0 + this.maxX, 2);
         double var9 = this.minZ
            + (
               this.scrollbar.contentLength > this.scrollbar.maxX
                  ? this.scrollbar.contentLength
                  : (this.maxX != this.scrollbar.contentLength ? this.maxX : this.maxX + 20.0)
            );
         switch (HudThemeOrdinalTable.THEME_ORDINALS[RemixClientBootstrap.moduleManager.clickGui.backgroundSetting.getModeValue().ordinal()]) {
            case 1:
               Gui.drawRect(this.minX, this.minZ + 20.0, this.minX + this.maxZ, var9, this.category.getColor());
               Gui.drawRect(this.minX, this.minZ + 20.0, this.minX + this.maxZ, var9, -1744830464);
               break;
            case 2:
               Gui.drawRect(this.minX, this.minZ + 20.0, this.minX + this.maxZ, var9, -1744830464);
         }

         for (BoundingArea var18 : this.moduleAreas) {
            if (this.scrollbar != null) {
               double var19 = this.scrollbar.getScrollOffset();
               var18.setBounds(0.0, -var19);
            }

            var18.render(integer1, integer2);
         }

         GL11.glDisable(3089);
         GL11.glPopMatrix();
         if (!MathUtils.isWithinDistance(this.minX, this.minZ + 20.0, this.maxZ, this.contentHeight, integer1, integer2) && !this.scrollbar.isDragging()) {
            this.scrollbar.lastScrollDelta = 0.0;
         } else {
            this.scrollbar.render(integer1, integer2);
         }
      }
   }

   public CategoryPanelArea(double double1, double double2, double double3, double double4, ClientModuleCategory eM) {
      super(double1, double2, double3, double4);
      this.category = eM;
      this.categoryIcon = new ResourceLocation("remix/gui/clickgui/" + eM.getDisplayName() + ".png");
      this.rebuildSettingAreas();
   }

   public void layoutModuleAreas() {
      double var2 = this.moduleAreas.get(0).getMaxX();
      double var4 = 0.0;

      for (BoundingArea var7 : this.moduleAreas) {
         double var8 = var2 - var7.minZ;
         var7.setBounds(0.0, var8);
         double var10 = var7.getMaxZ();
         var4 += var10;
         var2 += var10;
      }

      this.contentHeight = var4;
      this.scrollbar.setContentLength(var4);
   }

   @Override
   public boolean handleKeyPress(int integer) {
      for (BoundingArea var4 : this.moduleAreas) {
         if (var4.handleKeyPress(integer)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean handleClick(int integer1, int integer2, int integer3) {
      if (integer3 == 0) {
         this.dragging = false;
      }

      if (this.scrollbar != null && this.scrollbar.isDragging()) {
         this.scrollbar.handleClick(integer1, integer2, integer3);
      }

      for (BoundingArea var6 : this.moduleAreas) {
         if (var6.handleClick(integer1, integer2, integer3)) {
            return true;
         }
      }

      return false;
   }

   public ClientModuleCategory getCategory() {
      return this.category;
   }

   @Override
   public boolean handleMouse(int integer1, int integer2, int integer3) {
      if (MathUtils.isWithinDistance(this.minX, this.minZ, this.maxZ, 20.0, integer1, integer2) || this.dragging) {
         switch (integer3) {
            case 0:
               this.dragging = true;
               this.dragOffsetX = this.minX - integer1;
               this.dragOffsetY = this.minZ - integer2;
               break;
            case 1:
               this.expanded = !this.expanded;
         }

         return true;
      } else {
         if (this.scrollbar != null && this.scrollbar.containsBlock(integer1, integer2)) {
            this.scrollbar.handleMouse(integer1, integer2, integer3);
            return true;
         }

         if (this.expanded && this.containsBlock(integer1, integer2)) {
            for (BoundingArea var6 : this.moduleAreas) {
               if (var6.handleMouse(integer1, integer2, integer3)) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   @Override
   public void setBounds(double double1, double double2) {
      for (BoundingArea var7 : this.moduleAreas) {
         var7.setBounds(double1, double2);
      }

      this.scrollbar.setBounds(double1, double2);
      super.setBounds(double1, double2);
   }
}
