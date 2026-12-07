class Solution {
    public int[] simulateArray(int[] nums, int k) {

        int n = nums.length;

        int [] ans = new int [n];
        
        while(k-- != 0){
            
            for (int i = 0; i < n; i++){
                ans[i] = nums[i];
            }
            
            for (int i = 0; i < n; i++){

                if (i != 0 && nums[i] > nums[i - 1]){
                    ans[i] = ans[i] + 1;
                }
                if (i != n-1 && nums[i] <= nums[i + 1]){
                    ans[i] = ans[i] - 1;
                }
                
            }
            nums = Arrays.copyOf(ans , n);
        }
        return ans;
    }
}