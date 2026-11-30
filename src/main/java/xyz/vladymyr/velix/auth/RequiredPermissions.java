package xyz.vladymyr.velix.auth;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import xyz.vladymyr.velix.util.annotation.RuntimeStringMarker;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface RequiredPermissions {
   RuntimeStringMarker[] value() default {};

   String name() default "invalid-resource";
}
