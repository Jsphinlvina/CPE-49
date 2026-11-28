import java.util.Scanner;
public class cpe7 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine();
        int count[] = new int[26];
        int tot = 0;

        for(int i = 0; i < n; i++){
            String text = scanner.nextLine();

            for(char c : text.toCharArray()){
                char upper = Character.toUpperCase(c); //(c) itu dari for (char c : text.toCharArray()) yg tadi
                if(upper >= 'A'&& upper <= 'Z'){
                    count[upper - 'A']++; //cara mengubah huruf menjadi index array. 'B' - 'A' = 0
                    tot++;
                }
            }
            for(int freq = tot; freq > 0; freq--){ //dr tot terbesar smpe tot 1
                for(int j = 0; j < 26; j++){ // ga ngerti bagian sini ke bawah
                    if(count[j] == freq){
                        System.out.println((char)('A' + j) + " " + freq);
                    }
                }
            }
        }
        scanner.close();
    }
}
