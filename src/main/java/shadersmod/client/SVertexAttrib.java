package shadersmod.client;

import net.minecraft.client.renderer.vertex.VertexFormatElement;

public class SVertexAttrib {
   public int index;
   public int count;
   public VertexFormatElement.EnumType type;
   public int offset;

   public SVertexAttrib(int i, int j, VertexFormatElement.EnumType vertexformatelement$enumtype) {
      this.index = i;
      this.count = j;
      this.type = vertexformatelement$enumtype;
   }
}
