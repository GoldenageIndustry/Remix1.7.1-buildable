package xyz.vladymyr.velix.auth;

import xyz.vladymyr.velix.crypto.FinalDecryptionException;
import xyz.vladymyr.velix.crypto.PayloadDecryptionExceptionAeb;
import xyz.vladymyr.velix.crypto.PayloadDecryptionExceptionAec;
import xyz.vladymyr.velix.http.ConnectionClosedException;
import xyz.vladymyr.velix.http.ConnectionHandshakeException;
import xyz.vladymyr.velix.http.ConnectionOpenExceptionAeg;
import xyz.vladymyr.velix.http.NetworkIOException;
import xyz.vladymyr.velix.http.NetworkProtocolException;
import xyz.vladymyr.velix.util.exception.NegativeArraySizeError;
import xyz.vladymyr.velix.util.exception.NullPointerError;

public enum ValidationState {
   VALIDATING_PROCESS_EXTRA(PayloadDecryptionExceptionAeb.class),
   INVALID(FinalDecryptionException.class),
   VALIDATING_PROCESS(ConnectionHandshakeException.class),
   VALIDATING_XLP_EXTRA(PayloadDecryptionExceptionAec.class),
   WAITING_RESPONSE_EXTRA(FinalDecryptionException.class),
   VALIDATING_EXTRA(NetworkIOException.class),
   INVALID_EXTRA(ConnectionClosedException.class),
   INVALID_HWID(NetworkIOException.class),
   CONFIRMED_ALT(ConnectionClosedException.class),
   CONFIRMED_ALT_EXTRA(ConnectionOpenExceptionAeg.class),
   INVALID_HWID_EXTRA(PayloadDecryptionExceptionAeb.class),
   VALIDATING_HWID(NullPointerError.class),
   VALIDATING_XLP(NegativeArraySizeError.class),
   WAITING_EXTRA(NetworkProtocolException.class),
   VALIDATING_HWID_EXTRA(NullPointerError.class),
   WAITING_RESPONSE(ConnectionOpenExceptionAeg.class),
   VALIDATING(NetworkProtocolException.class),
   VALID_EXTRA(NegativeArraySizeError.class),
   VALID(ConnectionHandshakeException.class),
   WAITING(PayloadDecryptionExceptionAec.class);

   private final int exceptionHashCode;
   private static String enumName;
   private static final ValidationState[] ENUM_VALUES = new ValidationState[]{
      VALIDATING_PROCESS_EXTRA,
      INVALID,
      VALIDATING_PROCESS,
      VALIDATING_XLP_EXTRA,
      WAITING_RESPONSE_EXTRA,
      VALIDATING_EXTRA,
      INVALID_EXTRA,
      INVALID_HWID,
      CONFIRMED_ALT,
      CONFIRMED_ALT_EXTRA,
      INVALID_HWID_EXTRA,
      VALIDATING_HWID,
      VALIDATING_XLP,
      WAITING_EXTRA,
      VALIDATING_HWID_EXTRA,
      WAITING_RESPONSE,
      VALIDATING,
      VALID_EXTRA,
      VALID,
      WAITING
   };
   private final Class<? extends Exception> exceptionClass;
   private final Exception exceptionInstance;

   public static void setEnumName(String string) {
      enumName = string;
   }

   ValidationState(Class<? extends Exception> class3) {
      this.exceptionClass = class3;

      Exception var4;
      int var5;
      try {
         var4 = class3.newInstance();
         var5 = var4.hashCode();
      } catch (InstantiationException | IllegalAccessException var7) {
         var4 = var7;
         var5 = -1;
      }

      this.exceptionInstance = var4;
      this.exceptionHashCode = var5;
   }

   public static String getEnumName() {
      return enumName;
   }

   public Class<? extends Exception> getExceptionClass() {
      return this.exceptionClass;
   }

   public Exception getExceptionInstance() {
      return this.exceptionInstance;
   }

   public int getExceptionHashCode() {
      return this.exceptionHashCode;
   }

   static {
      setEnumName(null);
   }
}
