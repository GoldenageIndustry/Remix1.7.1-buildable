package me.remix.ui.clickgui;

import me.remix.ui.font.UnicodeFont;

public class GuiBounds {
   public int x;
   final UnicodeFont parent;
   public int width;
   public int height;
   public int y;

   public GuiBounds(UnicodeFont bN) {
      this.parent = bN;
   }
}
