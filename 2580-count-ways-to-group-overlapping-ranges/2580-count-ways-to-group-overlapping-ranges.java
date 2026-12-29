class Solution {

    private int MOD = 1000000007;

    public int countWays(int[][] ranges) {

        int units = 1;

        Arrays.sort(ranges, (r1, r2) -> r1[0] - r2[0]);

        int n = ranges.length;

        int[] prev = ranges[0];

        for (int i = 1; i < n; i++) {

            int[] current = ranges[i];

            if (current[0] <= prev[1]) {

                prev[1] = Math.max(current[1], prev[1]);

            } else {
                units++;
                prev = current;
            }
        }
        // System.out.println(units);
        return (int) power(2, units);
    }

    private long power(int a, int n) {

        if (n == 1)
            return a;
        if (n == 0)
            return 1L;

        long result = power(a, n / 2);

        result = (result * result) % MOD;
        if ((n & 1) == 1)
            return (result * a) % MOD;
        return result;

    }
}