class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        
        int countX = 0 ;
        int countY = 0;
        int countZ = 0;

        for (int [] triplet : triplets){

            if (triplet[0] <= target[0] && triplet[1] <= target[1] && triplet[2] <= target[2]) {
                if (triplet[0] == target[0]) countX++;
                if (triplet[1] == target[1]) countY++;
                if (triplet[2] == target[2]) countZ++;
            }
        }

        return (countX != 0 && countY != 0 && countZ != 0);
    }
}