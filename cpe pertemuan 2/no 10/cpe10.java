import java.util.Scanner;
public class cpe10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n;
        while(scanner.hasNextInt()){
            n = scanner.nextInt();
            int num[] = new int[n];
            int sum[] = new int[n-1];

            for(int i = 0; i < n; i++){
                num[i] = scanner.nextInt();
            }
            for(int i = 0; i < n; i++){
                sum[i] = Math.abs(num[i] - num[i+1]); //absolut/mutlak biar gaada mine (-)
                //gapake Math.abs hrs di if <0 terus dikali *-1 biar minesnya ilang
            }
            // if(sum[i])
        }
        scanner.close();
    }
}