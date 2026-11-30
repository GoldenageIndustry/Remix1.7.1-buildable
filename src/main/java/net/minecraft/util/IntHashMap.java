package net.minecraft.util;

public class IntHashMap<V> {
   private transient IntHashMap.Entry<V>[] slots = new IntHashMap.Entry[16];
   private transient int count;
   private int threshold = 12;
   private final float growFactor = 0.75F;

   private static int computeHash(int integer) {
      integer = integer ^ integer >>> 20 ^ integer >>> 12;
      return integer ^ integer >>> 7 ^ integer >>> 4;
   }

   private static int getSlotIndex(int hash, int slotCount) {
      return hash & slotCount - 1;
   }

   public V lookup(int p_76041_1_) {
      int i = computeHash(p_76041_1_);

      for(IntHashMap.Entry inthashmap$entry = this.slots[getSlotIndex(i, this.slots.length)]; inthashmap$entry != null; inthashmap$entry = inthashmap$entry.nextEntry) {
         if(inthashmap$entry.hashEntry == p_76041_1_) {
            return (V)inthashmap$entry.valueEntry;
         }
      }

      return (V)null;
   }

   public boolean containsItem(int p_76037_1_) {
      return this.lookupEntry(p_76037_1_) != null;
   }

   final IntHashMap.Entry<V> lookupEntry(int p_76045_1_) {
      int i = computeHash(p_76045_1_);

      for(IntHashMap.Entry inthashmap$entry = this.slots[getSlotIndex(i, this.slots.length)]; inthashmap$entry != null; inthashmap$entry = inthashmap$entry.nextEntry) {
         if(inthashmap$entry.hashEntry == p_76045_1_) {
            return inthashmap$entry;
         }
      }

      return null;
   }

   public void addKey(int p_76038_1_, V p_76038_2_) {
      int i = computeHash(p_76038_1_);
      int j = getSlotIndex(i, this.slots.length);

      for(IntHashMap.Entry inthashmap$entry = this.slots[j]; inthashmap$entry != null; inthashmap$entry = inthashmap$entry.nextEntry) {
         if(inthashmap$entry.hashEntry == p_76038_1_) {
            inthashmap$entry.valueEntry = p_76038_2_;
            return;
         }
      }

      this.insert(i, p_76038_1_, p_76038_2_, j);
   }

   private void grow(int p_76047_1_) {
      IntHashMap.Entry[] ainthashmap$entry = this.slots;
      int i = ainthashmap$entry.length;
      if(i == 1073741824) {
         this.threshold = Integer.MAX_VALUE;
      } else {
         IntHashMap.Entry[] ainthashmap$entry1 = new IntHashMap.Entry[p_76047_1_];
         this.copyTo(ainthashmap$entry1);
         this.slots = ainthashmap$entry1;
         this.threshold = (int)((float)p_76047_1_ * this.growFactor);
      }
   }

   private void copyTo(IntHashMap.Entry<V>[] p_76048_1_) {
      IntHashMap.Entry[] ainthashmap$entry = this.slots;
      int i = p_76048_1_.length;

      for(int j = 0; j < ainthashmap$entry.length; ++j) {
         IntHashMap.Entry inthashmap$entry = ainthashmap$entry[j];
         if(inthashmap$entry != null) {
            ainthashmap$entry[j] = null;

            while(true) {
               IntHashMap.Entry inthashmap$entry1 = inthashmap$entry.nextEntry;
               int k = getSlotIndex(inthashmap$entry.slotHash, i);
               inthashmap$entry.nextEntry = p_76048_1_[k];
               p_76048_1_[k] = inthashmap$entry;
               inthashmap$entry = inthashmap$entry1;
               if(inthashmap$entry1 == null) {
                  break;
               }
            }
         }
      }

   }

   public V removeObject(int p_76049_1_) {
      IntHashMap.Entry inthashmap$entry = this.removeEntry(p_76049_1_);
      return (V)(inthashmap$entry == null?null:inthashmap$entry.valueEntry);
   }

   final IntHashMap.Entry<V> removeEntry(int p_76036_1_) {
      int i = computeHash(p_76036_1_);
      int j = getSlotIndex(i, this.slots.length);
      IntHashMap.Entry inthashmap$entry = this.slots[j];

      IntHashMap.Entry inthashmap$entry1;
      IntHashMap.Entry inthashmap$entry2;
      for(inthashmap$entry1 = inthashmap$entry; inthashmap$entry1 != null; inthashmap$entry1 = inthashmap$entry2) {
         inthashmap$entry2 = inthashmap$entry1.nextEntry;
         if(inthashmap$entry1.hashEntry == p_76036_1_) {
            --this.count;
            if(inthashmap$entry == inthashmap$entry1) {
               this.slots[j] = inthashmap$entry2;
            } else {
               inthashmap$entry.nextEntry = inthashmap$entry2;
            }

            return inthashmap$entry1;
         }

         inthashmap$entry = inthashmap$entry1;
      }

      return inthashmap$entry1;
   }

   public void clearMap() {
      IntHashMap.Entry[] ainthashmap$entry = this.slots;

      for(int i = 0; i < ainthashmap$entry.length; ++i) {
         ainthashmap$entry[i] = null;
      }

      this.count = 0;
   }

   private void insert(int p_76040_1_, int p_76040_2_, V p_76040_3_, int p_76040_4_) {
      IntHashMap.Entry inthashmap$entry = this.slots[p_76040_4_];
      this.slots[p_76040_4_] = new IntHashMap.Entry(p_76040_1_, p_76040_2_, p_76040_3_, inthashmap$entry);
      if(this.count++ >= this.threshold) {
         this.grow(2 * this.slots.length);
      }

   }

   static class Entry<V> {
      final int hashEntry;
      V valueEntry;
      IntHashMap.Entry<V> nextEntry;
      final int slotHash;

      Entry(int p_i1552_1_, int p_i1552_2_, V p_i1552_3_, IntHashMap.Entry<V> p_i1552_4_) {
         this.valueEntry = p_i1552_3_;
         this.nextEntry = p_i1552_4_;
         this.hashEntry = p_i1552_2_;
         this.slotHash = p_i1552_1_;
      }

      public final int getHash() {
         return this.hashEntry;
      }

      public final V getValue() {
         return this.valueEntry;
      }

      public final boolean equals(Object p_equals_1_) {
         if(!(p_equals_1_ instanceof IntHashMap.Entry)) {
            return false;
         } else {
            IntHashMap.Entry inthashmap$entry = (IntHashMap.Entry)p_equals_1_;
            Integer integer = Integer.valueOf(this.getHash());
            Integer integer1 = Integer.valueOf(inthashmap$entry.getHash());
            if(integer == integer1 || integer != null && integer.equals(integer1)) {
               Object object = this.getValue();
               Object object1 = inthashmap$entry.getValue();
               if(object == object1 || object != null && object.equals(object1)) {
                  return true;
               }
            }

            return false;
         }
      }

      public final int hashCode() {
         return IntHashMap.computeHash(this.hashEntry);
      }

      public final String toString() {
         return this.getHash() + "=" + this.getValue();
      }
   }
}
