import java.util.Scanner;

public class Num22 {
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

    private static long lcm(int a, int b) {
        return Math.abs((a / gcd(a, b)) * b);
    }

    private static String f(int a, int b, int n, int m) {
        int d = gcd(n, m);
        if ((b - a) % d != 0) {
            return "NO";
        }
        long[] res = dio(n / d, m / d);
        long k = ((long)(b - a) / d % (m / d)) * (res[1] % (m / d)) % (m / d);
        if (k < 0) k += (m / d);
        long x = a + (long)n * k;
        long p = lcm(n, m);
        x %= p;
        if (x < 0) x += p;
        return "YES " + x + " " + p;
    }


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(f(scanner.nextInt(), scanner.nextInt(), scanner.nextInt(), scanner.nextInt())).append("\n");
        }
        System.out.println(sb);
    }
}
