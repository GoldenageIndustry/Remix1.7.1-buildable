package com.thealtening.api.utils.exceptions;

public class TheAlteningException extends RuntimeException {
   public TheAlteningException(String string1, String string2) {
      super(String.format("[%s]: %s", string1, string2));
   }
}
