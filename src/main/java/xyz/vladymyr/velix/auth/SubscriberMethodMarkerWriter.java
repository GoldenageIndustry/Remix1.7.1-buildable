package xyz.vladymyr.velix.auth;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileAlreadyExistsException;
import java.util.Map.Entry;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import xyz.vladymyr.velix.crypto.CipherKeySpec;
import xyz.vladymyr.velix.event.SubscriberMethod;
import xyz.vladymyr.velix.security.VelixSecurityContext;

public class SubscriberMethodMarkerWriter {
   private VelixSecurityContext subscriberRegistry;
   private static final String FILE_EXTENSION = ".permission";
   private File outputDirectory;

   public SubscriberMethodMarkerWriter(VelixSecurityContext aje, File file) {
      this.subscriberRegistry = aje;
      this.outputDirectory = file;
   }

   public void writeMethodMarkerFiles() throws Exception {
      SubscriberMethod.isCancelled();

      for (Entry var3 : this.subscriberRegistry.getSubscriberMethods().get().entrySet()) {
         String var4 = (String)var3.getKey();
         SubscriberMethod var5 = (SubscriberMethod)var3.getValue();
         File var6 = new File(this.outputDirectory.getPath() + File.separator + var4 + "-" + var5.getMethodName() + ".permission");
         var6.deleteOnExit();
         if (var6.exists()) {
            throw new FileAlreadyExistsException("Invalid permission files");
         }

         SubscriptionResolverContext var7 = this.subscriberRegistry.getResolverContext();
         CipherKeySpec var8 = var7.getCipherKeySpec();
         StringBuilder var9 = new StringBuilder();
         var9.append(var7.hashCode());
         var9.append("-");
         var9.append(var5.hashCode());
         var9.append("-");
         var9.append(var8.hashCode());
         byte[] var10 = var9.toString().getBytes(StandardCharsets.UTF_8);
         String var11 = var7.getCipherKeySpec().getKey();
         SecretKeySpec var12 = new SecretKeySpec(var7.getFallbackCertificateHash().substring(0, 16).getBytes(), var11);
         Cipher var13 = Cipher.getInstance(var11);
         var13.init(1, var12);
         byte[] var14 = var13.doFinal(var10);
         FileOutputStream var15 = new FileOutputStream(var6);
         var15.write(var14);
         var15.close();
      }
   }
}
