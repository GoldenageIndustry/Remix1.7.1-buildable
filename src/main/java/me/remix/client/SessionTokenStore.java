package me.remix.client;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import net.minecraft.client.Minecraft;
import xyz.vladymyr.velix.auth.SecurityPermissionEntry;

public final class SessionTokenStore {
   private static final File dataDirectory = new File(Minecraft.getMinecraft().mcDataDir, "Remix");
   private static final File tokenFile = new File(dataDirectory, "UID.txt");

   public void saveToken() {
      if (tokenFile != null) {
         SecurityPermissionEntry entry = RemixClientSecurityBootstrap.INSTANCE.getTuple().getSecurityPermissionEntry();
         if (entry != null
            && entry.getSecurityContext() != null
            && entry.getSecurityContext().getResolverContext() != null
            && entry.getSecurityContext().getResolverContext().getCipherKeySpec() != null) {
            String key = entry.getSecurityContext().getResolverContext().getCipherKeySpec().getAlgorithm();
            if (key != null && !key.isEmpty()) {
               File parent = tokenFile.getParentFile();
               if (parent != null && !parent.exists()) {
                  parent.mkdirs();
               }

               try (BufferedWriter var4 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(tokenFile), StandardCharsets.UTF_8))) {
                  var4.write(key);
               } catch (IOException var17) {
                  var17.printStackTrace();
               }
            }
         }
      }
   }

   public String readToken() {
      if (tokenFile != null && tokenFile.exists()) {
         try (BufferedReader var2 = new BufferedReader(new InputStreamReader(new FileInputStream(tokenFile), StandardCharsets.UTF_8))) {
            return var2.readLine();
         } catch (IOException var16) {
            return null;
         }
      } else {
         return null;
      }
   }
}
