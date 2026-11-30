package xyz.vladymyr.velix.util.collection;

import java.util.Iterator;

class IndexedListIterator implements Iterator {
   private int cursor;
   final IndexedArrayList indexedList;

   @Override
   public Object next() {
      return this.indexedList.get(this.cursor++);
   }

   @Override
   public void remove() {
      this.indexedList.add(this.indexedList.get(this.cursor));
   }

   @Override
   public boolean hasNext() {
      return this.cursor < this.indexedList.size() && this.indexedList.get(this.cursor) != null;
   }

   IndexedListIterator(IndexedArrayList ajU) {
      this.indexedList = ajU;
      this.cursor = 0;
   }
}
