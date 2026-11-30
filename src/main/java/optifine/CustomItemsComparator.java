package optifine;

import java.util.Comparator;
import optifine.Config;
import optifine.CustomItemProperties;

public class CustomItemsComparator implements Comparator {
   public int compare(Object object, Object object1) {
      CustomItemProperties customitemproperties = (CustomItemProperties)object;
      CustomItemProperties customitemproperties1 = (CustomItemProperties)object1;
      return customitemproperties.weight != customitemproperties1.weight?customitemproperties1.weight - customitemproperties.weight:(!Config.equals(customitemproperties.basePath, customitemproperties1.basePath)?customitemproperties.basePath.compareTo(customitemproperties1.basePath):customitemproperties.name.compareTo(customitemproperties1.name));
   }
}
