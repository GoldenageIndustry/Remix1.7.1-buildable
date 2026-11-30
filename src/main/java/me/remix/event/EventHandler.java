package me.remix.event;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface EventHandler {
   Class<?> value() default Object.class;

   Class<?> mc() default Object.class;

   EventPriority priority() default EventPriority.NORMAL;

   EventPriority afS() default EventPriority.NORMAL;
}
