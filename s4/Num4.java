import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Num4 {
    private static boolean dfsKun(List<List<Integer>> list, List<Integer> p, List<Boolean> marked, int v) {
        if (marked.get(v)) {
            return false;
        }
        marked.set(v, true);
        for (int u : list.get(v)) {
            if (p.get(u) == -1 || dfsKun(list, p, marked, p.get(u))) {
                p.set(u, v);
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        List<List<Integer>> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(new ArrayList<>());
        }
        for (int i = 0; i < m; i++) {
            list.get(scanner.nextInt() - 1).add(scanner.nextInt() - 1);
        }
        List<Integer> p = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            p.add(-1);
        }

        int result = 0;
        for (int i = 0; i < n; i++) {
            List<Boolean> marked = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                marked.add(false);
            }
            if (dfsKun(list, p, marked, i)) {
                result++;
            }
        }
        System.out.println(n - result);
    }
}
