package xyz.vladymyr.velix.crypto.serialize;

import xyz.vladymyr.velix.util.JsonDelimiterSymbols;

public interface DelimiterParser<S extends JsonDelimiterSymbols, T> {
   T parseDelimiters(S var1);
}
