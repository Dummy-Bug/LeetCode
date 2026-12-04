class Solution {
    public long minOperationsToMakeMedianK(int[] nums, int k) {
        
        long count = 0;

        Arrays.sort(nums);
        int n = nums.length;
        int half = n/2 ;

        for (int i = 0; i <= half; i++){

            if (nums[i] > k){
                count += nums[i] - k;
            }
        }

        for (int i = half; i < n; i++){

            if (k > nums[i]){
                count += k - nums[i];
            }
        }

        return count;
    }
}