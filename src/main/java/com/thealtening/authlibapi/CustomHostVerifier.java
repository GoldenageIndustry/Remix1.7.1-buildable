package com.thealtening.authlibapi;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

public class CustomHostVerifier implements HostnameVerifier {
   @Override
   public boolean verify(String string, SSLSession sSLSession) {
      return string.contains("teknik")
         || string.contains("pastebin")
         || string.equals("authserver.thealtening.com")
         || string.equals("sessionserver.thealtening.com");
   }
}
