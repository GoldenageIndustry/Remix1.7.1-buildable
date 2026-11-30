package me.remix.ui.font;

public class TextRenderState {
   public float x;
   public float y;
   public float height;
   public boolean enabled;
   public float width;
   public int style;
   private static String fontName;

   public void setX(float float1) {
      this.height = float1;
   }

   public float getX() {
      return this.x;
   }

   public void clear() {
   }

   public void setWidth(float float1) {
      this.x = float1;
   }

   public void initialize(int integer) {
   }

   public void mouseClicked(int integer1, int integer2) {
   }

   public void setEnabled(boolean boolean1) {
      this.enabled = boolean1;
   }

   public static String getFontName() {
      return fontName;
   }

   public void setBounds(float float1, float float2, float float3, float float4) {
      this.width = float1;
      getFontName();
      this.x = float2;
      this.y = float3;
      this.height = float4;
   }

   public TextRenderState(float float1, float float2, float float3, float float4, int integer) {
      getFontName();
      this.width = float1;
      this.x = float2;
      this.y = float3;
      this.height = float4;
      this.style = integer;
   }

   public void setHeight(float float1) {
      this.width = float1;
   }

   public void reset() {
   }

   public float getY() {
      return this.width;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public float getWidth() {
      return this.y;
   }

   public void setStyle(int integer1, int integer2) {
      this.enabled = integer1 >= this.width && integer2 >= this.x && integer1 <= this.y && integer2 <= this.height;
   }

   public float getHeight() {
      return this.height;
   }

   public void drawRect(int integer1, int integer2, int integer3) {
   }

   public static void setFontName(String string) {
      fontName = string;
   }

   public void drawCharacter(char character, int integer) {
   }

   public void setHeightValue(float float1) {
      this.y = float1;
   }
}
