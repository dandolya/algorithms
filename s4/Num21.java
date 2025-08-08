import java.util.List;
import java.util.Scanner;

public class Num21 {
    private static int gcd(int a, int b) {
        if (b == 0) {
            return a;
        } else {
            return gcd(b, a % b);
        }
    }

    private static long[] dio(int a, int b) {
        if (b == 0) {
            return new long[]{a, 1, 0};
        } else {
            long[] oldRes =  dio(b, a % b);
            return new long[]{oldRes[0], oldRes[2], oldRes[1] - oldRes[2] * (a / b)};
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();
        int d = gcd(a, b);

        if (c % d != 0) {
            System.out.println("Impossible");
            return;
        }
        long[] result = dio(a, b);
        long x = result[1] * (c / d);
        long y = result[2] * (c / d);

        long k = (-x) / (b / d);
        if (x + (b / d) * k < 0) {
            k++;
        }
        x = x + (b / d) * k;
        y = y - (a / d) * k;
        System.out.println(x + " " + y);
    }
}
