class Solution {
    public int alternatingSubarray(int[] nums) {
        
        int maxLength = -1;
        int left = 0;
        boolean positive = true;

        for (int right = 1; right < nums.length; right++){

            if (nums[right] - nums[right - 1] == 1){
                
                if (positive){
                    maxLength = Math.max(maxLength , right - left + 1);
                    positive = false;
                }
                
                else {
                    left = right - 1;
                }
                continue;
            }
            else if (nums[right] - nums[right - 1] == -1){
                if (!positive){
                    maxLength = Math.max(maxLength , right - left + 1);
                    positive = true;
                    continue;
                }
            }
            left = right;
            positive = true;


        }
        return maxLength;
    }
}