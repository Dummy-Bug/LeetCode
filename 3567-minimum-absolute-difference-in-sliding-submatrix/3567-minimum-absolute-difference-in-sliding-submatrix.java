class Solution {
    public int[][] minAbsDiff(int[][] grid, int k) {

        int m = grid.length;
        int n = grid[0].length;

        int [][] ans = new int[m - k + 1][n - k + 1];
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int i = 0; i <= m - k; i++){
            for (int j = 0; j <= n - k; j++){

                for (int fr = i; fr <= i + k - 1; fr++){
                    for (int fc = j; fc <= j + k - 1; fc++){
                        pq.offer(grid[fr][fc]);
                    }
                }
                
                int minDiff = Integer.MAX_VALUE;
                int prevNum = Integer.MAX_VALUE;
                
                while(!pq.isEmpty()){
                    
                    int num = pq.poll();
                   
                    if (num != prevNum && prevNum != Integer.MAX_VALUE) {
                        minDiff = Math.min(minDiff , Math.abs(num - prevNum));
                    }
                    System.out.println(num + "\t " + prevNum);
                    prevNum = num;

                }
                if (minDiff == Integer.MAX_VALUE) minDiff = 0;
                ans[i][j] = minDiff;
            }
        }
        return ans;
    }
}