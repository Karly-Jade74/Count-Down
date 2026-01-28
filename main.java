class Main {
   public static void main(String[] args) {
      countDown(5);
      System.out.println("----");
      countUp(5);
   }

   public static void countUp(int to) {
      if (to < 0)
         return;

      countUp(to - 1);
      System.out.println(to);
   }

   public static void countDown(int from) {
      if (from < 0)
         return;

      System.out.println(from);
      countDown(from - 1);
   }
}
