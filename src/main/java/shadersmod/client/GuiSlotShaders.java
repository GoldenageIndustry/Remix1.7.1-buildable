package shadersmod.client;

import java.util.ArrayList;
import net.minecraft.client.gui.GuiSlot;
import optifine.Lang;
import shadersmod.client.GuiShaders;
import shadersmod.client.Shaders;

class GuiSlotShaders extends GuiSlot {
   private ArrayList shaderslist;
   private int selectedIndex;
   private long lastClickedCached = 0L;
   final GuiShaders shadersGui;

   public GuiSlotShaders(GuiShaders guishaders, int i, int j, int k, int l, int i1) {
      super(guishaders.getMc(), i, j, k, l, i1);
      this.shadersGui = guishaders;
      this.updateList();
      this.amountScrolled = 0.0F;
      int j1 = this.selectedIndex * i1;
      int k1 = (l - k) / 2;
      if(j1 > k1) {
         this.scrollBy(j1 - k1);
      }

   }

   public int getListWidth() {
      return this.width - 20;
   }

   public void updateList() {
      this.shaderslist = Shaders.listOfShaders();
      this.selectedIndex = 0;
      int i = 0;

      for(int j = this.shaderslist.size(); i < j; ++i) {
         if(((String)this.shaderslist.get(i)).equals(Shaders.currentshadername)) {
            this.selectedIndex = i;
            break;
         }
      }

   }

   protected int getSize() {
      return this.shaderslist.size();
   }

   protected void elementClicked(int i, boolean var2, int var3, int var4) {
      if(i != this.selectedIndex || this.lastClicked != this.lastClickedCached) {
         this.selectedIndex = i;
         this.lastClickedCached = this.lastClicked;
         Shaders.setShaderPack((String)this.shaderslist.get(i));
         Shaders.uninit();
         this.shadersGui.updateButtons();
      }
   }

   protected boolean isSelected(int i) {
      return i == this.selectedIndex;
   }

   protected int getScrollBarX() {
      return this.width - 6;
   }

   protected int getContentHeight() {
      return this.getSize() * 18;
   }

   protected void drawBackground() {
   }

   protected void drawSlot(int i, int var2, int j, int var4, int var5, int var6) {
      String s = (String)this.shaderslist.get(i);
      if(s.equals(Shaders.packNameNone)) {
         s = Lang.get("of.options.shaders.packNone");
      } else if(s.equals(Shaders.packNameDefault)) {
         s = Lang.get("of.options.shaders.packDefault");
      }

      this.shadersGui.drawCenteredString(s, this.width / 2, j + 1, 14737632);
   }

   public int getSelectedIndex() {
      return this.selectedIndex;
   }
}
