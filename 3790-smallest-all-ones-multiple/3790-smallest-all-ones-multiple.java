class Solution {
    public int minAllOneMultiple(int k) {
        
        Set<Integer> set = new HashSet<>();

        int digits = 1;
        int mod = 1;

        while(true){
            int dividend = mod * 10 + 1;
            mod = dividend % k;

            if (!set.add(mod)) return -1;
            digits++;
            if (mod == 0) return digits;
        }
    }
}