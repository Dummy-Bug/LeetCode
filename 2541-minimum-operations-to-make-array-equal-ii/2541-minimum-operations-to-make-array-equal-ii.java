class Solution {

    private long calculateOperations(int max, int min , int k){
        if (k == 0){
            if (max == min) return 0;
            return -1;
        }
        if ((max - min)% k != 0) return -1l;
        return (long)(max - min)/k;
    }

    public long minOperations(int[] nums1, int[] nums2, int k) {
        
        
        long upOperations = 0;
        long downOperations = 0;

        for (int i = 0; i < nums1.length; i++){

            if (nums1[i] > nums2[i]){
                long operations = calculateOperations(nums1[i] , nums2[i] , k);
                if (operations == -1) return -1;
                upOperations += operations;
            }
            else {
                long operations = calculateOperations(nums2[i] , nums1[i] , k);
                if (operations == -1) return -1;
                downOperations += operations;
            }
        }

        if (upOperations != downOperations) return -1;
        return upOperations;
    }
}