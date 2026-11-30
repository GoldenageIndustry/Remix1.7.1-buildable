package optifine;

import com.google.common.collect.Iterators;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;
import net.minecraft.util.BlockPos;
import net.minecraft.util.LongHashMap;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.NextTickListEntry;

public class NextTickHashSet extends TreeSet {
   private LongHashMap longHashMap = new LongHashMap();
   private int minX = Integer.MIN_VALUE;
   private int minZ = Integer.MIN_VALUE;
   private int maxX = Integer.MIN_VALUE;
   private int maxZ = Integer.MIN_VALUE;
   private static final int UNDEFINED = Integer.MIN_VALUE;

   public NextTickHashSet(Set set) {
      for(Object object : set) {
         this.add(object);
      }

   }

   public boolean contains(Object object) {
      if(!(object instanceof NextTickListEntry)) {
         return false;
      } else {
         NextTickListEntry nextticklistentry = (NextTickListEntry)object;
         Set set = this.getSubSet(nextticklistentry, false);
         return set == null?false:set.contains(nextticklistentry);
      }
   }

   public boolean add(Object object) {
      if(!(object instanceof NextTickListEntry)) {
         return false;
      } else {
         NextTickListEntry nextticklistentry = (NextTickListEntry)object;
         if(nextticklistentry == null) {
            return false;
         } else {
            Set set = this.getSubSet(nextticklistentry, true);
            boolean flag = set.add(nextticklistentry);
            boolean flag1 = super.add(object);
            if(flag != flag1) {
               throw new IllegalStateException("Added: " + flag + ", addedParent: " + flag1);
            } else {
               return flag1;
            }
         }
      }
   }

   public boolean remove(Object object) {
      if(!(object instanceof NextTickListEntry)) {
         return false;
      } else {
         NextTickListEntry nextticklistentry = (NextTickListEntry)object;
         Set set = this.getSubSet(nextticklistentry, false);
         if(set == null) {
            return false;
         } else {
            boolean flag = set.remove(nextticklistentry);
            boolean flag1 = super.remove(nextticklistentry);
            if(flag != flag1) {
               throw new IllegalStateException("Added: " + flag + ", addedParent: " + flag1);
            } else {
               return flag1;
            }
         }
      }
   }

   private Set getSubSet(NextTickListEntry nextticklistentry, boolean flag) {
      if(nextticklistentry == null) {
         return null;
      } else {
         BlockPos blockpos = nextticklistentry.position;
         int i = blockpos.getX() >> 4;
         int j = blockpos.getZ() >> 4;
         return this.getSubSet(i, j, flag);
      }
   }

   private Set getSubSet(int i, int j, boolean flag) {
      long k = ChunkCoordIntPair.chunkXZ2Int(i, j);
      HashSet hashset = (HashSet)this.longHashMap.getValueByKey(k);
      if(hashset == null && flag) {
         hashset = new HashSet();
         this.longHashMap.add(k, hashset);
      }

      return hashset;
   }

   public Iterator iterator() {
      if(this.minX == Integer.MIN_VALUE) {
         return super.iterator();
      } else if(this.size() <= 0) {
         return Iterators.emptyIterator();
      } else {
         int i = this.minX >> 4;
         int j = this.minZ >> 4;
         int k = this.maxX >> 4;
         int l = this.maxZ >> 4;
         ArrayList arraylist = new ArrayList();

         for(int i1 = i; i1 <= k; ++i1) {
            for(int j1 = j; j1 <= l; ++j1) {
               Set set = this.getSubSet(i1, j1, false);
               if(set != null) {
                  arraylist.add(set.iterator());
               }
            }
         }

         if(arraylist.size() <= 0) {
            return Iterators.emptyIterator();
         } else if(arraylist.size() == 1) {
            return (Iterator)arraylist.get(0);
         } else {
            return Iterators.concat(arraylist.iterator());
         }
      }
   }

   public void setIteratorLimits(int i, int j, int k, int l) {
      this.minX = Math.min(i, k);
      this.minZ = Math.min(j, l);
      this.maxX = Math.max(i, k);
      this.maxZ = Math.max(j, l);
   }

   public void clearIteratorLimits() {
      this.minX = Integer.MIN_VALUE;
      this.minZ = Integer.MIN_VALUE;
      this.maxX = Integer.MIN_VALUE;
      this.maxZ = Integer.MIN_VALUE;
   }
}
