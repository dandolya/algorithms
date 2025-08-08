import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Num7 {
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
        int[] arr = new int[n];
        long max = 0;
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
            if (arr[i] > 0) {
                max += arr[i];
            }
        }
        List<List<Integer>> dataList = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            dataList.add(new ArrayList<>());
            int a = scanner.nextInt();
            for (int j = 0; j < a; j++) {
                dataList.get(i).add(scanner.nextInt() - 1);
            }
        }
        int[][] matrix = new int[n + 2][n + 2];
        for (int i = 0; i < n; i++) {
            if (arr[i] > 0) {
                matrix[0][i + 1] = arr[i];
            } else {
                matrix[i + 1][n + 1] = -arr[i];
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < dataList.get(i).size(); j++) {
                matrix[i + 1][dataList.get(i).get(j) + 1] = Integer.MAX_VALUE;
                //matrix[dataList.get(i).get(j) + 1][i + 1] = Integer.MAX_VALUE;
                //System.out.println(dataList.get(i).get(j) + 1 + " -> " + (i + 1));
            }
        }

        //for (int i = 0; i < matrix.length; i++) {
        //    System.out.println(Arrays.toString(matrix[i]));
        //}


        int[][] f = new int[n + 2][n + 2];
        boolean[] marked = new boolean[n + 2];
        int result = 0;
        while (true) {
            Arrays.fill(marked, false);
            int res = dfs(matrix, f, marked, 0, Integer.MAX_VALUE);
            result += res;
            if (res == 0) {
                break;
            }
        }
        System.out.println(max - result);
    }
}
