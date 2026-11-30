package xyz.vladymyr.velix.util.result;

import xyz.vladymyr.velix.util.collection.IndexedCollection;
import xyz.vladymyr.velix.util.collection.IndexedResultResolverList;
import xyz.vladymyr.velix.util.function.AbstractExceptionResultSupplier;

public final class ExceptionResultResolver<T> extends IndexedResultResolverList<T, AbstractExceptionResultSupplier> {
   public ExceptionResultResolver(IndexedCollection<T>... arr) {
      super(arr);
   }

   public T resolveThrowing(AbstractExceptionResultSupplier agE) {
      Object var2;
      try {
         var2 = agE.getResultValue();
      } catch (Exception var4) {
         var2 = var4;
      }

      return (T)var2;
   }
}
