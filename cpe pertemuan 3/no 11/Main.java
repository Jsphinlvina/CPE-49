import java.util.*;

public class Main {
   public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      int caseCount = scanner.nextInt();

      for (int caseNo = 0; caseNo < caseCount; caseNo++) {
         int relativeCount = scanner.nextInt();
         int[] houses = new int[relativeCount];

         for (int i = 0; i < relativeCount; i++) {
            houses[i] = scanner.nextInt();
         }

         Arrays.sort(houses);
         int median = houses[relativeCount / 2];

         long totalDistance = 0;
         for (int i = 0; i < relativeCount; i++) {
            totalDistance += Math.abs(houses[i] - median);
         }

         System.out.println(totalDistance);
      }
      scanner.close();
   }
}