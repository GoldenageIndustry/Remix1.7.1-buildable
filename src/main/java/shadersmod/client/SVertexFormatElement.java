package shadersmod.client;

import net.minecraft.client.renderer.vertex.VertexFormatElement;

public class SVertexFormatElement extends VertexFormatElement {
   int sUsage;

   public SVertexFormatElement(int i, VertexFormatElement.EnumType vertexformatelement$enumtype, int j) {
      super(0, vertexformatelement$enumtype, VertexFormatElement.EnumUsage.PADDING, j);
      this.sUsage = i;
   }
}
