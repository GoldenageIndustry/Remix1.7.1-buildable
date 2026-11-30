package xyz.vladymyr.velix.security;

public enum DetectionStatus {
   NOT_FOUND(17),
   DETECTED(93),
   DETECTED_EXTRA_EXTRA(21),
   NEUTRAL(62),
   NOT_FOUND_EXTRA(23),
   NEUTRAL_EXTRA_EXTRA(72),
   NOT_FOUND_EXTRA_EXTRA(33),
   NEUTRAL_EXTRA(22),
   DETECTED_EXTRA(14);

   private static final DetectionStatus[] VALUES = new DetectionStatus[]{
      NOT_FOUND, DETECTED, DETECTED_EXTRA_EXTRA, NEUTRAL, NOT_FOUND_EXTRA, NEUTRAL_EXTRA_EXTRA, NOT_FOUND_EXTRA_EXTRA, NEUTRAL_EXTRA, DETECTED_EXTRA
   };
   private final int code;
   private static String label;

   DetectionStatus(int integer3) {
      this.code = integer3;
   }

   public static void setLabel(String string) {
      label = string;
   }

   public int getCode() {
      return this.code;
   }

   public static String getLabel() {
      return label;
   }

   static {
      setLabel(null);
   }
}
