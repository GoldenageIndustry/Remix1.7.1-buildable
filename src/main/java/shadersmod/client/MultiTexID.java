package shadersmod.client;

public class MultiTexID {
   public int base;
   public int norm;
   public int spec;

   public MultiTexID(int i, int j, int k) {
      this.base = i;
      this.norm = j;
      this.spec = k;
   }
}
