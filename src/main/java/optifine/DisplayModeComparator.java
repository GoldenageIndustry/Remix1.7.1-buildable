package optifine;

import java.util.Comparator;
import org.lwjgl.opengl.DisplayMode;

public class DisplayModeComparator implements Comparator {
   public int compare(Object object, Object object1) {
      DisplayMode displaymode = (DisplayMode)object;
      DisplayMode displaymode1 = (DisplayMode)object1;
      return displaymode.getWidth() != displaymode1.getWidth()?displaymode.getWidth() - displaymode1.getWidth():(displaymode.getHeight() != displaymode1.getHeight()?displaymode.getHeight() - displaymode1.getHeight():(displaymode.getBitsPerPixel() != displaymode1.getBitsPerPixel()?displaymode.getBitsPerPixel() - displaymode1.getBitsPerPixel():(displaymode.getFrequency() != displaymode1.getFrequency()?displaymode.getFrequency() - displaymode1.getFrequency():0)));
   }
}
