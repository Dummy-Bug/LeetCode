class Solution {

    private boolean isValid(int i, int j, int n) {

        if (i >= n | j >= n || i < 0 || j < 0)
            return false;
        return true;
    }

    private void updateRows(int[][] grid, int n) {

        for (int i = 0; i < n; i++) {
            for (int j = 1; j < n; j++) {
                grid[i][j] += grid[i][j - 1];
            }
        }
    }

    private void updateColumns(int[][] grid, int n) {

        for (int j = 0; j < n; j++){
            for (int i = 1; i < n; i++){
                grid[i][j] += grid[i - 1][j];
            }
        }
    }

    public int[][] rangeAddQueries(int n, int[][] queries) {

        int[][] grid = new int[n][n];

        for (int[] query : queries) {

            int rf = query[0];
            int cf = query[1];

            int rl = query[2];
            int cl = query[3];

            grid[rf][cf] += 1;

            if (isValid(rl + 1, cf , n)) {
                grid[rl + 1][cf] += -1;
            }
            if (isValid(rf, cl + 1 , n)) {
                grid[rf][cl + 1] += -1;
            }
            if (isValid(rl + 1, cl + 1 , n)) {
                grid[rl + 1][cl + 1] += 1;
            }
        }

        updateRows(grid, n);
        updateColumns(grid, n);

        return grid;
    }
}