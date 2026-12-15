class Solution {
    
    int MOD = 1000000007;
    Long [][][] dp;

    public int countPathsWithXorValue(int[][] grid, int k) {
        
        int m = grid.length;
        int n = grid[0].length;
        dp = new Long[m][n][100];

        return (int)helper(grid , m - 1, n - 1, k);
    }

    private boolean isValid(int r, int c, int m , int n){
        if (r < 0 || r == m || c < 0 || c == n) return false;
        return true;
    }

    private long helper(int [][] grid, int i , int j , int xor){

        if (i == 0 && j == 0){
            if (grid[0][0] == xor) return 1L;
            return 0L;
        }


        if (dp[i][j][xor] != null) return dp[i][j][xor];

        long countLeft = 0L;
        if (isValid(i - 1, j , grid.length , grid[0].length)){
            countLeft = helper(grid , i - 1, j , xor ^ grid[i][j]);
        }
        long countAbove = 0L;
        if (isValid(i , j - 1, grid.length , grid[0].length)){
            countAbove = helper(grid , i, j - 1 , xor ^ grid[i][j]);
        }

        return dp[i][j][xor] = (countLeft + countAbove) % MOD;
    }
}