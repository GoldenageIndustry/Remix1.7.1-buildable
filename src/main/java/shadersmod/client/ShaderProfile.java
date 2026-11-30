package shadersmod.client;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import shadersmod.client.ShaderOption;

public class ShaderProfile {
   private String name = null;
   private Map<String, String> mapOptionValues = new LinkedHashMap();
   private Set<String> disabledPrograms = new LinkedHashSet();

   public ShaderProfile(String s) {
      this.name = s;
   }

   public String getName() {
      return this.name;
   }

   public void addOptionValue(String s, String s1) {
      this.mapOptionValues.put(s, s1);
   }

   public void addOptionValues(ShaderProfile shaderprofile) {
      if(shaderprofile != null) {
         this.mapOptionValues.putAll(shaderprofile.mapOptionValues);
      }
   }

   public void applyOptionValues(ShaderOption[] ashaderoption) {
      for(int i = 0; i < ashaderoption.length; ++i) {
         ShaderOption shaderoption = ashaderoption[i];
         String s = shaderoption.getName();
         String s1 = (String)this.mapOptionValues.get(s);
         if(s1 != null) {
            shaderoption.setValue(s1);
         }
      }

   }

   public String[] getOptions() {
      Set set = this.mapOptionValues.keySet();
      String[] astring = (String[])((String[])set.toArray(new String[set.size()]));
      return astring;
   }

   public String getValue(String s) {
      return (String)this.mapOptionValues.get(s);
   }

   public void addDisabledProgram(String s) {
      this.disabledPrograms.add(s);
   }

   public void removeDisabledProgram(String s) {
      this.disabledPrograms.remove(s);
   }

   public Collection<String> getDisabledPrograms() {
      return new LinkedHashSet(this.disabledPrograms);
   }

   public void addDisabledPrograms(Collection<String> collection) {
      this.disabledPrograms.addAll(collection);
   }

   public boolean isProgramDisabled(String s) {
      return this.disabledPrograms.contains(s);
   }
}
