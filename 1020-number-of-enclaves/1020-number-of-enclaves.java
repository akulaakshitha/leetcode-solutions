class Solution {
    int count;
    boolean boundary;

    public int numEnclaves(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        boolean[][] visited = new boolean[m][n];
        int ans = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1 && !visited[i][j]) {
                    count = 0;
                    boundary = false;

                    dfs(grid, visited, i, j);

                    if (!boundary) {
                        ans += count;
                    }
                }
            }
        }
        return ans;
    }

    void dfs(int[][] grid, boolean[][] visited, int r, int c) {
        int m = grid.length;
        int n = grid[0].length;

        if (r < 0 || c < 0 || r >= m || c >= n ||
            grid[r][c] == 0 || visited[r][c]) {
            return;
        }

        visited[r][c] = true;
        count++;

        if (r == 0 || c == 0 || r == m - 1 || c == n - 1) {
            boundary = true;
        }

        dfs(grid, visited, r + 1, c);
        dfs(grid, visited, r - 1, c);
        dfs(grid, visited, r, c + 1);
        dfs(grid, visited, r, c - 1);
    }
}