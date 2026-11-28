import java.util.*;

public class Main {
   public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      long[] fibonacci = new long[40];

      fibonacci[0] = 1;
      fibonacci[1] = 2;

      for (int i = 2; i < 40; i++) {
         fibonacci[i] = fibonacci[i - 1] + fibonacci[i - 2];
      }

      int caseCount = scanner.nextInt();

      for (int caseNo = 0; caseNo < caseCount; caseNo++) {
         int number = scanner.nextInt();
         long remaining = number; // sisa yang belum terwakili

         StringBuilder result = new StringBuilder();
         boolean started = false; // sudah ada angka 1 pertama?

         for (int i = 39; i >= 0; i--) {
            if (fibonacci[i] <= remaining) {
               remaining -= fibonacci[i];
               result.append('1');
               started = true;
            } else if (started) {
               result.append('0');
            }
         }

         if (result.length() == 0) {
            result.append('0');
         }

         System.out.println(number + " = " + result + " (fib)");
      }
      scanner.close();
   }
}