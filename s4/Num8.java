import java.util.*;

public class Num8 {
    private static int dfs(int[][] matrix, int[][] f, boolean[] marked, int v, int delta) {
        if (v == matrix.length - 1) {
            return delta;
        }
        if (marked[v]) {
            return 0;
        }
        marked[v] = true;
        for (int i = 0; i < matrix.length; i++) {
            if (matrix[v][i] - f[v][i] > 0) {
                int delt = dfs(matrix, f, marked, i, Math.min(delta, matrix[v][i] - f[v][i]));
                if (delt > 0) {
                    f[v][i] += delt;
                    f[i][v] -= delt;
                    return delt;
                }
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int[][] matrix = new int[n][n];
        List<List<Integer>> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(new ArrayList<>());
        }
        for (int i = 0; i < m; i++) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            int c = scanner.nextInt();
            matrix[a - 1][b - 1] = c;
            list.get(a - 1).add(b - 1);
            list.get(b - 1).add(a - 1);
        }
        int[][] f = new int[n][n];
        boolean[] marked = new boolean[n];
        long result = 0;
        while (true) {
            Arrays.fill(marked, false);
            int res = dfs(matrix, f, marked, 0, Integer.MAX_VALUE);
            result += res;
            if (res == 0) {
                break;
            }
        }

        System.out.println(result);
    }
}
