package optifine;

import java.util.ArrayList;

public class CompactArrayList {
   private ArrayList list;
   private int initialCapacity;
   private float loadFactor;
   private int countValid;

   public CompactArrayList() {
      this(10, 0.75F);
   }

   public CompactArrayList(int i) {
      this(i, 0.75F);
   }

   public CompactArrayList(int i, float f) {
      this.list = null;
      this.initialCapacity = 0;
      this.loadFactor = 1.0F;
      this.countValid = 0;
      this.list = new ArrayList(i);
      this.initialCapacity = i;
      this.loadFactor = f;
   }

   public void add(int i, Object object) {
      if(object != null) {
         ++this.countValid;
      }

      this.list.add(i, object);
   }

   public boolean add(Object object) {
      if(object != null) {
         ++this.countValid;
      }

      return this.list.add(object);
   }

   public Object set(int i, Object object) {
      Object object1 = this.list.set(i, object);
      if(object != object1) {
         if(object1 == null) {
            ++this.countValid;
         }

         if(object == null) {
            --this.countValid;
         }
      }

      return object1;
   }

   public Object remove(int i) {
      Object object = this.list.remove(i);
      if(object != null) {
         --this.countValid;
      }

      return object;
   }

   public void clear() {
      this.list.clear();
      this.countValid = 0;
   }

   public void compact() {
      if(this.countValid <= 0 && this.list.size() <= 0) {
         this.clear();
      } else if(this.list.size() > this.initialCapacity) {
         float f = (float)this.countValid * 1.0F / (float)this.list.size();
         if(f <= this.loadFactor) {
            int i = 0;

            for(int j = 0; j < this.list.size(); ++j) {
               Object object = this.list.get(j);
               if(object != null) {
                  if(j != i) {
                     this.list.set(i, object);
                  }

                  ++i;
               }
            }

            for(int k = this.list.size() - 1; k >= i; --k) {
               this.list.remove(k);
            }

         }
      }
   }

   public boolean contains(Object object) {
      return this.list.contains(object);
   }

   public Object get(int i) {
      return this.list.get(i);
   }

   public boolean isEmpty() {
      return this.list.isEmpty();
   }

   public int size() {
      return this.list.size();
   }

   public int getCountValid() {
      return this.countValid;
   }
}
