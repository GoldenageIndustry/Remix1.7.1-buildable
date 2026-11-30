package xyz.vladymyr.velix.util.math;

import java.io.Serializable;
import me.remix.util.vecmath.Tuple2f;

public class Complex1DVector extends Tuple2f implements Serializable {
   static final long serialVersionUID = 7998248474800032487L;

   public Complex1DVector(float float1, float float2) {
      super(float1, float2);
   }

   public Complex1DVector(float[] arr) {
      super(arr);
   }

   public Complex1DVector() {
   }

   public Complex1DVector(Tuple2f cs) {
      super(cs);
   }

   public Complex1DVector(Complex1DVector cu) {
      super(cu);
   }
}
