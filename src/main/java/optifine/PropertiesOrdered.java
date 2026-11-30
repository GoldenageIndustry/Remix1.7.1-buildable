package optifine;

import java.util.Collections;
import java.util.Enumeration;
import java.util.LinkedHashSet;
import java.util.Properties;
import java.util.Set;

public class PropertiesOrdered extends Properties {
   private Set<Object> keysOrdered = new LinkedHashSet();

   public synchronized Object put(Object object, Object object1) {
      this.keysOrdered.add(object);
      return super.put(object, object1);
   }

   public Set<Object> keySet() {
      Set set = super.keySet();
      this.keysOrdered.retainAll(set);
      return Collections.<Object>unmodifiableSet(this.keysOrdered);
   }

   public synchronized Enumeration<Object> keys() {
      return Collections.<Object>enumeration(this.keySet());
   }
}
