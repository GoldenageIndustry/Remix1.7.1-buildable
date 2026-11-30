package xyz.vladymyr.velix.security;

import xyz.vladymyr.velix.auth.AuthResultCode;
import xyz.vladymyr.velix.auth.UnsupportedPlatformAuthFallback;
import xyz.vladymyr.velix.util.AbstractEnumResultSupplier;
import xyz.vladymyr.velix.util.NamedObject;
import xyz.vladymyr.velix.util.ProcessOutputSupplier;
import xyz.vladymyr.velix.util.ProgramFilesNamedValue;
import xyz.vladymyr.velix.util.StringSupplier;
import xyz.vladymyr.velix.util.System32NamedValue;

public final class WindowsSystemThreatDetector extends AbstractEnumResultSupplier<ThreatLevel, AuthResultCode, AuthResultCode> {
   private static final StringSupplier PROGRAM_FILES_SUPPLIER = new ProcessOutputSupplier(new ProgramFilesNamedValue());
   private static final StringSupplier SYSTEM32_SUPPLIER = new ProcessOutputSupplier(new System32NamedValue());

   public WindowsSystemThreatDetector(NamedObject<AuthResultCode> agY) {
      super(new UnsupportedPlatformAuthFallback(), agY, new ProcessThreatLevelValue(PROGRAM_FILES_SUPPLIER, SYSTEM32_SUPPLIER));
   }
}
