package xyz.vladymyr.velix.auth;

public enum SubscriptionRequirement {
   PASSABLE,
   VALUES;

   private static final SubscriptionRequirement[] ENUM_VALUES = new SubscriptionRequirement[]{PASSABLE, VALUES};
   private static String label;

   public static String getLabel() {
      return label;
   }

   public static void setLabel(String string) {
      label = string;
   }

   static {
      setLabel(null);
   }
}
