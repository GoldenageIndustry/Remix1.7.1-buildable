package optifine.json;

import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class ItemList {
   private String sp = ",";
   List items = new ArrayList();

   public ItemList() {
   }

   public ItemList(String s) {
      this.split(s, this.sp, this.items);
   }

   public ItemList(String s, String s1) {
      this.sp = s;
      this.split(s, s1, this.items);
   }

   public ItemList(String s, String s1, boolean flag) {
      this.split(s, s1, this.items, flag);
   }

   public List getItems() {
      return this.items;
   }

   public String[] getArray() {
      return (String[])this.items.toArray();
   }

   public void split(String s, String s1, List list, boolean flag) {
      if(s != null && s1 != null) {
         if(flag) {
            StringTokenizer stringtokenizer = new StringTokenizer(s, s1);

            while(stringtokenizer.hasMoreTokens()) {
               list.add(stringtokenizer.nextToken().trim());
            }
         } else {
            this.split(s, s1, list);
         }

      }
   }

   public void split(String s, String s1, List list) {
      if(s != null && s1 != null) {
         int i = 0;
         int j = 0;

         while(true) {
            j = i;
            i = s.indexOf(s1, i);
            if(i == -1) {
               break;
            }

            list.add(s.substring(j, i).trim());
            i = i + s1.length();
            if(i == -1) {
               break;
            }
         }

         list.add(s.substring(j).trim());
      }
   }

   public void setSP(String s) {
      this.sp = s;
   }

   public void add(int i, String s) {
      if(s != null) {
         this.items.add(i, s.trim());
      }
   }

   public void add(String s) {
      if(s != null) {
         this.items.add(s.trim());
      }
   }

   public void addAll(ItemList itemlist) {
      this.items.addAll(itemlist.items);
   }

   public void addAll(String s) {
      this.split(s, this.sp, this.items);
   }

   public void addAll(String s, String s1) {
      this.split(s, s1, this.items);
   }

   public void addAll(String s, String s1, boolean flag) {
      this.split(s, s1, this.items, flag);
   }

   public String get(int i) {
      return (String)this.items.get(i);
   }

   public int size() {
      return this.items.size();
   }

   public String toString() {
      return this.toString(this.sp);
   }

   public String toString(String s) {
      StringBuffer stringbuffer = new StringBuffer();

      for(int i = 0; i < this.items.size(); ++i) {
         if(i == 0) {
            stringbuffer.append(this.items.get(i));
         } else {
            stringbuffer.append(s);
            stringbuffer.append(this.items.get(i));
         }
      }

      return stringbuffer.toString();
   }

   public void clear() {
      this.items.clear();
   }

   public void reset() {
      this.sp = ",";
      this.items.clear();
   }
}
