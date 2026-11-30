package me.remix.util.vecmath;

import java.io.Serializable;
import me.remix.util.math.Tuple4i;

public class Tuple4iSerializable extends Tuple4i implements Serializable {
   static final long serialVersionUID = 620124780244617983L;

   public Tuple4iSerializable() {
   }

   public Tuple4iSerializable(int integer1, int integer2, int integer3, int integer4) {
      super(integer1, integer2, integer3, integer4);
   }

   public Tuple4iSerializable(Tuple4i eI) {
      super(eI);
   }

   public Tuple4iSerializable(int[] arr) {
      super(arr);
   }
}
