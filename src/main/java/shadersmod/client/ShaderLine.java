package shadersmod.client;

public class ShaderLine {
   private int type;
   private String name;
   private String value;
   private String line;
   public static final int TYPE_UNIFORM = 1;
   public static final int TYPE_ATTRIBUTE = 2;
   public static final int TYPE_CONST_INT = 3;
   public static final int TYPE_CONST_FLOAT = 4;
   public static final int TYPE_CONST_BOOL = 5;
   public static final int TYPE_PROPERTY = 6;

   public ShaderLine(int i, String s, String s1, String s2) {
      this.type = i;
      this.name = s;
      this.value = s1;
      this.line = s2;
   }

   public int getType() {
      return this.type;
   }

   public String getName() {
      return this.name;
   }

   public String getValue() {
      return this.value;
   }

   public boolean isUniform() {
      return this.type == 1;
   }

   public boolean isUniform(String s) {
      return this.isUniform() && s.equals(this.name);
   }

   public boolean isAttribute() {
      return this.type == 2;
   }

   public boolean isAttribute(String s) {
      return this.isAttribute() && s.equals(this.name);
   }

   public boolean isProperty() {
      return this.type == 6;
   }

   public boolean isConstInt() {
      return this.type == 3;
   }

   public boolean isConstFloat() {
      return this.type == 4;
   }

   public boolean isConstBool() {
      return this.type == 5;
   }

   public boolean isProperty(String s) {
      return this.isProperty() && s.equals(this.name);
   }

   public boolean isProperty(String s, String s1) {
      return this.isProperty(s) && s1.equals(this.value);
   }

   public boolean isConstInt(String s) {
      return this.isConstInt() && s.equals(this.name);
   }

   public boolean isConstIntSuffix(String s) {
      return this.isConstInt() && this.name.endsWith(s);
   }

   public boolean isConstFloat(String s) {
      return this.isConstFloat() && s.equals(this.name);
   }

   public boolean isConstBool(String s) {
      return this.isConstBool() && s.equals(this.name);
   }

   public boolean isConstBoolSuffix(String s) {
      return this.isConstBool() && this.name.endsWith(s);
   }

   public boolean isConstBoolSuffix(String s, boolean flag) {
      return this.isConstBoolSuffix(s) && this.getValueBool() == flag;
   }

   public boolean isConstBool(String s, String s1) {
      return this.isConstBool(s) || this.isConstBool(s1);
   }

   public boolean isConstBool(String s, String s1, String s2) {
      return this.isConstBool(s) || this.isConstBool(s1) || this.isConstBool(s2);
   }

   public boolean isConstBool(String s, boolean flag) {
      return this.isConstBool(s) && this.getValueBool() == flag;
   }

   public boolean isConstBool(String s, String s1, boolean flag) {
      return this.isConstBool(s, s1) && this.getValueBool() == flag;
   }

   public boolean isConstBool(String s, String s1, String s2, boolean flag) {
      return this.isConstBool(s, s1, s2) && this.getValueBool() == flag;
   }

   public int getValueInt() {
      try {
         return Integer.parseInt(this.value);
      } catch (NumberFormatException var2) {
         throw new NumberFormatException("Invalid integer: " + this.value + ", line: " + this.line);
      }
   }

   public float getValueFloat() {
      try {
         return Float.parseFloat(this.value);
      } catch (NumberFormatException var2) {
         throw new NumberFormatException("Invalid float: " + this.value + ", line: " + this.line);
      }
   }

   public boolean getValueBool() {
      String s = this.value.toLowerCase();
      if(!s.equals("true") && !s.equals("false")) {
         throw new RuntimeException("Invalid boolean: " + this.value + ", line: " + this.line);
      } else {
         return Boolean.valueOf(this.value).booleanValue();
      }
   }
}
