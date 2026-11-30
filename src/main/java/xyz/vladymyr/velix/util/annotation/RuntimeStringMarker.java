package xyz.vladymyr.velix.util.annotation;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import me.remix.event.ListenerPriority;

@Retention(RetentionPolicy.RUNTIME)
public @interface RuntimeStringMarker {
   String value() default "access";

   ListenerPriority retention() default ListenerPriority.NORMAL;
}
