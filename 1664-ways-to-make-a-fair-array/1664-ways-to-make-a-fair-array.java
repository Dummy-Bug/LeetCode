class Solution {
    public int waysToMakeFair(int[] nums) {

        int n = nums.length;

        int[] oddRight = new int[n];
        int[] evenRight = new int[n];

        if ((n & 1) == 1) {
            evenRight[n - 1] = nums[n - 1];
            oddRight[n - 1] = 0;
        } else {
            oddRight[n - 1] = nums[n - 1];
            evenRight[n - 1] = 0;
        }

        for (int i = n - 2; i >= 0; i--) {

            if ((i & 1) == 1) {
                oddRight[i] = nums[i] + oddRight[i + 1];
                evenRight[i] = evenRight[i + 1];
            } else {
                evenRight[i] = nums[i] + evenRight[i + 1];
                oddRight[i] = oddRight[i + 1];
            }
        }

        int ans = 0;
        int evenSum = 0;
        int oddSum = 0;

        for (int i = 0; i < n; i++) {

            int totalOddSum = oddSum;
            int totalEvenSum = evenSum;

            if ((i + 1) < n) {
                totalOddSum += evenRight[i + 1];
                totalEvenSum += oddRight[i + 1];
            }

            if ((i & 1) == 1) {
                
                oddSum += nums[i];
                
                if (totalOddSum == totalEvenSum)
                    ans++;

            } else {
                
                evenSum += nums[i];

                if (totalOddSum == totalEvenSum)
                    ans++;
                
            }
        }

        return ans;
    }
}