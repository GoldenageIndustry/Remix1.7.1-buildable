package me.remix.util;

import java.io.Serializable;

public class SerializableVec2i extends Vec2i implements Serializable {
   static final long serialVersionUID = 9208072376494084954L;

   public SerializableVec2i(int integer1, int integer2) {
      super(integer1, integer2);
   }

   public SerializableVec2i(int[] arr) {
      super(arr);
   }

   public SerializableVec2i(Vec2i cw) {
      super(cw);
   }

   public SerializableVec2i() {
   }
}
