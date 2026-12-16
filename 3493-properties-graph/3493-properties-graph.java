class Solution {

    int [] parent;

    private int findParent(int x){

        if (parent[x] != x){
            return parent[x] = findParent(parent[x]);
        }
        return x;
    }

    private void setParent(int x , int y){
        
        int px = findParent(x);
        int py = findParent(y);

        if (px < py){
            parent[py] = px;
        }
        else parent[px] = py;
    }

    private boolean intersect(Set<Integer> prop1 , Set<Integer> prop2 , int k ){

        for (int i : prop1){
            if (prop2.contains(i)){
                k--;
            }
        }

        return k <= 0 ;
    }

    public int numberOfComponents(int[][] properties, int k) {

        List<Set<Integer>> props = new ArrayList<>();
        
        int n = properties.length;

        parent = new int[n];

        for (int i = 0; i < n; i++) {
            
            Set<Integer> set = new HashSet<>();

            for (int num : properties[i]){
                set.add(num);
            }

            props.add(set);
            parent[i] = i;

        }

        for (int i = 0; i < n; i++){

            Set<Integer> prop1 = props.get(i);

            for (int j = i + 1; j < n; j++){
                
                Set<Integer> prop2 = props.get(j);

                if (intersect(prop1 , prop2 , k)){
                    setParent(i , j);
                }
            
            }

        }

        int ans = 0;

        for (int i = 0; i < n; i++){
            if (parent[i] == i) ans++;
        }
        return ans;
    }
}