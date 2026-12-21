class Solution {
    public int[] findOriginalArray(int[] changed) {


        
        Map<Integer , Deque<Integer>> map = new HashMap<>();

        int n = changed.length;

        if (n %2 != 0) return new int[0];

        Arrays.sort(changed);

        for (int i = 0; i < n; i++){

            Deque<Integer> stack = map.getOrDefault(changed[i] , new ArrayDeque<>());
            stack.push(i);
            map.put(changed[i] , stack);
        }

        Set<Integer> marked = new HashSet<>();

        int [] ans = new int[n/2];
        int k = 0;

        for (int i = 0; i < n; i++){

            if (marked.contains(i)) continue;

            Deque<Integer> stack = map.getOrDefault(2 * changed[i] , new ArrayDeque<>());

            if (stack.isEmpty()) return new int[0];

            int poppedIndex = stack.pop();

            map.put(2 * changed[i] , stack);
            ans[k] = changed[i];
            k++;
            marked.add(poppedIndex);
        }

        return ans;

    }
}