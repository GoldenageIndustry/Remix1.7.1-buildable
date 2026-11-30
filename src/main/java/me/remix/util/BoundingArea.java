package me.remix.util;

public class BoundingArea {
   private static String name;
   public double minX;
   public double maxX;
   public double minZ;
   public double maxZ;

   public static String getName() {
      return name;
   }

   public double getMaxX() {
      return this.minZ;
   }

   public BoundingArea(double double1, double double2, double double3, double double4) {
      this.minX = double1;
      this.minZ = double2;
      this.maxZ = double3;
      this.maxX = double4;
   }

   public boolean handleClick(int integer1, int integer2, int integer3) {
      return false;
   }

   public boolean handleMouse(int integer1, int integer2, int integer3) {
      return false;
   }

   public boolean containsBlock(int integer1, int integer2) {
      return MathUtils.isWithinDistance(this.minX, this.minZ, this.maxZ, this.maxX, integer1, integer2);
   }

   public double getMinZ() {
      return this.minX;
   }

   public void render(int integer1, int integer2) {
   }

   public double getMinX() {
      return this.maxZ;
   }

   public static void setName(String string) {
      name = string;
   }

   public void rebuildSettingAreas() {
   }

   public boolean handleKeyPress(int integer) {
      return false;
   }

   public void setBounds(double double1, double double2) {
      this.minX += double1;
      this.minZ += double2;
   }

   public double getMaxZ() {
      return this.maxX;
   }
}
