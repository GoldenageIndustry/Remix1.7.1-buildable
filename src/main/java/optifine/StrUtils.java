package optifine;

import java.util.ArrayList;
import java.util.StringTokenizer;

public class StrUtils {
   public static boolean equalsMask(String s, String s1, char c0, char c1) {
      if(s1 != null && s != null) {
         if(s1.indexOf(c0) < 0) {
            return s1.indexOf(c1) < 0?s1.equals(s):equalsMaskSingle(s, s1, c1);
         } else {
            ArrayList arraylist = new ArrayList();
            String s2 = "" + c0;
            if(s1.startsWith(s2)) {
               arraylist.add("");
            }

            StringTokenizer stringtokenizer = new StringTokenizer(s1, s2);

            while(stringtokenizer.hasMoreElements()) {
               arraylist.add(stringtokenizer.nextToken());
            }

            if(s1.endsWith(s2)) {
               arraylist.add("");
            }

            String s3 = (String)arraylist.get(0);
            if(!startsWithMaskSingle(s, s3, c1)) {
               return false;
            } else {
               String s4 = (String)arraylist.get(arraylist.size() - 1);
               if(!endsWithMaskSingle(s, s4, c1)) {
                  return false;
               } else {
                  int i = 0;

                  for(int j = 0; j < arraylist.size(); ++j) {
                     String s5 = (String)arraylist.get(j);
                     if(s5.length() > 0) {
                        int k = indexOfMaskSingle(s, s5, i, c1);
                        if(k < 0) {
                           return false;
                        }

                        i = k + s5.length();
                     }
                  }

                  return true;
               }
            }
         }
      } else {
         return s1 == s;
      }
   }

   private static boolean equalsMaskSingle(String s, String s1, char c0) {
      if(s != null && s1 != null) {
         if(s.length() != s1.length()) {
            return false;
         } else {
            for(int i = 0; i < s1.length(); ++i) {
               char c1 = s1.charAt(i);
               if(c1 != c0 && s.charAt(i) != c1) {
                  return false;
               }
            }

            return true;
         }
      } else {
         return s == s1;
      }
   }

   private static int indexOfMaskSingle(String s, String s1, int i, char c0) {
      if(s != null && s1 != null) {
         if(i >= 0 && i <= s.length()) {
            if(s.length() < i + s1.length()) {
               return -1;
            } else {
               for(int j = i; j + s1.length() <= s.length(); ++j) {
                  String s2 = s.substring(j, j + s1.length());
                  if(equalsMaskSingle(s2, s1, c0)) {
                     return j;
                  }
               }

               return -1;
            }
         } else {
            return -1;
         }
      } else {
         return -1;
      }
   }

   private static boolean endsWithMaskSingle(String s, String s1, char c0) {
      if(s != null && s1 != null) {
         if(s.length() < s1.length()) {
            return false;
         } else {
            String s2 = s.substring(s.length() - s1.length(), s.length());
            return equalsMaskSingle(s2, s1, c0);
         }
      } else {
         return s == s1;
      }
   }

   private static boolean startsWithMaskSingle(String s, String s1, char c0) {
      if(s != null && s1 != null) {
         if(s.length() < s1.length()) {
            return false;
         } else {
            String s2 = s.substring(0, s1.length());
            return equalsMaskSingle(s2, s1, c0);
         }
      } else {
         return s == s1;
      }
   }

   public static boolean equalsMask(String s, String[] astring, char c0) {
      for(int i = 0; i < astring.length; ++i) {
         String s1 = astring[i];
         if(equalsMask(s, s1, c0)) {
            return true;
         }
      }

      return false;
   }

