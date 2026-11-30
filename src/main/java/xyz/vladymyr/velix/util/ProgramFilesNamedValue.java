package xyz.vladymyr.velix.util;

public final class ProgramFilesNamedValue extends NamedObject<String> {
   public ProgramFilesNamedValue() {
      super("ps -e", "Linux");
   }
}
