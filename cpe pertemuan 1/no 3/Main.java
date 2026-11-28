import java.util.*;

public class Main {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      boolean opening = true; 
      
      while (sc.hasNextLine()) { 
         String line = sc.nextLine(); 
         String result = ""; 
         
         for (char c : line.toCharArray()) { 
            if (c == '"') { 
               result += opening ? "``" : "''"; 
               opening = !opening; 
               
            } else {
               result += c; 
            }
         }
         
         System.out.println(result);
      }
      sc.close();
   }
}