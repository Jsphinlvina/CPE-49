import java.util.*;

public class Main {
   public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      int caseCount = scanner.nextInt(); 

      for (int caseNo = 0; caseNo < caseCount; caseNo++) {
         int length = scanner.nextInt(); 
         int[] wagons = new int[length];

         for (int i = 0; i < length; i++) { 
            wagons[i] = scanner.nextInt();
         }

         int swapCount = 0; 
         //                    1        3
         for (int round = 0; round < length - 1; round++) { 
            // diminus karena sudah pasti putaran yang terakhir sudah terurut semua
            for (int i = 0; i < length - 1 - round; i++) { // diminus satu karena membandingkan dengan index berikutnya
               
               if (wagons[i] > wagons[i + 1]) { 
                  int temp = wagons[i]; 
                  
                  wagons[i] = wagons[i + 1];
                  wagons[i + 1] = temp;
                  swapCount++;
               }
            }
         }

         System.out.println("Optimal train swapping takes " + swapCount + " swaps.");
      }
      scanner.close();
   }
}