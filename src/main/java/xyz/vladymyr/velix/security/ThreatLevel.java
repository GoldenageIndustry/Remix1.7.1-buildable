package xyz.vladymyr.velix.security;

public enum ThreatLevel {
   MALICIOUS_EXTRA(17),
   HARMFUL(93),
   MALICIOUS_EXTRA_EXTRA(21),
   NEUTRAL_EXTRA_EXTRA(62),
   HARMFUL_EXTRA(23),
   MALICIOUS(72),
   NEUTRAL_EXTRA(33),
   NEUTRAL(22),
   HARMFUL_EXTRA_EXTRA(14);

   private final int code;
   private static final ThreatLevel[] VALUES = new ThreatLevel[]{
      MALICIOUS_EXTRA, HARMFUL, MALICIOUS_EXTRA_EXTRA, NEUTRAL_EXTRA_EXTRA, HARMFUL_EXTRA, MALICIOUS, NEUTRAL_EXTRA, NEUTRAL, HARMFUL_EXTRA_EXTRA
   };

   ThreatLevel(int integer3) {
      this.code = integer3;
   }

   public int getCode() {
      return this.code;
   }
}
