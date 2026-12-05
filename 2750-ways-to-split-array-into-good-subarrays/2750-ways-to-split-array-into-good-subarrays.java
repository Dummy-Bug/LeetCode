class Solution {

    private int MOD = 1000000007;

    public int numberOfGoodSubarraySplits(int[] nums) {

        long splits = 0l;

        int prevIndex = -1;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] == 0)
                continue;

            if (prevIndex == -1) {
                splits = 1;
            } else {
                splits = (splits * (i - prevIndex)) % MOD;
            }
            prevIndex = i;
        }
        return (int)splits;
    }
}