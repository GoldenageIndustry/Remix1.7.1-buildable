package xyz.vladymyr.velix.security.indirection;

import xyz.vladymyr.velix.auth.RequiredPermissions;
import xyz.vladymyr.velix.auth.SubscriberMethodFactory;
import xyz.vladymyr.velix.event.SubscriberMethod;
import xyz.vladymyr.velix.http.InvalidResourceIdentifierException;
import xyz.vladymyr.velix.util.NamedValueEntry;
import xyz.vladymyr.velix.util.annotation.RuntimeStringMarker;
import xyz.vladymyr.velix.util.event.AbstractSubscriberMethodResolver;

public final class ClassSubscriberMethodResolver extends AbstractSubscriberMethodResolver<Class<?>> {
   @Override
   public void validate(Class<?> class1) {
      if (!this.getMethodsByName().containsKey(class1)) {
         RequiredPermissions var3 = class1.getDeclaredAnnotation(RequiredPermissions.class);
         NamedValueEntry var4 = new NamedValueEntry<>(class1, var3.name());
         if (this.test(var4)) {
            String var5 = this.describe(var4);
            SubscriberMethodEntry var6 = new SubscriberMethodEntry<>(this, class1);

            for (RuntimeStringMarker var10 : var3.value()) {
               SubscriberMethod var11 = this.getResolverContext().createSubscriberMethod(class1, var10.value(), var10.retention().getPriorityLevel());
               var6.addSubscriberMethod(var11);
            }

            this.getMethodsByName().put(var5, var6);
         }
      }
   }

   public ClassSubscriberMethodResolver(SubscriberMethodFactory aim) {
      super(aim);
   }

   @Override
   public String describe(NamedValueEntry aiv) {
      NamedValueEntry.getCache();
      switch (aiv.getName()) {
         case "invalid-resource":
            throw new InvalidResourceIdentifierException(aiv);
         case "generic-resource":
            return "generic-resource-" + aiv.getValue().hashCode();
         default:
            return aiv.getName();
      }
   }

   public Class<?> normalizeClass(Class<?> class1) {
      return class1 instanceof Class ? class1 : class1.getClass();
   }

   public Class resolveClass(Class<?> object) {
      return this.normalizeClass(object);
   }

   @Override
   public boolean test(NamedValueEntry aiv) {
      return Class.class.equals(aiv.getValue());
   }
}
