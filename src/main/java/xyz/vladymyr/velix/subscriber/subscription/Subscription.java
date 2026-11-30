package xyz.vladymyr.velix.subscriber.subscription;

import java.util.function.Consumer;
import xyz.vladymyr.velix.util.UnusedMarkerInterface;

public interface Subscription<E extends UnusedMarkerInterface> extends Consumer<E> {
}
