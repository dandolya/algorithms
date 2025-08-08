import java.util.Arrays;
import java.util.Scanner;

public class Num27 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        boolean[] arr = new boolean[b + 1];
        Arrays.fill(arr, true);
        for (int i = 2; i <= Math.sqrt(b); i++) {
            if (arr[i]) {
                for (int j = i + i; j <= b; j = i + j) {
                    arr[j] = false;
                }
            }
        }
        int res = 0;
        for (int i = a; i <= b; i++) {
            if (arr[i]) {
                res++;
            }
        }
        System.out.println(res);
    }
}
