import java.util.*;

public class Main {
   public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      int caseCount = scanner.nextInt();

      for (int caseNo = 0; caseNo < caseCount; caseNo++) {
         int dayCount = scanner.nextInt();
         int partyCount = scanner.nextInt();
         boolean[] strike = new boolean[dayCount + 1];

         for (int i = 0; i < partyCount; i++) {
            int interval = scanner.nextInt();

            for (int day = interval; day <= dayCount; day += interval) {
               strike[day] = true;
            }
         }

         int lostDays = 0;
         for (int day = 1; day <= dayCount; day++) {
            if (strike[day] && day % 7 != 6 && day % 7 != 0) {
               lostDays++;
            }
         }

         System.out.println(lostDays);
      }
      scanner.close();
   }
}