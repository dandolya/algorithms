import java.util.Scanner;

public class Num25 {
    static long pow(long a, long n, long m) {
        if (n == 1) {
            return a % m;
        }
        if (n % 2 == 0) {
            return pow(((a % m) * (a % m)) % m, n / 2, m) % m;
        } else {
            return ((a % m) * pow(a, n - 1, m)) % m;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(pow(scanner.nextLong(), scanner.nextLong(), scanner.nextLong()));
    }
}
