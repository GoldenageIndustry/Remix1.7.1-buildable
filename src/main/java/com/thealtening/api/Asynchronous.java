package com.thealtening.api;

import com.thealtening.api.data.AccountData;
import com.thealtening.api.data.LicenseData;
import com.thealtening.api.utils.exceptions.TheAlteningException;
import java.util.concurrent.CompletableFuture;

public class Asynchronous {
   private final TheAltening a;

   public CompletableFuture<Boolean> b(String string) {
      CompletableFuture var2 = new CompletableFuture();

      try {
         TheAltening.b(string);
         var2.complete(true);
      } catch (TheAlteningException var4) {
         var2.completeExceptionally(var4);
      }

      return var2;
   }

   public Asynchronous(TheAltening theAltening) {
      this.a = theAltening;
   }

   public CompletableFuture<Boolean> a(String string) {
      CompletableFuture var2 = new CompletableFuture();

      try {
         var2.complete(this.a.a(string));
      } catch (Exception var4) {
         var2.completeExceptionally(var4);
      }

      return var2;
   }

   public CompletableFuture<LicenseData> a() {
      CompletableFuture var1 = new CompletableFuture();

      try {
         var1.complete(this.a.a());
      } catch (TheAlteningException var3) {
         var1.completeExceptionally(var3);
      }

      return var1;
   }

   public CompletableFuture<AccountData> b() {
      CompletableFuture var1 = new CompletableFuture();

      try {
         var1.complete(TheAltening.b());
      } catch (TheAlteningException var3) {
         var1.completeExceptionally(var3);
      }

      return var1;
   }
}
