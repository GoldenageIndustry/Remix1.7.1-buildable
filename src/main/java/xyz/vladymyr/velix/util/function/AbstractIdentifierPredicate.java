package xyz.vladymyr.velix.util.function;

public abstract class AbstractIdentifierPredicate implements SerializablePredicate {
   private final String identifierName;
   private final String identifierValue;
   private final String[] allowedValues;

   public AbstractIdentifierPredicate(String string1, String string2, String[] arr) {
      this.identifierValue = string1;
      this.identifierName = string2;
      this.allowedValues = arr;
   }

   public String getIdentifierName() {
      return this.identifierName;
   }

   public String[] getAllowedValues() {
      return this.allowedValues;
   }

   public String getIdentifierValue() {
      return this.identifierValue;
   }
}
