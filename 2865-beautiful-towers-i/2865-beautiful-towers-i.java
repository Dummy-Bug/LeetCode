class Solution {

    private long getLeftSum(int [] nums , int end , int min){

        long sum = 0L;

        while (end >= 0){

            if (nums[end] <= min){
                sum += nums[end];
                min = nums[end];
            }
            else {
                sum += min;
            }
            end--;
        }

        return sum;

    }

    private long getRightSum(int [] nums , int start , int min){

        long sum = 0L;

        while(start < nums.length){

            if (nums[start] <= min){
                sum += nums[start];
                min = nums[start];
            }
            else {
                sum += min;
            }
            start++;
        }
        return sum;
    }

    public long maximumSumOfHeights(int[] heights) {
        
        int n = heights.length;
        long maxSum = 0L;

        for (int i = 0; i < n; i++){

            long leftSum = getLeftSum(heights, i - 1,heights[i]);
            long rightSum = getRightSum(heights , i + 1, heights[i]);
            long currentSum = leftSum + rightSum + heights[i];

            maxSum = Math.max(maxSum , currentSum);
        }

        return maxSum;
    }
}