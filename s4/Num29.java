import java.util.Scanner;

public class Num29 {
    private static long gcd(long a, long b) {
        if (b == 0) {
            return a;
        } else {
            return gcd(b, a % b);
        }
    }

    private static long lcm(long a, long b) {
        return Math.abs((a / gcd(a, b)) * b);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        if (n <= 2) {
            System.out.println(n);
        } else if (n % 2 == 1) {
            System.out.println((long) n * (n - 1) * (n - 2));
        } else {
            System.out.println(Math.max((long)(n - 1) * (n - 2) * (n - 3), lcm(lcm(n, n - 1), n - 3)));
        }
    }
}
