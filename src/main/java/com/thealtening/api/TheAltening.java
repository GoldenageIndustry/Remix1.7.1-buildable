package com.thealtening.api;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.thealtening.api.data.AccountData;
import com.thealtening.api.data.LicenseData;
import com.thealtening.api.utils.HttpUtils;
import com.thealtening.api.utils.exceptions.TheAlteningException;
import java.io.IOException;
import java.util.logging.Logger;

public class TheAltening extends HttpUtils {
   private final String c = "http://api.thealtening.com/v1/";
   private final Gson e;
   public String a;
   private final Logger d = Logger.getLogger("TheAltening");

   public TheAltening(String string) {
      this.e = new Gson();
      this.a = string;
   }

   public boolean favorite(String string) throws TheAlteningException {
      try {
         String var3 = super.a("http://api.thealtening.com/v1/favorite?acctoken=" + string + "&token=" + this.a);
         JsonObject var4 = this.e.fromJson(var3, JsonObject.class);
         if (var4 == null) {
            throw new TheAlteningException("JSON", "Unable to parse JSON data, here's what is in there: \n" + var3);
         } else if (var4.has("success")) {
            return var4.get("success").getAsBoolean();
         } else if (var4.has("error") && var4.has("errorMessage")) {
            throw new TheAlteningException(var4.get("error").getAsString(), var4.get("errorMessage").getAsString());
         } else {
            return false;
         }
      } catch (IOException var5) {
         throw new TheAlteningException("IOException", "Unable to establish a connection, here's why: \n" + var5.getCause());
      }
   }

   public LicenseData a() throws TheAlteningException {
      try {
         String var1 = super.a("http://api.thealtening.com/v1/license?token=" + this.a);
         JsonObject var2 = this.e.fromJson(var1, JsonObject.class);
         if (var2 == null) {
            throw new TheAlteningException("JSON", "Unable to parse JSON data, here's what is in there: \n" + var1);
         } else if (var2.has("error") && var2.has("errorMessage")) {
            throw new TheAlteningException(var2.get("error").getAsString(), var2.get("errorMessage").getAsString());
         } else {
            return this.e.fromJson(var2, LicenseData.class);
         }
      } catch (IOException var3) {
         throw new TheAlteningException("IOException", "Unable to establish a connection, here's why: \n" + var3.getCause());
      }
   }

   public AccountData generate() throws TheAlteningException {
      try {
         String var1 = super.a("http://api.thealtening.com/v1/generate?info=true&token=" + this.a);
         JsonObject var2 = this.e.fromJson(var1, JsonObject.class);
         if (var2 == null) {
            return null;
         } else {
            return var2.has("error") && var2.has("errorMessage") ? null : this.e.fromJson(var2, AccountData.class);
         }
      } catch (IOException var3) {
         return null;
      }
   }

   public boolean privatize(String string) throws TheAlteningException {
      try {
         String var3 = super.a("http://api.thealtening.com/v1/private?acctoken=" + string + "&token=" + this.a);
         JsonObject var4 = this.e.fromJson(var3, JsonObject.class);
         if (var4 == null) {
            throw new TheAlteningException("JSON", "Unable to parse JSON data, here's what is in there: \n" + var3);
         } else if (var4.has("success")) {
            return var4.get("success").getAsBoolean();
         } else if (var4.has("error") && var4.has("errorMessage")) {
            throw new TheAlteningException(var4.get("error").getAsString(), var4.get("errorMessage").getAsString());
         } else {
            return false;
         }
      } catch (IOException var5) {
         throw new TheAlteningException("IOException", "Unable to establish a connection, here's why: \n" + var5.getCause());
      }
   }
}
