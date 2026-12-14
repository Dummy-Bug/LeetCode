class Solution {
    public long minSum(int[] nums1, int[] nums2) {
        
        long sum1 = 0L;
        long sum2 = 0L;

        int zeroCount1 = 0;
        int zeroCount2 = 0;

        for (int num : nums1){
            sum1 += num;

            if (num == 0) zeroCount1++;
        }

        for (int num : nums2){
            sum2 += num;

            if (num == 0) zeroCount2++;
        }

        if (sum1 + zeroCount1 > sum2 + zeroCount2){
            return minSum(nums2 , nums1);
        }

        long ans = sum2 + zeroCount2;

    
        if (zeroCount1 == 0) return ans == sum1 ? ans : -1;

        return ans;


    }
}