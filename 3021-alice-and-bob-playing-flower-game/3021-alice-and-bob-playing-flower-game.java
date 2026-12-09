class Solution {
    public long flowerGame(int n, int m) {
        
        int even1 = n / 2 ;
        int even2 = m / 2 ;

        int odd1 = n%2 == 0 ? n / 2 : (n / 2) + 1 ;
        int odd2 = m%2 == 0 ? m / 2 : (m / 2) + 1 ;

        return (long)odd1 * even2 + (long)odd2 * even1;
    }
}