class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        
        Set<Integer> set = new HashSet<>();

        int i = 0;
        long sum = 0;
        long maxSum = 0;

        for (int j = 0; j < nums.length; j++){

            sum = sum + nums[j];

            if (!set.add(nums[j])){

                while ( i < j){
                    int num = nums[i];
                    sum -= num;
                    i++;
                    if (num == nums[j]){
                        break;
                    }
                    set.remove(num);
                }
            }
            if (j - i + 1 == k){
                maxSum = Math.max(maxSum , sum);
                sum -= nums[i];
                set.remove(nums[i]);
                i++;
            }
        }
        return maxSum;
    }
}