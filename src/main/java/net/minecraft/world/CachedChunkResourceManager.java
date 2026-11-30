package net.minecraft.world;

import java.io.IOException;
import java.util.List;
import java.util.Set;
import me.remix.client.shader.PhosphorShaderResource;
import me.remix.module.render.CameraModule;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;

public class CachedChunkResourceManager implements IResourceManager {
   final CameraModule chunkCache;

   public CachedChunkResourceManager(CameraModule aR) {
      this.chunkCache = aR;
   }

   @Override
   public List<IResource> getAllResources(ResourceLocation vv) throws IOException {
      return null;
   }

   @Override
   public IResource getResource(ResourceLocation vv) throws IOException {
      return new PhosphorShaderResource(this.chunkCache);
   }

   @Override
   public Set<String> getResourceDomains() {
      return null;
   }
}
