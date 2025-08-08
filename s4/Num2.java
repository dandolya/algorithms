import java.util.*;

public class Num2 {
    private static boolean dfsKun(List<List<Integer>> list, Map<Integer, Integer> p, List<Boolean> marked, int v) {
        if (marked.get(v)) {
            return false;
        }
        marked.set(v, true);
        for (int u : list.get(v)) {
            if (!p.containsKey(u) || dfsKun(list, p, marked, p.get(u))) {
                p.put(u, v);
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        List<List<Boolean>> booleans = new ArrayList<>();
        int free = 0;
        for (int i = 0; i < n; i++) {
            booleans.add(new ArrayList<>());
            String s = scanner.next();
            for (int j = 0; j < m; j++) {
                booleans.get(i).add(s.charAt(j) == '*');
                if (booleans.get(i).get(j)) {
                    free++;
                }
            }
        }
        List<List<Integer>> list = new ArrayList<>();
        int index = 0;
        for (int i = 0; i < n * m; i++) {
            list.add(new ArrayList<>());
        }
        while (index < n * m) {
                //System.out.println(booleans);
                //System.out.println(index);
                //System.out.println(index / m);
                //System.out.println(index % m);
            if (booleans.get(index / m).get(index % m)) {
                if (index % m - 1 >= 0 && booleans.get(index / m).get(index % m - 1)) {
                    list.get(index).add(index - 1);
                }
                if (index % m + 1 < m && booleans.get(index / m).get(index % m + 1)) {
                    list.get(index).add(index + 1);
                }
                if (index - m >= 0 && booleans.get(index / m - 1).get(index % m)) {
                    list.get(index).add(index - m);
                }
                if (index + m < n * m && booleans.get(index / m + 1).get(index % m)) {
                    list.get(index).add(index + m);
                }
                //System.out.println(list);
            }
            index += m % 2 == 1 ? 2 : (m - index % m > 2 ? 2 : (m - index % m == 2 ? 3 : 1));
        }
        // p - будет теперь map
        Map<Integer, Integer> p = new HashMap<>();
        int result = 0;
        for (int i = 0; i < n * m; i++) {
            List<Boolean> marked = new ArrayList<>();
            for (int j = 0; j < n * m; j++) {
                marked.add(false);
            }
            if (dfsKun(list, p, marked, i)) {
                result++;
            }
        }
        if (b * 2 <= a) {
            System.out.println(free * b);
        } else {
            System.out.println((free - result * 2) * b + result * a);
        }
    }
}
