package xyz.vladymyr.velix.expr;

import net.minecraft.entity.Entity;
import xyz.vladymyr.velix.util.NamedObject;

public abstract class NamedEntityExpression {
   private final String name;
   private static Entity[] ENTITIES;

   public abstract Double evaluate(NamedObject var1);

   public String getName() {
      return this.name;
   }

   public static void setEntities(Entity[] arr) {
      ENTITIES = arr;
   }

   public static Entity[] getEntities() {
      return ENTITIES;
   }

   public NamedEntityExpression(String string) {
      this.name = string;
   }
}
