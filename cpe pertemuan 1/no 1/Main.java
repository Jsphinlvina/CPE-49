import java.util.*;

public class Main {
   static int cycle(long n) {
      int count = 1;
      while (n != 1) {

         if (n % 2 == 0) {
            n /= 2;

         } else {
            n = 3 * n + 1;
         }

         count++;
      }
      return count;
   }

   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);

      while (sc.hasNextInt()) {

         int i = sc.nextInt();
         int j = sc.nextInt();

         int lo = Math.min(i, j), hi = Math.max(i, j);
         int best = 0;

         for (int n = lo; n <= hi; n++) {
            best = Math.max(best, cycle(n));
         }

         System.out.println(i + " " + j + " " + best);
      }
      sc.close();
   }
}