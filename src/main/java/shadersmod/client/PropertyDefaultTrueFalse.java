package shadersmod.client;

import optifine.Lang;
import shadersmod.client.Property;

public class PropertyDefaultTrueFalse extends Property {
   public static final String[] PROPERTY_VALUES = new String[]{"default", "true", "false"};
   public static final String[] USER_VALUES = new String[]{"Default", "ON", "OFF"};

   public PropertyDefaultTrueFalse(String s, String s1, int i) {
      super(s, PROPERTY_VALUES, s1, USER_VALUES, i);
   }

   public String getUserValue() {
      return this.isDefault()?Lang.getDefault():(this.isTrue()?Lang.getOn():(this.isFalse()?Lang.getOff():super.getUserValue()));
   }

   public boolean isDefault() {
      return this.getValue() == 0;
   }

   public boolean isTrue() {
      return this.getValue() == 1;
   }

   public boolean isFalse() {
      return this.getValue() == 2;
   }
}
