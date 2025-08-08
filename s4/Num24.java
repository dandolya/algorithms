import java.math.BigInteger;
import java.util.Random;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class Num24 {
    private static long gcd(long a, long b) {
        if (b == 0) {
            return a;
        } else {
            return gcd(b, a % b);
        }
    }

    private static long pow(long a, long n, long mod) {
        if (n == 0) {
            return 1;
        }
        if (n % 2 == 0) {
            return (pow((a * a) % mod, n / 2, mod)) % mod;
        } else {
            return (a * (pow(a, n - 1, mod) % mod)) % mod;
        }
    }

    private static String f(long n) {
        BigInteger N = BigInteger.valueOf(n);
        if (n == 1 || n == 4) {
            return "NO";
        }
        if (n == 2 || n == 3) {
            return "YES";
        }

        long t = n - 1;
        int count = 0;
        while (t % 2 == 0) {
            t = t / 2;
            count++;
        }
        BigInteger T = BigInteger.valueOf(t);


        for (int i = 0; i < 10; i++) {
            long a = ThreadLocalRandom.current().nextLong(1, n - 2);
            BigInteger A = BigInteger.valueOf(a);

            BigInteger X = A.modPow(T, N);
            if (X.equals(BigInteger.ONE) || X.equals(N.subtract(BigInteger.ONE))) {
                continue;
            }

            for (int j = 0; j < count - 1; j++) {
                X = X.multiply(X).mod(N);
                if (X.equals(N.subtract(BigInteger.ONE))) {
                    break;
                }
            }
            if (X.equals(N.subtract(BigInteger.ONE))) {
                continue;
            }
            return "NO";
        }
        return "YES";
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(f(scanner.nextLong())).append("\n");
        }
        System.out.println(sb);
    }
}