   public static boolean equalsMask(String s, String s1, char c0) {
      if(s1 != null && s != null) {
         if(s1.indexOf(c0) < 0) {
            return s1.equals(s);
         } else {
            ArrayList arraylist = new ArrayList();
            String s2 = "" + c0;
            if(s1.startsWith(s2)) {
               arraylist.add("");
            }

            StringTokenizer stringtokenizer = new StringTokenizer(s1, s2);

            while(stringtokenizer.hasMoreElements()) {
               arraylist.add(stringtokenizer.nextToken());
            }

            if(s1.endsWith(s2)) {
               arraylist.add("");
            }

            String s3 = (String)arraylist.get(0);
            if(!s.startsWith(s3)) {
               return false;
            } else {
               String s4 = (String)arraylist.get(arraylist.size() - 1);
               if(!s.endsWith(s4)) {
                  return false;
               } else {
                  int i = 0;

                  for(int j = 0; j < arraylist.size(); ++j) {
                     String s5 = (String)arraylist.get(j);
                     if(s5.length() > 0) {
                        int k = s.indexOf(s5, i);
                        if(k < 0) {
                           return false;
                        }

                        i = k + s5.length();
                     }
                  }

                  return true;
               }
            }
         }
      } else {
         return s1 == s;
      }
   }

   public static String[] split(String s, String s1) {
      if(s != null && s.length() > 0) {
         if(s1 == null) {
            return new String[]{s};
         } else {
            ArrayList arraylist = new ArrayList();
            int i = 0;

            for(int j = 0; j < s.length(); ++j) {
               char c0 = s.charAt(j);
               if(equals(c0, s1)) {
                  arraylist.add(s.substring(i, j));
                  i = j + 1;
               }
            }

            arraylist.add(s.substring(i, s.length()));
            return (String[])((String[])arraylist.toArray(new String[arraylist.size()]));
         }
      } else {
         return new String[0];
      }
   }

   private static boolean equals(char c0, String s) {
      for(int i = 0; i < s.length(); ++i) {
         if(s.charAt(i) == c0) {
            return true;
         }
      }

      return false;
   }

   public static boolean equalsTrim(String s, String s1) {
      if(s != null) {
         s = s.trim();
      }

      if(s1 != null) {
         s1 = s1.trim();
      }

      return equals(s, s1);
   }

   public static boolean isEmpty(String s) {
      return s == null?true:s.trim().length() <= 0;
   }

   public static String stringInc(String s) {
      int i = parseInt(s, -1);
      if(i == -1) {
         return "";
      } else {
         ++i;
         String s1 = "" + i;
         return s1.length() > s.length()?"":fillLeft("" + i, s.length(), '0');
      }
   }

   public static int parseInt(String s, int i) {
      if(s == null) {
         return i;
      } else {
         try {
            return Integer.parseInt(s);
         } catch (NumberFormatException var3) {
            return i;
         }
      }
   }

   public static boolean isFilled(String s) {
      return !isEmpty(s);
   }

   public static String addIfNotContains(String s, String s1) {
      for(int i = 0; i < s1.length(); ++i) {
         if(s.indexOf(s1.charAt(i)) < 0) {
            s = s + s1.charAt(i);
         }
      }

      return s;
   }

   public static String fillLeft(String s, int i, char c0) {
      if(s == null) {
         s = "";
      }

      if(s.length() >= i) {
         return s;
      } else {
         StringBuffer stringbuffer = new StringBuffer();
         int j = i - s.length();

         while(stringbuffer.length() < j) {
            stringbuffer.append(c0);
         }

         return stringbuffer.toString() + s;
      }
   }

   public static String fillRight(String s, int i, char c0) {
      if(s == null) {
         s = "";
      }

      if(s.length() >= i) {
         return s;
      } else {
         StringBuffer stringbuffer = new StringBuffer(s);

         while(stringbuffer.length() < i) {
            stringbuffer.append(c0);
         }

         return stringbuffer.toString();
      }
   }

   public static boolean equals(Object object, Object object1) {
      return object == object1?true:(object != null && object.equals(object1)?true:object1 != null && object1.equals(object));
   }

