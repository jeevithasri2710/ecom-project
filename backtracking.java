public class backtracking {
    static void fp(int[][] grid, int m, int n, int r, int c, String path) {
        if (r == m - 1 && c == n - 1) {
            System.out.println(path);
            return;
        }

        if (r >= m || c >= n || grid[r][c] == 1) {
            return;
        }

        fp(grid, m, n, r + 1, c, path + "D");
        fp(grid, m, n, r, c + 1, path + "R");
    }

    public static void main(String[] args) {
        int m = 3, n = 3;
        int[][] grid = {
            {0, 0, 1},
            {0, 1, 0},
            {0, 0, 0}
        };
        fp(grid, m, n, 0, 0, "");
    }
}

    

