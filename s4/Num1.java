import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Num1 {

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
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> p = new ArrayList<>();
        List<Boolean> marked;
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        for (int i = 0; i < a; i++) {
            int v = -1;
            list.add(new ArrayList<>());
            while (true) {
                v = scanner.nextInt();
                if (v == 0) {
                    break;
                }
                list.get(i).add(v - 1);
            }
        }

        for (int i = 0; i < b; i++) {
            p.add(-1);
        }

        for (int i = 0; i < a; i++) {
            marked = new ArrayList<>();
            for (int j = 0; j < a; j++) {
                marked.add(false);
            }
            dfsKun(list, p, marked, i);
        }

        int count = 0;
        for (int i = 0; i < b; i++) {
            if (p.get(i) != -1) {
                count++;
            }
        }
        System.out.println(count);
        for (int i = 0; i < b; i++) {
            if (p.get(i) != -1) {
                System.out.println(p.get(i) + 1 + " " + (i + 1));
            }
        }
    }
}

