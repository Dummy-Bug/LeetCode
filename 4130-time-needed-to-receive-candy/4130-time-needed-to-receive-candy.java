class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        
        int left = numChildren + 1;
        int time = 0;

        while(true){
           
            int give = 8 + Math.max(0,4 - numAdults);
           
            left -= give;
            if (left <= 0) return time;

            numAdults = Math.max(0 , numAdults - 4);

            time += 5; 
        }
    }
}