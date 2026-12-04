class Solution {
    public long calculateScore(String s) {

        long count = 0;
        
        Map<Integer,Deque<Integer>> map = new HashMap<>();

        for (int i = 0; i < s.length(); i++){
            
            char ch = s.charAt(i);

            int index = ch - 'a';
            int mirrorIndex = 'z' - ch;

            if (!map.containsKey(mirrorIndex)){

                Deque<Integer> stack = map.getOrDefault(index  , new ArrayDeque<>());
                stack.push(i);
                map.put(index, stack);
                continue;
            }
            
            Deque<Integer> stack = map.get(mirrorIndex);
            
            int top = stack.pop();

            count += i - top;
            if (stack.isEmpty()){
                map.remove(mirrorIndex);
            }else{
                map.put(mirrorIndex , stack);
            }
        }
        return count;
    }
}