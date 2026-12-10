class Solution {

    class Creator {

        String clipId;
        int maxViews;
        long totalViews;

        Creator(String id , int maxViews , long totalViews){
            this.clipId = id;
            this.maxViews = maxViews;
            this.totalViews = totalViews;
        }
    }

    public List<List<String>> mostPopularCreator(String[] creators, String[] ids, int[] views) {
        
        Map<String , Creator> map = new HashMap<>();

        int n = creators.length;

        long maximumViews = 0L;

        for (int i = 0; i < n ; i++){

            if (!map.containsKey(creators[i])){

                Creator c = new Creator(ids[i] ,  views[i] , views[i]);
                map.put(creators[i] , c);
                maximumViews = Math.max(views[i] , maximumViews);
                continue;

            }

            Creator c = map.get(creators[i]);

            String minId = c.clipId;
            int maxViews = c.maxViews;
            long totalViews = c.totalViews;

            if (maxViews == views[i]){

                String s2 = ids[i];
                
                minId = minId.compareTo(s2) <= 0 ? minId : s2;

            }
            else if (views[i] > maxViews){
                maxViews = views[i];
                minId = ids[i];
            }

            totalViews += views[i];

            map.put(creators[i] , new Creator(minId , maxViews , totalViews));
            maximumViews = Math.max(totalViews , maximumViews);

        }

        List<List<String>> ans = new ArrayList<>();


        for (Map.Entry<String,Creator> entry : map.entrySet()){

            
            Creator creator = entry.getValue();
            
            if (creator.totalViews == maximumViews){

                String name = entry.getKey();

                ans.add( new ArrayList<>(List.of(name ,creator.clipId)) );
            }
        }
        return ans;
    }
}