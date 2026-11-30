package optifine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import optifine.DynamicLight;

public class DynamicLightsMap {
   private Map<Integer, DynamicLight> map = new HashMap();
   private List<DynamicLight> list = new ArrayList();
   private boolean dirty = false;

   public DynamicLight put(int i, DynamicLight dynamiclight) {
      DynamicLight dynamiclight1 = (DynamicLight)this.map.put(Integer.valueOf(i), dynamiclight);
      this.setDirty();
      return dynamiclight1;
   }

   public DynamicLight get(int i) {
      return (DynamicLight)this.map.get(Integer.valueOf(i));
   }

   public int size() {
      return this.map.size();
   }

   public DynamicLight remove(int i) {
      DynamicLight dynamiclight = (DynamicLight)this.map.remove(Integer.valueOf(i));
      if(dynamiclight != null) {
         this.setDirty();
      }

      return dynamiclight;
   }

   public void clear() {
      this.map.clear();
      this.setDirty();
   }

   private void setDirty() {
      this.dirty = true;
   }

   public List<DynamicLight> valueList() {
      if(this.dirty) {
         this.list.clear();
         this.list.addAll(this.map.values());
         this.dirty = false;
      }

      return this.list;
   }
}
