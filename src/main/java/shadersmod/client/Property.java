package shadersmod.client;

import java.util.Properties;
import optifine.Config;
import org.apache.commons.lang3.ArrayUtils;

public class Property {
   private int[] values = null;
   private int defaultValue = 0;
   private String propertyName = null;
   private String[] propertyValues = null;
   private String userName = null;
   private String[] userValues = null;
   private int value = 0;

   public Property(String s, String[] astring, String s1, String[] astring1, int i) {
      this.propertyName = s;
      this.propertyValues = astring;
      this.userName = s1;
      this.userValues = astring1;
      this.defaultValue = i;
      if(astring.length != astring1.length) {
         throw new IllegalArgumentException("Property and user values have different lengths: " + astring.length + " != " + astring1.length);
      } else if(i >= 0 && i < astring.length) {
         this.value = i;
      } else {
         throw new IllegalArgumentException("Invalid default value: " + i);
      }
   }

   public boolean setPropertyValue(String s) {
      if(s == null) {
         this.value = this.defaultValue;
         return false;
      } else {
         this.value = ArrayUtils.indexOf(this.propertyValues, s);
         if(this.value >= 0 && this.value < this.propertyValues.length) {
            return true;
         } else {
            this.value = this.defaultValue;
            return false;
         }
      }
   }

   public void nextValue() {
      ++this.value;
      if(this.value < 0 || this.value >= this.propertyValues.length) {
         this.value = 0;
      }

   }

   public void setValue(int i) {
      this.value = i;
      if(this.value < 0 || this.value >= this.propertyValues.length) {
         this.value = this.defaultValue;
      }

   }

   public int getValue() {
      return this.value;
   }

   public String getUserValue() {
      return this.userValues[this.value];
   }

   public String getPropertyValue() {
      return this.propertyValues[this.value];
   }

   public String getUserName() {
      return this.userName;
   }

   public String getPropertyName() {
      return this.propertyName;
   }

   public void resetValue() {
      this.value = this.defaultValue;
   }

   public boolean loadFrom(Properties properties) {
      this.resetValue();
      if(properties == null) {
         return false;
      } else {
         String s = properties.getProperty(this.propertyName);
         return s == null?false:this.setPropertyValue(s);
      }
   }

   public void saveTo(Properties properties) {
      if(properties != null) {
         properties.setProperty(this.getPropertyName(), this.getPropertyValue());
      }
   }

   public String toString() {
      return "" + this.propertyName + "=" + this.getPropertyValue() + " [" + Config.arrayToString((Object[])this.propertyValues) + "], value: " + this.value;
   }
}
