package xyz.vladymyr.velix.security.input;

import java.util.function.BiPredicate;
import java.util.function.Consumer;
import me.remix.client.RemixClientBootstrap;
import me.remix.util.InputButtonType;
import xyz.vladymyr.velix.util.LabeledToggleCondition;
import xyz.vladymyr.velix.util.OperationStatus;

public class PredicateKeybindAction<E> extends LabeledToggleCondition {
   private final BiPredicate<E, Integer> triggerPredicate;
   private final Consumer<E> actionConsumer;
   private E targetValue;

   public E getTargetValue() {
      return this.targetValue;
   }

   public boolean testTrigger(RemixClientBootstrap ie, int integer) {
      return !this.isAvailableFor(ie) && this.triggerPredicate.test(this.getTargetValue(), integer);
   }

   private <A extends E> void setTargetValue(A object) {
      this.targetValue = (E)object;
   }

   public OperationStatus execute() {
      if (!this.isEnabled()) {
         try {
            this.actionConsumer.accept(this.getTargetValue());
            return OperationStatus.SUCCEEDED;
         } catch (Exception var2) {
            return OperationStatus.FAILED;
         }
      } else {
         return OperationStatus.FAILED;
      }
   }

   public PredicateKeybindAction(String string, BiPredicate<E, Integer> biPredicate, Consumer<E> consumer) {
      this(string, null, biPredicate, consumer);
   }

   public PredicateKeybindAction(String string, E object, BiPredicate<E, Integer> biPredicate, Consumer<E> consumer) {
      super(string);
      InputBinding.getEntitySnapshots();
      this.targetValue = object;
      this.triggerPredicate = biPredicate;
      this.actionConsumer = consumer;
   }

   public InputBinding<E> bindInput(InputButtonType co) {
      return new InputBinding<>(this, co);
   }
}
