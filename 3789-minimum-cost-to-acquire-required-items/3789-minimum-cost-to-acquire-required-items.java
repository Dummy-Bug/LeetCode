class Solution {
    public long minimumCost(int cost1, int cost2, int costBoth, int need1, int need2) {
        
        if (cost2 > cost1){
            return minimumCost(cost2 , cost1 , costBoth , need2 , need1);
        }

        long c1 = cost1;
        long c2 = cost2;
        long both = costBoth;

        if ( (c1 + c2) <= both ){
            return c1 * need1 + c2 * need2;
        }

        if ((c1 >= both) && (c2 >= both)){
            return both * Math.max(need1 , need2);
        }

        if ( (c1 >= both) && (c2 < both) ){
            
            long ans = both * need1;
            
            if (need2 - need1 > 0){
                ans = ans + c2 * (need2 - need1);
            }
            return ans;
        }

        long ans = 0L;
        int minNeed = Math.min(need1 , need2);
        ans = both * minNeed;

        if (minNeed == need1){
            ans = ans + c2 * (need2 - minNeed);
        }else{
            ans = ans + c1 * (need1 - minNeed);
        }
        return ans;
    }
}