   public static boolean startsWith(String s, String[] astring) {
      if(s == null) {
         return false;
      } else if(astring == null) {
         return false;
      } else {
         for(int i = 0; i < astring.length; ++i) {
            String s1 = astring[i];
            if(s.startsWith(s1)) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean endsWith(String s, String[] astring) {
      if(s == null) {
         return false;
      } else if(astring == null) {
         return false;
      } else {
         for(int i = 0; i < astring.length; ++i) {
            String s1 = astring[i];
            if(s.endsWith(s1)) {
               return true;
            }
         }

         return false;
      }
   }

   public static String removePrefix(String s, String s1) {
      if(s != null && s1 != null) {
         if(s.startsWith(s1)) {
            s = s.substring(s1.length());
         }

         return s;
      } else {
         return s;
      }
   }

   public static String removeSuffix(String s, String s1) {
      if(s != null && s1 != null) {
         if(s.endsWith(s1)) {
            s = s.substring(0, s.length() - s1.length());
         }

         return s;
      } else {
         return s;
      }
   }

   public static String replaceSuffix(String s, String s1, String s2) {
      if(s != null && s1 != null) {
         if(!s.endsWith(s1)) {
            return s;
         } else {
            if(s2 == null) {
               s2 = "";
            }

            s = s.substring(0, s.length() - s1.length());
            return s + s2;
         }
      } else {
         return s;
      }
   }

   public static String replacePrefix(String s, String s1, String s2) {
      if(s != null && s1 != null) {
         if(!s.startsWith(s1)) {
            return s;
         } else {
            if(s2 == null) {
               s2 = "";
            }

            s = s.substring(s1.length());
            return s2 + s;
         }
      } else {
         return s;
      }
   }

   public static int findPrefix(String[] astring, String s) {
      if(astring != null && s != null) {
         for(int i = 0; i < astring.length; ++i) {
            String s1 = astring[i];
            if(s1.startsWith(s)) {
               return i;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   public static int findSuffix(String[] astring, String s) {
      if(astring != null && s != null) {
         for(int i = 0; i < astring.length; ++i) {
            String s1 = astring[i];
            if(s1.endsWith(s)) {
               return i;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   public static String[] remove(String[] astring, int i, int j) {
      if(astring == null) {
         return astring;
      } else if(j > 0 && i < astring.length) {
         if(i >= j) {
            return astring;
         } else {
            ArrayList arraylist = new ArrayList(astring.length);

            for(int k = 0; k < astring.length; ++k) {
               String s = astring[k];
               if(k < i || k >= j) {
                  arraylist.add(s);
               }
            }

            String[] astring1 = (String[])arraylist.toArray(new String[arraylist.size()]);
            return astring1;
         }
      } else {
         return astring;
      }
   }

   public static String removeSuffix(String s, String[] astring) {
      if(s != null && astring != null) {
         int i = s.length();

         for(int j = 0; j < astring.length; ++j) {
            String s1 = astring[j];
            s = removeSuffix(s, s1);
            if(s.length() != i) {
               break;
            }
         }

         return s;
      } else {
         return s;
      }
   }

   public static String removePrefix(String s, String[] astring) {
      if(s != null && astring != null) {
         int i = s.length();

         for(int j = 0; j < astring.length; ++j) {
            String s1 = astring[j];
            s = removePrefix(s, s1);
            if(s.length() != i) {
               break;
            }
         }

         return s;
      } else {
         return s;
      }
   }

   public static String removePrefixSuffix(String s, String[] astring, String[] astring1) {
      s = removePrefix(s, astring);
      s = removeSuffix(s, astring1);
      return s;
   }

   public static String removePrefixSuffix(String s, String s1, String s2) {
      return removePrefixSuffix(s, new String[]{s1}, new String[]{s2});
   }

   public static String getSegment(String s, String s1, String s2) {
      if(s != null && s1 != null && s2 != null) {
         int i = s.indexOf(s1);
         if(i < 0) {
            return null;
         } else {
            int j = s.indexOf(s2, i);
            return j < 0?null:s.substring(i, j + s2.length());
         }
      } else {
         return null;
      }
   }

   public static String addSuffixCheck(String s, String s1) {
      return s != null && s1 != null?(s.endsWith(s1)?s:s + s1):s;
   }

   public static String addPrefixCheck(String s, String s1) {
      return s != null && s1 != null?(s.endsWith(s1)?s:s1 + s):s;
   }
}
