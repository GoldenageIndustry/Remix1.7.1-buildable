package xyz.vladymyr.velix.auth.rule;

import xyz.vladymyr.velix.auth.AuthResultCode;
import xyz.vladymyr.velix.http.HttpException;
import xyz.vladymyr.velix.security.VirtualMachineAuthCheck;
import xyz.vladymyr.velix.security.VirtualMachineDetection;
import xyz.vladymyr.velix.util.NamedObject;
import xyz.vladymyr.velix.util.function.AbstractExceptionResultSupplier;

public final class HttpExceptionResultRule extends AbstractExceptionResultSupplier<Class<? extends HttpException>, AuthResultCode, AuthResultCode> {
   public HttpExceptionResultRule(NamedObject<AuthResultCode> agY) {
      super(new VirtualMachineAuthCheck(), agY, new VirtualMachineDetection());
   }
}
