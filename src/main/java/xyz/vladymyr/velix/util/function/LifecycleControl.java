package xyz.vladymyr.velix.util.function;

public interface LifecycleControl {
   void onToggle();

   void toggle();

   void initializeModule();

   void onRegister();

   boolean isVisible();

   boolean isRunning();
}
