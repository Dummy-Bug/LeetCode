class Solution {

    private boolean isValid(int r , int c , int m , int n){
        if (r < 0 || c < 0 || r >= m || c >= n) return false;
        return true;
    }

    public int[][] colorBorder(int[][] grid, int row, int col, int color) {

        int m = grid.length;
        int n = grid[0].length;

        boolean[][] visited = new boolean[m][n];
        int[][] neighbors = new int[][] { 
            { -1, 0 }, 
            { 1, 0 }, 
            { 0, -1 }, 
            { 0, 1 } 
            };

        Deque<int[]> q = new ArrayDeque<>();
        q.offer(new int[] { row, col });
        visited[row][col] = true;

        while (!q.isEmpty()) {

            int[] cell = q.poll();
            int r = cell[0];
            int c = cell[1];

            boolean atTheBorder = false;

            for (int[] neighbor : neighbors) {

                int x = r + neighbor[0];
                int y = c + neighbor[1];

                if (isValid(x,y,m,n) && (!visited[x][y]) && grid[x][y] == grid[r][c]) {
                    visited[x][y] = true;
                    q.offer(new int[] { x, y });
                } 
                else if (!isValid(x , y , m , n) || (!visited[x][y] && grid[r][c] != grid[x][y])){
                    atTheBorder = true;
                    continue;
                }
            }
            if (atTheBorder) {
                grid[r][c] = color;
                
            }
        }
        return grid;

    }
}