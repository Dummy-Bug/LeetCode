class Solution {

    private int findGcd(int a , int b){

        if (b > a) return findGcd(b , a);

        if (b == 0) return a;

        return findGcd(b , a%b);
    }

    public int subarrayGCD(int[] nums, int k) {

        int ans = 0;
        
        int n = nums.length;

        for (int i = 0; i < n; i++){

            int gcd = nums[i];

            for (int j = i; j < n; j++){

                gcd = findGcd(gcd , nums[j]);

                if (gcd == k)  ans++;
                if (gcd < k) break;
            }
        }
        return ans;
    }
}