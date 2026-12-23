class Solution {

    Map<Integer, Map<Integer, Integer>> map = new HashMap<>();
    boolean[] unhappy;

    private int getPosition(int x , int y){

        Map<Integer , Integer> prefMap = map.getOrDefault(x , new HashMap<>());
        return prefMap.getOrDefault(y , Integer.MAX_VALUE);
    }

    private boolean isUnhappy(int x, int y , int u, int v) {

        int xu = getPosition(x, u);
        int xy = getPosition(x , y);

        int uv = getPosition(u, v);
        int ux = getPosition(u, x);

        if ((xu < xy) && (ux < uv)) {
            return true;
        }
        return false;
    }

    private void checkAllPairs(int x , int y , int i , int [][] pairs){

        int pl = pairs.length;

        for (int j = i + 1; j < pl; j++){

            int u = pairs[j][0];
            int v = pairs[j][1];

            if (isUnhappy(x , y, u , v) ){
                unhappy[x] = true;
                unhappy[u] = true;
            }
            if (isUnhappy(x , y, v , u) ){
                unhappy[x] = true;
                unhappy[v] = true;
            }
            if ( isUnhappy(y , x, u , v) ){
                unhappy[y] = true;
                unhappy[u] = true;
            }
            if ( isUnhappy(y , x , v , u) ){
                unhappy[y] = true;
                unhappy[v] = true;
            }
        }
    }

    public int unhappyFriends(int n, int[][] preferences, int[][] pairs) {

        int ans = 0;
        unhappy = new boolean[n];

        for (int i = 0; i < n; i++) {

            Map<Integer, Integer> prefMap = new HashMap<>();

            int m = preferences[i].length;

            for (int j = 0; j < m; j++) {
                prefMap.put(preferences[i][j], j);
            }
            map.put(i, prefMap);
        }

        int pl = pairs.length;
        for (int i = 0; i < pl; i++) {

            int x = pairs[i][0];
            int y = pairs[i][1];

            checkAllPairs(x , y, i , pairs);
        }

        for (int i = 0; i < n; i++) {
            if (unhappy[i]) {
                ans++;
            }
        }

        return ans;

    }
}