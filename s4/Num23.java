import java.util.Scanner;

public class Num23 {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        Scanner scanner = new Scanner(System.in);
        int p = scanner.nextInt();
        if (p == 1) {
            System.out.println(0);
            return;
        }
        int[] arr = new int[p];
        arr[1] = 1;
        int sum = 1;
        int count = 1;
        for (int i = 2; i < p; i++) {
            arr[i] = (int)((p - ((long)(p / i) * arr[p % i]) % p + p) % p);
            sum += arr[i];
            sum %= p;
            count++;
            if (count == 100) {
                sb.append(sum).append("\n");
                count = 0;
                sum = 0;
            }
        }
        if (count > 0) {
            sb.append(sum).append("\n");
        }
        System.out.println(sb);
    }
}
