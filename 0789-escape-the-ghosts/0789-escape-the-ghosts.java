class Solution {
    public boolean escapeGhosts(int[][] ghosts, int[] target) {
        
        int humanSteps = Math.abs(target[0]) + Math.abs(target[1]);

        for (int [] ghost : ghosts){

            int ghostSteps = Math.abs(target[0] - ghost[0]) + Math.abs(target[1] - ghost[1]);
            if (ghostSteps <= humanSteps) return false;
        }
        return true;
    }
}