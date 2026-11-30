package xyz.vladymyr.velix.util.reflect;

import java.lang.reflect.AnnotatedElement;
import java.util.List;
import xyz.vladymyr.velix.util.reflection.FieldCollector;
import xyz.vladymyr.velix.util.reflection.MethodCollector;

public interface AnnotatedElementCollector<E extends AnnotatedElement> {
   boolean areEquivalent(E var1, E var2);

   void collectElements(Class<?> var1, List<E> var2);

   E[] getAnnotatedElements(Class<?> var1);

   static MethodCollector methodCollector() {
      return new MethodCollector();
   }

   static FieldCollector fieldCollector() {
      return new FieldCollector();
   }
}
