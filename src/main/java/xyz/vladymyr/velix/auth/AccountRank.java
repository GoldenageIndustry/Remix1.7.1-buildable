package xyz.vladymyr.velix.auth;

import java.io.Serializable;
import xyz.vladymyr.velix.crypto.ObfuscatedStringTripleOne;
import xyz.vladymyr.velix.crypto.ObfuscatedStringTripleTwo;
import xyz.vladymyr.velix.event.SubscriberMethod;
import xyz.vladymyr.velix.util.function.EncryptedStringTripleSupplierAjk;
import xyz.vladymyr.velix.util.function.EncryptedStringTripleSupplierAjs;
import xyz.vladymyr.velix.util.function.StringSupplier3;

public enum AccountRank implements Serializable {
   DEVELOPER(new ObfuscatedStringTripleOne()),
   BETA_TESTER(new EncryptedStringTripleSupplierAjk()),
   USER(new ObfuscatedStringTripleTwo()),
   DEVELOPER_LOL(new ObfuscatedStringTripleOne()),
   BANNED_EXTRA(new EncryptedStringTripleSupplierAjk()),
   USER_EXTRA(new ObfuscatedStringTripleTwo()),
   BANNED_LOL(new ObfuscatedStringTripleOne()),
   BETA_TESTER_LOL(new EncryptedStringTripleSupplierAjk()),
   USER_LOL(new EncryptedStringTripleSupplierAjs()),
   BANNED(new ObfuscatedStringTripleTwo()),
   DEVELOPER_EXTRA(new ObfuscatedStringTripleOne()),
   BETA_TESTER_EXTRA(new EncryptedStringTripleSupplierAjs());

   private final String rankName;
   private static final AccountRank[] VALUES = new AccountRank[]{
      DEVELOPER, BETA_TESTER, USER, DEVELOPER_LOL, BANNED_EXTRA, USER_EXTRA, BANNED_LOL, BETA_TESTER_LOL, USER_LOL, BANNED, DEVELOPER_EXTRA, BETA_TESTER_EXTRA
   };

   AccountRank(StringSupplier3 ajo) {
      this.rankName = ajo.getFirst();
   }

   public boolean matchesRankName(String string) {
      return string.matches("^[a-fA-F0-9]{32}$");
   }

   public String getRankName() {
      return this.rankName;
   }

   public SubscriberMethod[] getEnumConstants() {
      return new SubscriberMethod[0];
   }
}
