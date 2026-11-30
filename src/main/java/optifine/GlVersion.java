package optifine;

public class GlVersion {
   private int major;
   private int minor;
   private int release;
   private String suffix;

   public GlVersion(int i, int j) {
      this(i, j, 0);
   }

   public GlVersion(int i, int j, int k) {
      this(i, j, k, (String)null);
   }

   public GlVersion(int i, int j, int k, String s) {
      this.major = i;
      this.minor = j;
      this.release = k;
      this.suffix = s;
   }

   public int getMajor() {
      return this.major;
   }

   public int getMinor() {
      return this.minor;
   }

   public int getRelease() {
      return this.release;
   }

   public int toInt() {
      return this.minor > 9?this.major * 100 + this.minor:(this.release > 9?this.major * 100 + this.minor * 10 + 9:this.major * 100 + this.minor * 10 + this.release);
   }

   public String toString() {
      return this.suffix == null?"" + this.major + "." + this.minor + "." + this.release:"" + this.major + "." + this.minor + "." + this.release + this.suffix;
   }
}
