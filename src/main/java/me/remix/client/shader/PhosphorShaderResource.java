package me.remix.client.shader;

import java.io.InputStream;
import java.util.Locale;
import me.remix.module.render.CameraModule;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.data.IMetadataSection;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.IOUtils;

public class PhosphorShaderResource implements IResource {
   final CameraModule chunkCache;

   @Override
   public InputStream getInputStream() {
      double var1 = 0.7 + this.chunkCache.blurAmountSetting.getNumberValue() / 100.0 * 3.0 - 0.01;
      return IOUtils.toInputStream(
         String.format(
            Locale.ENGLISH,
            "{\"targets\":[\"swap\",\"previous\"],\"passes\":[{\"name\":\"phosphor\",\"intarget\":\"minecraft:main\",\"outtarget\":\"swap\",\"auxtargets\":[{\"name\":\"PrevSampler\",\"id\":\"previous\"}],\"uniforms\":[{\"name\":\"Phosphor\",\"values\":[%.2f, %.2f, %.2f]}]},{\"name\":\"blit\",\"intarget\":\"swap\",\"outtarget\":\"previous\"},{\"name\":\"blit\",\"intarget\":\"swap\",\"outtarget\":\"minecraft:main\"}]}",
            var1,
            var1,
            var1
         )
      );
   }

   public PhosphorShaderResource(CameraModule aR) {
      this.chunkCache = aR;
   }

   @Override
   public IMetadataSection getMetadata(String string) {
      return null;
   }

   @Override
   public ResourceLocation getResourceLocation() {
      return null;
   }

   @Override
   public String getResourcePackName() {
      return null;
   }

   @Override
   public boolean hasMetadata() {
      return false;
   }
}
