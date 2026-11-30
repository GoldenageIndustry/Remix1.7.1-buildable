package me.remix.util;

public class Vector3 {
   public double y;
   public double x;
   public double z;

   public Vector3 normalizeCopy() {
      double var1 = Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
      return new Vector3(this.x / var1, this.y / var1, this.z / var1);
   }

   public Vector3 addVector(Vector3 cJ) {
      return new Vector3(this.x + cJ.x, this.y + cJ.y, this.z + cJ.z);
   }

   public Vector3 subtract(double double1, double double2, double double3) {
      return new Vector3(this.x + double1, this.y + double2, this.z + double3);
   }

   public Vector3 m_if(Vector3 cJ) {
      return new Vector3(this.y * cJ.z - this.z * cJ.y, this.z * cJ.x - this.x * cJ.z, this.x * cJ.y - this.y * cJ.x);
   }

   public Vector3 add(double double1, double double2, double double3) {
      this.x += double1;
      this.y += double2;
      this.z += double3;
      return this;
   }

   public Vector3 divide(double double1) {
      this.x /= double1;
      this.y /= double1;
      this.z /= double1;
      return this;
   }

   public Vector3 m_int(double double1, double double2, double double3) {
      return new Vector3(this.x - double1, this.y - double2, this.z - double3);
   }

   public Vector3 scale(double double1) {
      return new Vector3(this.x * double1, this.y * double1, this.z * double1);
   }

   public Vector3 crossProduct(double double1, double double2, double double3) {
      this.x -= double1;
      this.y -= double2;
      this.z -= double3;
      return this;
   }

   public Vector3(double double1, double double2, double double3) {
      this.x = double1;
      this.y = double2;
      this.z = double3;
   }

   public Vector3 add(Vector3 cJ) {
      this.x = this.x - cJ.x;
      this.y = this.y - cJ.y;
      this.z = this.z - cJ.z;
      return this;
   }

   public Vector3 m_int(Vector3 cJ) {
      this.x = this.y * cJ.z - this.z * cJ.y;
      this.y = this.z * cJ.x - this.x * cJ.z;
      this.z = this.x * cJ.y - this.y * cJ.x;
      return this;
   }

   public double length() {
      return Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
   }

   @Override
   public String toString() {
      return "(X: " + this.x + " Y: " + this.y + " Z: " + this.z + ")";
   }

   public Vector3 crossProduct(Vector3 cJ) {
      this.x = this.x + cJ.x;
      this.y = this.y + cJ.y;
      this.z = this.z + cJ.z;
      return this;
   }

   public Vector3 m_this(double double1) {
      return new Vector3(this.x / double1, this.y / double1, this.z / double1);
   }

   public Vector3 normalize() {
      double var1 = Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
      this.x /= var1;
      this.y /= var1;
      this.z /= var1;
      return this;
   }

   public double distanceTo(Vector3 cJ) {
      return this.x * cJ.x + this.y * cJ.y + this.z * cJ.z;
   }

   public Vector3 multiply(double double1) {
      this.x *= double1;
      this.y *= double1;
      this.z *= double1;
      return this;
   }

   public Vector3 subtract(Vector3 cJ) {
      return new Vector3(this.x - cJ.x, this.y - cJ.y, this.z - cJ.z);
   }
}
