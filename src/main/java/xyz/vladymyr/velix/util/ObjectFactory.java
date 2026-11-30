package xyz.vladymyr.velix.util;

public interface ObjectFactory<T> {
   T create(Class<? extends T> var1, ClassLoader var2) throws ReflectiveCallException;
}
