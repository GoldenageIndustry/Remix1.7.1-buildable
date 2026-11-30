package xyz.vladymyr.velix.util.function;

import java.util.List;

public interface ListSelector<T> {
   Predicate<T> getPredicate();

   List<String> selectMatching(T var1);
}
