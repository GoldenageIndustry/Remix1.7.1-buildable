package xyz.vladymyr.velix.util;

import java.util.List;

public final class JsonParseNode {
   private JsonParseNode parent;
   private static boolean parsed;
   private final List<RandomGenerator> elements;
   private final boolean terminal;

   public void setParent(JsonParseNode akQ) {
      this.parent = akQ;
   }

   public JsonParseNode(JsonParseNode akQ, List<RandomGenerator> list, boolean boolean3) {
      isValid();
      this.parent = akQ;
      this.elements = list;
      this.terminal = boolean3;
   }

   public static boolean isValid() {
      return parsed;
   }

   public JsonParseNode(List<RandomGenerator> list, boolean boolean2) {
      isValid();
      this.elements = list;
      this.terminal = boolean2;
      this.parent = null;
   }

   public static void setParsed(boolean boolean1) {
      parsed = boolean1;
   }

   public static boolean isParsed() {
      return true;
   }

   public boolean isTerminal() {
      return this.terminal;
   }

   public JsonParseNode getParent() {
      return this.parent;
   }

   public List<RandomGenerator> getElements() {
      return this.elements;
   }
}
