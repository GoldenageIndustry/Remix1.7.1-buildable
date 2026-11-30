package xyz.vladymyr.velix.util.function;

public abstract class AbstractListSelector<T> implements ListSelector<T> {
   private final IndexedFunction<T> indexedFunction;
   private final Predicate<T> predicate;

   public IndexedFunction<T> getIndexedFunction() {
      return this.indexedFunction;
   }

   @Override
   public Predicate<T> getPredicate() {
      return this.predicate;
   }

   public AbstractListSelector(Predicate<T> akj, IndexedFunction<T> akm) {
      this.predicate = akj;
      this.indexedFunction = akm;
   }
}
