package me.remix.event;

public enum EventPriority {
   HIGHEST(4),
   LOW(3),
   NORMAL(2),
   HIGH(1),
   LOWEST(0);

   private static final EventPriority[] VALUES = new EventPriority[]{HIGHEST, LOW, NORMAL, HIGH, LOWEST};
   public int level;

   EventPriority(int integer3) {
      this.level = integer3;
   }

   public int getLevel() {
      return this.level;
   }
}
