import java.util.*;

public class Main {
   public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      int lineCount = Integer.parseInt(scanner.nextLine().trim());
      int[] letterCount = new int[26];

      for (int i = 0; i < lineCount; i++) {
         if (!scanner.hasNextLine()) {
            break;
         }
         String line = scanner.nextLine();
         for (char c : line.toCharArray()) {
            if (Character.isLetter(c)) {
               letterCount[Character.toUpperCase(c) - 'A']++;
            }
         }
      }

      for (int round = 0; round < 26; round++) {
         int bestLetter = -1;
         for (int letter = 0; letter < 26; letter++) {
            if (letterCount[letter] == 0) {
               continue;
            }
            if (bestLetter == -1 || letterCount[letter] > letterCount[bestLetter]) {
               bestLetter = letter;
            }
         }

         if (bestLetter == -1) {
            break;
         }

         System.out.println((char) ('A' + bestLetter) + " " + letterCount[bestLetter]);
         letterCount[bestLetter] = 0;
      }

      scanner.close();
   }
}