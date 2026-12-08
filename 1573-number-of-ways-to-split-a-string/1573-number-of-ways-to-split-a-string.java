class Solution {
    
    private int MOD = 1000000007;

    public int numWays(String s) {
        
        int numOnes = 0;
        int n = s.length();

        for (int i = 0; i < n; i++){

            if (s.charAt(i) == '1') numOnes++;
        }

        if ( (numOnes%3) != 0) return 0;

        if (numOnes == 0) {
            
            int m = n - 2;

            return (int)((((long)m)*((long)m+1)/2) % MOD);
        }

        int requiredCount = numOnes/3;
        long ans = 1L;

        int ones = 0;
        int numStrings = 0;

        int i = 0;
        while (s.charAt(i) != '1'){
            i++;
        }

        while ( i < n){

            if (s.charAt(i) == '1'){
                ones++;
            }
            
            if (ones == requiredCount){
                
                int j = i + 1;
                while (s.charAt(j) != '1'){
                    j++;
                }
                ans = ( ans * (j - i) )%MOD;
                numStrings++;
                if (numStrings == 2) return (int)ans;
                ones = 0;
                i = j;
            }
            else i++;
        }
        return (int)ans;
    }
}