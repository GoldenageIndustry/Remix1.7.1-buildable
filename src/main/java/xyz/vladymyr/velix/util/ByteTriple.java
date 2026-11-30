package xyz.vladymyr.velix.util;

import java.io.Serializable;

public abstract class ByteTriple implements Serializable, Cloneable {
   public byte secondComponent;
   public byte thirdComponent;
   public byte firstComponent;
   static final long serialVersionUID = -483782685323607044L;

   public ByteTriple(ByteTriple cy) {
      this.firstComponent = cy.firstComponent;
      this.secondComponent = cy.secondComponent;
      this.thirdComponent = cy.thirdComponent;
   }

   public final void setFromBytes(byte[] arr) {
      this.firstComponent = arr[0];
      this.secondComponent = arr[1];
      this.thirdComponent = arr[2];
   }

   public ByteTriple(byte byte1, byte byte2, byte byte3) {
      this.firstComponent = byte1;
      this.secondComponent = byte2;
      this.thirdComponent = byte3;
   }

   public final void setComponents(ByteTriple cy) {
      cy.firstComponent = this.firstComponent;
      cy.secondComponent = this.secondComponent;
      cy.thirdComponent = this.thirdComponent;
   }

   public final void setFirstComponent(byte byte1) {
      this.secondComponent = byte1;
   }

   public boolean componentsEqual(ByteTriple cy) {
      try {
         return this.firstComponent == cy.firstComponent && this.secondComponent == cy.secondComponent && this.thirdComponent == cy.thirdComponent;
      } catch (NullPointerException var3) {
         return false;
      }
   }

   public final byte getFirstComponent() {
      return this.firstComponent;
   }

   public final void copyFrom(ByteTriple cy) {
      this.firstComponent = cy.firstComponent;
      this.secondComponent = cy.secondComponent;
      this.thirdComponent = cy.thirdComponent;
   }

   public final void setSecondComponent(byte byte1) {
      this.firstComponent = byte1;
   }

   @Override
   public int hashCode() {
      return (this.firstComponent & 0xFF) << 0 | (this.secondComponent & 0xFF) << 8 | (this.thirdComponent & 0xFF) << 16;
   }

   public final void setThirdComponent(byte byte1) {
      this.thirdComponent = byte1;
   }

   @Override
   public Object clone() {
      try {
         return super.clone();
      } catch (CloneNotSupportedException var2) {
         throw new InternalError();
      }
   }

   public ByteTriple() {
      this.firstComponent = 0;
      this.secondComponent = 0;
      this.thirdComponent = 0;
   }

   public ByteTriple(byte[] arr) {
      this.firstComponent = arr[0];
      this.secondComponent = arr[1];
      this.thirdComponent = arr[2];
   }

   public final byte getSecondComponent() {
      return this.secondComponent;
   }

   @Override
   public boolean equals(Object object) {
      try {
         ByteTriple var2 = (ByteTriple)object;
         return this.firstComponent == var2.firstComponent && this.secondComponent == var2.secondComponent && this.thirdComponent == var2.thirdComponent;
      } catch (NullPointerException var3) {
         return false;
      } catch (ClassCastException var4) {
         return false;
      }
   }

   public final byte getThirdComponent() {
      return this.thirdComponent;
   }

   @Override
   public String toString() {
      return "(" + (this.firstComponent & 0xFF) + ", " + (this.secondComponent & 0xFF) + ", " + (this.thirdComponent & 0xFF) + ")";
   }

   public final void readFromBytes(byte[] arr) {
      arr[0] = this.firstComponent;
      arr[1] = this.secondComponent;
      arr[2] = this.thirdComponent;
   }
}
