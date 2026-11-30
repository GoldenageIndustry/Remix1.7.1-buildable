package me.remix.util;

public final class Stopwatch {
   private static int[] unusedHistory;
   private long lastTimeMs = this.currentTimeMs();

   public long currentTimeMs() {
      long var10000 = System.nanoTime();
      return var10000 / 1000000L;
   }

   public boolean hasElapsed(long long1) {
      return this.currentTimeMs() - this.lastTimeMs >= long1;
   }

   public static void setHistory(int[] arr) {
      unusedHistory = arr;
   }

   public void reset() {
      this.lastTimeMs = this.currentTimeMs();
   }

   public long elapsedMs() {
      return this.currentTimeMs() - this.lastTimeMs;
   }

   public static int[] getHistory() {
      return unusedHistory;
   }

   public boolean hasElapsedAndReset(long long1) {
      if (this.currentTimeMs() - this.lastTimeMs >= long1) {
         this.reset();
         return true;
      } else {
         return false;
      }
   }
}
