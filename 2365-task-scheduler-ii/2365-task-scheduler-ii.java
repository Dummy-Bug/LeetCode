class Solution {
    public long taskSchedulerII(int[] tasks, int space) {
        

        Map<Integer , Long> map = new HashMap<>();

        long current = 0;

        for (int task = 0; task < tasks.length; task++){

            current++;
            int type = tasks[task];

            if (!map.containsKey(type)){
                map.put(type , current);
                continue;
            }

            long previous = map.get(type);
            
            if (previous + space < current){
                map.put(type , current);
            }
            else {
                current = previous + space + 1;
                map.put(type , current);
            }
        }

        return current;
    }

}