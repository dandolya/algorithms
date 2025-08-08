import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.*;

public class Num5 {
    private static boolean dfsKun(List<List<Integer>> list, List<Integer> p,  List<Boolean> marked, int v) {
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

    public static void main(String[] args) throws FileNotFoundException {
        //Scanner scanner = new Scanner(System.in);
        Scanner scanner = new Scanner(new File("input.txt"));
        PrintWriter out = new PrintWriter(new File("output.txt"));

        int n = scanner.nextInt();
        List<Integer> p = new ArrayList<>();
        Map<String, Integer> map = new HashMap<>();
        Map<Integer, String> map2 = new HashMap<>();
        int count = 0;
        List<List<Integer>> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String s = scanner.next();
            list.add(new ArrayList<>());

            for (int j = 0; j < s.length(); j++) {
                //System.out.println("" + s.charAt(j));
                if (!map.containsKey("" + s.charAt(j))) {
                    map.put("" + s.charAt(j), count);
                    map2.put(count, "" + s.charAt(j));
                    count++;
                    p.add(-1);
                }
                list.get(i).add(map.get("" + s.charAt(j)));
            }
            for (int j = 0; j < s.length() - 1; j++) {
                for (int k = j + 1; k < s.length(); k++) {
                    //System.out.println("" + s.charAt(j) + s.charAt(k));
                    if (!map.containsKey("" + s.charAt(j) + s.charAt(k))) {
                        map.put("" + s.charAt(j) + s.charAt(k), count);
                        map2.put(count, "" + s.charAt(j) + s.charAt(k));
                        count++;
                        p.add(-1);
                    }
                    list.get(i).add(map.get("" + s.charAt(j) + s.charAt(k)));
                }
            }
            for (int j = 0; j < s.length() - 2; j++) {
                for (int k = j + 1; k < s.length() - 1; k++) {
                    for (int l = k + 1; l < s.length(); l++) {
                        //System.out.println("" + s.charAt(j) + s.charAt(k) + s.charAt(l) + s.charAt(o)));
                        if (!map.containsKey("" + s.charAt(j) + s.charAt(k) + s.charAt(l))) {
                            map.put("" + s.charAt(j) + s.charAt(k) + s.charAt(l), count);
                            map2.put(count, "" + s.charAt(j) + s.charAt(k) + s.charAt(l));
                            count++;
                            p.add(-1);
                        }
                        list.get(i).add(map.get("" + s.charAt(j) + s.charAt(k) + s.charAt(l)));
                    }
                }
            }
            for (int j = 0; j < s.length() - 3; j++) {
                for (int k = j + 1; k < s.length() - 2; k++) {
                    for (int l = k + 1; l < s.length() - 1; l++) {
                        for (int o = l + 1; o < s.length(); o++) {
                            //System.out.println("" + s.charAt(j) + s.charAt(k) + s.charAt(l) + s.charAt(o)));
                            if (!map.containsKey("" + s.charAt(j) + s.charAt(k) + s.charAt(l) + s.charAt(o))) {
                                map.put("" + s.charAt(j) + s.charAt(k) + s.charAt(l) + s.charAt(o), count);
                                map2.put(count, "" + s.charAt(j) + s.charAt(k) + s.charAt(l) + s.charAt(o));
                                count++;
                                p.add(-1);
                            }
                            list.get(i).add(map.get("" + s.charAt(j) + s.charAt(k) + s.charAt(l) + s.charAt(o)));
                        }
                    }
                }
            }
        }

        List<Boolean> marked;
        for (int i = 0; i < n; i++) {
            marked = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                marked.add(false);
            }
            dfsKun(list, p, marked, i);
        }

        List<String> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            result.add(null);
        }
        for (int i = 0; i < p.size(); i++) {
            if (p.get(i) != -1) {
                result.set(p.get(i), map2.get(i));
            }
        }
        for (int i = 0; i < n; i++) {
            if (result.get(i) == null) {
                out.println("-1");
                out.close();
                //System.out.println(-1);
                return;
            }
        }
        for (int i = 0; i < n; i++) {
            //System.out.println(result.get(i));
            out.println(result.get(i));
        }
        scanner.close();
        out.close();
    }
}
