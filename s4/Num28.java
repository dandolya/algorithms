import java.util.Scanner;

public class Num28 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean flag = false;
        int n = scanner.nextInt();
        int copyN = n;
        for (int i = 2; i <= Math.sqrt(copyN); i++) {
            int count = 0;
            while (n % i == 0) {
                count++;
                n = n / i;
            }
            if (count > 0) {
                if (flag) {
                    System.out.print("*");
                }
                if (count != 1) {
                    System.out.print(i + "^" + count);
                } else {
                    System.out.print(i);
                }
                flag = true;
            }
        }
        if (n != 1) {
            if (n != copyN) {
                System.out.print("*");
                System.out.print(n);
            } else {
                System.out.print(n);
            }
        }
    }
}
