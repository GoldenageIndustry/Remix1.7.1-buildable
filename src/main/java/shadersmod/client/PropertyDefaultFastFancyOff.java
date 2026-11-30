package shadersmod.client;

import optifine.Config;
import shadersmod.client.Property;

public class PropertyDefaultFastFancyOff extends Property {
   public static final String[] PROPERTY_VALUES = new String[]{"default", "fast", "fancy", "off"};
   public static final String[] USER_VALUES = new String[]{"Default", "Fast", "Fancy", "OFF"};

   public PropertyDefaultFastFancyOff(String s, String s1, int i) {
      super(s, PROPERTY_VALUES, s1, USER_VALUES, i);
   }

   public boolean isDefault() {
      return this.getValue() == 0;
   }

   public boolean isFast() {
      return this.getValue() == 1;
   }

   public boolean isFancy() {
      return this.getValue() == 2;
   }

   public boolean isOff() {
      return this.getValue() == 3;
   }

   public boolean setPropertyValue(String s) {
      if(Config.equals(s, "none")) {
         s = "off";
      }

      return super.setPropertyValue(s);
   }
}
