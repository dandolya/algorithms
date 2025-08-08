import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Num3 {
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
        int m = scanner.nextInt();
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> time = new ArrayList<>();
        List<List<Integer>> startCoords = new ArrayList<>();
        List<List<Integer>> endCoords = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            String t = scanner.next();
            time.add((t.charAt(0) - '0') * 600 + (t.charAt(1) - '0') * 60 + (t.charAt(3) - '0') * 10 + (t.charAt(4) - '0'));
            startCoords.add(new ArrayList<>());
            startCoords.get(i).add(scanner.nextInt());
            startCoords.get(i).add(scanner.nextInt());
            endCoords.add(new ArrayList<>());
            endCoords.get(i).add(scanner.nextInt());
            endCoords.get(i).add(scanner.nextInt());
        }
        for (int i = 0; i < m; i++) {
            list.add(new ArrayList<>());
            for (int j = 0; j < m; j++) {
                if (time.get(i) + (Math.abs(endCoords.get(i).getFirst() - startCoords.get(i).getFirst()) +
                        Math.abs(startCoords.get(i).getLast() - endCoords.get(i).getLast()) +
                        Math.abs(startCoords.get(j).getFirst() - endCoords.get(i).getFirst()) +
                        Math.abs(endCoords.get(i).getLast() - startCoords.get(j).getLast())) < time.get(j)) {
                    list.get(i).add(j);
                }
            }
        }

        List<Integer> p = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            p.add(-1);
        }

        int result = 0;
        for (int i = 0; i < m; i++) {
            List<Boolean> marked = new ArrayList<>();
            for (int j = 0; j < m; j++) {
                marked.add(false);
            }
            if (dfsKun(list, p, marked, i)) {
                result++;
            }
        }
        System.out.println(m - result);
    }
}
