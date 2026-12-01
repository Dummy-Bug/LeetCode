class Solution {
    public int minAllOneMultiple(int k) {
        
        Set<Integer> set = new HashSet<>();

        int digits = 1;
        int remainder = 1;

        while (true){
            int dividend = remainder * 10 + 1;
            digits++;
            remainder = dividend % k;
            if (set.contains(remainder)) return -1;
            set.add(remainder);
            if(remainder == 0) return digits;

        }
    }
}