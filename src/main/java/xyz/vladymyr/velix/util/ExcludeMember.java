package xyz.vladymyr.velix.util;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import xyz.vladymyr.velix.subscriber.SubscriptionMatcher;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD, ElementType.FIELD})
public @interface ExcludeMember {
   Class<? extends SubscriptionMatcher>[] value();
}
