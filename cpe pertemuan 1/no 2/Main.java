import java.util.*;

public class Main {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int maxX = sc.nextInt();
      int maxY = sc.nextInt();
      boolean[][] ground = new boolean[maxX+1][maxY+1];

      String direction = "NESW";
      
      int[] dx = {0, 1, 0, -1};
      int[] dy = {1, 0, -1, 0};
      
      while(sc.hasNextInt()){
         int x = sc.nextInt();
         int y = sc.nextInt();
         int d = direction.indexOf(sc.next().charAt(0)); 
         // 0 = N, 1 = E, 2 = S, 3 = W

         String commands = sc.next();
         boolean lost = false;

         for (char c : commands.toCharArray()){
            if (c == 'L'){
               d = (d + 3) % 4;
               
            } else if (c == 'R'){
               d = (d + 1) % 4;

            } else if (c == 'F'){
               int nx = x + dx[d];
               int ny = y + dy[d];

               if (nx < 0 || nx > maxX || ny < 0 || ny > maxY){
                  if (ground[x][y]){
                     continue;
                  }
                  
                  ground[x][y] = true;
                  lost = true;
                  break;

               } else {
                  x = nx;
                  y = ny;
               }
            }
         }
         System.out.println(x + " " + y + " " + direction.charAt(d) + (lost ? " LOST" : ""));
      }

      sc.close();
   }
}
