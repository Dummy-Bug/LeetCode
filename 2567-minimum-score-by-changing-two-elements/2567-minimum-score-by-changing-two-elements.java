class Solution {
    public int minimizeSum(int[] nums) {
        
        Arrays.sort(nums);

        int score = Integer.MAX_VALUE;

        int j = 0;
        int n = nums.length;

        if (n <= 3) return 0;

        for (int i = 1; i >= -1; i--){
            
            int candidate = nums[n - j - 1] - nums[i + 1];
            score = Math.min(score , candidate);
            j++;

        }
        return score;
    }
}