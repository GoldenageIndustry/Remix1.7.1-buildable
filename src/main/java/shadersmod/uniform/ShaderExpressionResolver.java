package shadersmod.uniform;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.biome.BiomeGenBase;
import net.optifine.entity.model.anim.ConstantFloat;
import net.optifine.entity.model.anim.IExpression;
import net.optifine.entity.model.anim.IExpressionResolver;
import shadersmod.common.SMCLog;
import shadersmod.uniform.ShaderParameterBool;
import shadersmod.uniform.ShaderParameterFloat;

public class ShaderExpressionResolver implements IExpressionResolver {
   private Map<String, IExpression> mapExpressions = new HashMap();

   public ShaderExpressionResolver(Map<String, IExpression> map) {
      this.registerExpressions();

      for(String s : map.keySet()) {
         IExpression iexpression = (IExpression)map.get(s);
         this.registerExpression(s, iexpression);
      }

   }

   private void registerExpressions() {
      ShaderParameterFloat[] ashaderparameterfloat = ShaderParameterFloat.values();

      for(int i = 0; i < ashaderparameterfloat.length; ++i) {
         ShaderParameterFloat shaderparameterfloat = ashaderparameterfloat[i];
         this.mapExpressions.put(shaderparameterfloat.getName(), shaderparameterfloat);
      }

      ShaderParameterBool[] ashaderparameterbool = ShaderParameterBool.values();

      for(int k = 0; k < ashaderparameterbool.length; ++k) {
         ShaderParameterBool shaderparameterbool = ashaderparameterbool[k];
         this.mapExpressions.put(shaderparameterbool.getName(), shaderparameterbool);
      }

      BiomeGenBase[] abiomegenbase = BiomeGenBase.getBiomeGenArray();

      for(int l = 0; l < abiomegenbase.length; ++l) {
         BiomeGenBase biomegenbase = abiomegenbase[l];
         if(biomegenbase != null) {
            String s = biomegenbase.biomeName.trim();
            s = "BIOME_" + s.toUpperCase().replace(' ', '_');
            int j = biomegenbase.biomeID;
            ConstantFloat constantfloat = new ConstantFloat((float)j);
            this.registerExpression(s, constantfloat);
         }
      }

   }

   public boolean registerExpression(String s, IExpression iexpression) {
      if(this.mapExpressions.containsKey(s)) {
         SMCLog.warning("Expression already defined: " + s);
         return false;
      } else {
         this.mapExpressions.put(s, iexpression);
         return true;
      }
   }

   public IExpression getExpression(String s) {
      return (IExpression)this.mapExpressions.get(s);
   }

   public boolean hasExpression(String s) {
      return this.mapExpressions.containsKey(s);
   }
}
