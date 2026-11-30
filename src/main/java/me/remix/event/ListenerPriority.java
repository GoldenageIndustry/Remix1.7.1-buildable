package me.remix.event;

public enum ListenerPriority {
   HIGH(4),
   NORMAL(3),
   LOW(2),
   LOWEST(1),
   HIGHEST(0);

   private static final ListenerPriority[] VALUES = new ListenerPriority[]{HIGH, NORMAL, LOW, LOWEST, HIGHEST};
   private final int priorityLevel;

   ListenerPriority(int integer3) {
      this.priorityLevel = integer3;
   }

   public int getPriorityLevel() {
      return this.priorityLevel;
   }
}
