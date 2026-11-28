import java.util.*;

public class Main {
   public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      String[] lines = new String[1000]; // ["Rene Decartes once said,", ""I think, therefore I am.""]
      int lineCount = 0; // 2
      int maxLength = 0; // 26

      while (scanner.hasNextLine()) {
         String line = scanner.nextLine();
         lines[lineCount] = line;
         
         if (line.length() > maxLength) {
            maxLength = line.length();
         }
         
         lineCount++;
      }

      char[][] grid = new char[lineCount][maxLength];
      for (int row = 0; row < lineCount; row++) {
         for (int col = 0; col < maxLength; col++) {

            if (col < lines[row].length()) {
               grid[row][col] = lines[row].charAt(col);
            } else {
               grid[row][col] = ' ';
            }
         }
      }

      for (int col = 0; col < maxLength; col++) {
         for (int row = lineCount - 1; row >= 0; row--) {
            System.out.print(grid[row][col]);
         }
         System.out.println();
      }
      scanner.close();
   }
}