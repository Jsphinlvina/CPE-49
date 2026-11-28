import java.util.*;

public class Main {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      
      while (sc.hasNextInt()) {
         int n = sc.nextInt();
         int[] a = new int[n];
         
         for (int i = 0; i < n; i++){
            a[i] = sc.nextInt();
         }

         boolean[] seen = new boolean[n];
         for (int i = 0; i < n-1; i++) {
            int d = Math.abs(a[i] - a[i + 1]);
            
            if (d >= 1 && d < n){
               seen[d] = true;
            }
         }

         boolean jolly = true;
         for (int d = 1; d < n; d++){
            if (!seen[d]){
               jolly = false;
               break;
            }
         }
         
         System.out.println(jolly ? "Jolly" : "Not jolly");
      }
      sc.close();
   }
}
