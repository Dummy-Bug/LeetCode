class Solution {
    public int[] restoreArray(int[][] adjacentPairs) {

        Map<Integer , List<Integer>> map = new HashMap<>();
        int n = adjacentPairs.length + 1;      // elements = pairs + 1

        for (int i = 0; i < n - 1; i++){       // still loops over the pairs

            int [] pair = adjacentPairs[i];

            List<Integer> l1 = map.getOrDefault(pair[0] , new ArrayList<>());
            List<Integer> l2 = map.getOrDefault(pair[1] , new ArrayList<>());

            l1.add(pair[1]);
            l2.add(pair[0]);

            map.put(pair[0] , l1);
            map.put(pair[1] , l2);
        }

        int element = -1;

        for (Map.Entry<Integer , List<Integer>> entry : map.entrySet()){

            if (entry.getValue().size() == 1){
                element = entry.getKey();
                break;
            }
        }

        int [] ans = new int[n];

        Set<Integer> set = new HashSet<>();
        set.add(element);

        int i = 0;
        while(i < n){

            List<Integer> pairList = map.get(element);

            ans[i] = element;
            i++;

            if (!set.contains(pairList.get(0))){
                element = pairList.get(0);
            }
            else {
                if (pairList.size() == 2){
                   element = pairList.get(1);
                }
            }
            set.add(element);
        }
        return ans;
    }
}