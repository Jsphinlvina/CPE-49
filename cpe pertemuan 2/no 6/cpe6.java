import java.util.Scanner;

public class cpe6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        for (int i = 0; i < n; i++) {
            int num = scanner.nextInt();

            int maxIndex = 1;
            int fib[] = new int[100];

            fib[0] = 1;
            fib[1] = 2; // harus ditentuin dulu soalnya rumusnya kan fib[j-1] kl ga ditentuin nanti
                        // mines

            for (int j = 2; fib[j - 1] < num; j++) { // fib[j - 1] < num biar fib nggak lebih dr angka akhir user
                fib[j] = fib[j - 1] + fib[j - 2]; // kawabahnya gak ngerti
                maxIndex = j;
            }

            // for (int j = 0; j < fib.length; j++) {
            // if (fib[j] <= num) {
            // maxIndex = j;
            // } else {
            // break;
            // }
            // }
            int remaining = num;
            String result = "";
            boolean started = false;

            for (int j = maxIndex; j >= 0; j--) {
                if (fib[j] <= remaining) {
                    result += "1";
                    remaining -= fib[j];
                    started = true;
                } else if (started) {
                    result += "0";
                }
            }
            System.out.println(num + " = " + result + " (fib)");
        }
        scanner.close();
    }
}
