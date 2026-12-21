class Solution {
    public List<List<Integer>> reconstructMatrix(int upper, int lower, int[] colsum) {
        
        int n = colsum.length;
        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < 2; i++){

            List<Integer> list = new ArrayList<>();

            for (int j = 0; j < n; j++){
                list.add(0);
            }
            ans.add(list);
        }

        for (int col = 0; col < n; col++){

            if (colsum[col] == 2){

                List<Integer> upperRow = ans.get(0);
                List<Integer> lowerRow = ans.get(1);

                upperRow.set(col , 1);
                lowerRow.set(col , 1);

                upper--;
                lower--;
            }
        }

        if (upper < 0 || lower < 0) return new ArrayList<>();

        for (int col = 0; col < n; col++){

            if (colsum[col] == 0 || colsum[col] == 2) continue;

            if (upper != 0){
                upper--;
                List<Integer> upperRow = ans.get(0);
                upperRow.set(col , 1);
            }
            else if (lower != 0){
                lower--;
                List<Integer> lowerRow = ans.get(1);
                lowerRow.set(col , 1);
            }
            else return new ArrayList<>();
        }
        if (lower != 0 || upper != 0) return new ArrayList<>();
        return ans;
    }
}