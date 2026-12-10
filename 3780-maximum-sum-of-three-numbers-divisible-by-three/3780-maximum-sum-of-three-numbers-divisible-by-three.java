class Solution {
    public int maximumSum(int[] nums) {

        Arrays.sort(nums);
        
        Map<Integer , List<Integer>> map = new HashMap<>();

        for (int num : nums){
            List<Integer> mods = map.getOrDefault(num % 3 , new ArrayList<>());
            mods.add(num);
            map.put(num %3 , mods);
        }   

        System.out.println(map);

        int ans = 0;
        int [] max = new int[3];
        Arrays.fill(max , -1);

        for (int i = 0; i < 3; i++){

            List<Integer> mods = map.getOrDefault(i , new ArrayList<>());

            if (!mods.isEmpty()){

                int m1 = mods.get(mods.size() - 1);
                
                if (mods.size() >= 3){

                    int m2 = mods.get(mods.size() - 2);
                    int m3 = mods.get(mods.size() - 3);

                    ans = Math.max(ans , m1 + m2 + m3);
                }

                max[i] = m1;
            }
        }
        int oneMore = 0;
        for (int num : max){
            if (num == -1) return ans;
            oneMore += num;
        }
        return Math.max(ans , oneMore);
    }
}