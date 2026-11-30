package xyz.vladymyr.velix.util.function;

import xyz.vladymyr.velix.util.UntypedCallback;
import xyz.vladymyr.velix.util.dummy.ForgeDummyClass;

@FunctionalInterface
public interface DummyClassFactory {
   ForgeDummyClass apply(UntypedCallback var1);
}
