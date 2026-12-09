class Solution {
    public int minCost(int[] nums1, int[] nums2) {
        
        Map<Integer,Integer> map1 = new HashMap<>();
        Map<Integer,Integer> map2 = new HashMap<>();

        int n = nums1.length;

        for (int i = 0; i < n; i++){

            map1.put(nums1[i] , map1.getOrDefault(nums1[i] , 0) + 1);
            map2.put(nums2[i] , map2.getOrDefault(nums2[i] , 0) + 1);

        }
        int count1 = 0;

        System.out.println(map1 + "\t" + map2);

        for (Map.Entry<Integer,Integer> entry : map1.entrySet()){

            int key = entry.getKey();
            int c1 = entry.getValue();

            int c2 = map2.getOrDefault(key , 0);

            if (((c1+c2)&1)== 1) return -1;

            if (c1 >= c2){
                count1 += Math.abs(c1 - c2)/2;
            }
            
            
        }


        int count2 = 0;

        for (Map.Entry<Integer,Integer> entry : map2.entrySet()){

            int key = entry.getKey();
            int c2 = entry.getValue();

            int c1 = map1.getOrDefault(key , 0);

            if (((c1+c2)&1)== 1) return -1;

            if (c2 > c1){
                count2 += Math.abs(c2 - c1)/2;
            }
        }

        System.out.println(count1 + "\t" + count2);

        if (count2 >= count1){
            return count1 + (count2 - count1);
        }
        return count1;
    }
}