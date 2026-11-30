package xyz.vladymyr.velix.crypto;

import java.awt.Color;
import java.io.Serializable;
import xyz.vladymyr.velix.util.ByteTriple;

public class RgbColorTriple extends ByteTriple implements Serializable {
   static final long serialVersionUID = 6632576088353444794L;

   public RgbColorTriple(ByteTriple cy) {
      super(cy);
   }

   public final void setColor(Color color) {
      this.firstComponent = (byte)color.getRed();
      this.secondComponent = (byte)color.getGreen();
      this.thirdComponent = (byte)color.getBlue();
   }

   public RgbColorTriple(byte byte1, byte byte2, byte byte3) {
      super(byte1, byte2, byte3);
   }

   public RgbColorTriple(byte[] arr) {
      super(arr);
   }

   public final Color toColor() {
      int var1 = this.firstComponent & 255;
      int var2 = this.secondComponent & 255;
      int var3 = this.thirdComponent & 255;
      return new Color(var1, var2, var3);
   }

   public RgbColorTriple() {
   }

   public RgbColorTriple(Color color) {
      super((byte)color.getRed(), (byte)color.getGreen(), (byte)color.getBlue());
   }

   public RgbColorTriple(RgbColorTriple cZ) {
      super(cZ);
   }
}
