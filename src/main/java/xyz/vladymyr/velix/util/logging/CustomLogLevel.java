package xyz.vladymyr.velix.util.logging;

import java.util.logging.Level;
import xyz.vladymyr.velix.util.MarkerPlaceholder;

class CustomLogLevel extends Level {
   private CustomLogLevel(String string, int integer) {
      super(string, integer);
   }

   CustomLogLevel(String string, int integer, MarkerPlaceholder ic) {
      this(string, integer);
   }
}
