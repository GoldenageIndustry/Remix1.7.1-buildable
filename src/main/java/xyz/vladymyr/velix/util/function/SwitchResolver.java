package xyz.vladymyr.velix.util.function;

import xyz.vladymyr.velix.auth.AccountRank;

public interface SwitchResolver<T> {
   Predicate2 getPredicate();

   AccountRank resolve(T var1);
}
