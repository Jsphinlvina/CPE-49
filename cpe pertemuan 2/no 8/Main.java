import java.util.*;

public class Main {

   static int countOnes(long number) {
      int ones = 0;
      while (number > 0) {
         ones += number & 1;
         number >>= 1;
      }
      return ones;
   }

   static int countOnesManual(long number) {
      int ones = 0;
      while (number > 0) {
         if (number % 2 == 1) { 
            ones++;
         }
         number = number / 2; 
      }
      return ones;
   }

   public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      int caseCount = scanner.nextInt();

      for (int caseNo = 0; caseNo < caseCount; caseNo++) {
         String text = scanner.next();
         long decimalValue = Long.parseLong(text);
         long hexValue = Long.parseLong(text, 16);
         System.out.println(countOnes(decimalValue) + " " + countOnes(hexValue));
      }
      scanner.close();
   }
}