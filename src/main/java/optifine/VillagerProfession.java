package optifine;

import optifine.Config;

public class VillagerProfession {
   private int profession;
   private int[] careers;

   public VillagerProfession(int i) {
      this(i, (int[])null);
   }

   public VillagerProfession(int i, int j) {
      this(i, new int[]{j});
   }

   public VillagerProfession(int i, int[] aint) {
      this.profession = i;
      this.careers = aint;
   }

   public boolean matches(int i, int j) {
      return this.profession != i?false:this.careers == null || Config.equalsOne(j, this.careers);
   }

   private boolean hasCareer(int i) {
      return this.careers == null?false:Config.equalsOne(i, this.careers);
   }

   public boolean addCareer(int i) {
      if(this.careers == null) {
         this.careers = new int[]{i};
         return true;
      } else if(this.hasCareer(i)) {
         return false;
      } else {
         this.careers = Config.addIntToArray(this.careers, i);
         return true;
      }
   }

   public int getProfession() {
      return this.profession;
   }

   public int[] getCareers() {
      return this.careers;
   }

   public String toString() {
      return this.careers == null?"" + this.profession:"" + this.profession + ":" + Config.arrayToString(this.careers);
   }
}
