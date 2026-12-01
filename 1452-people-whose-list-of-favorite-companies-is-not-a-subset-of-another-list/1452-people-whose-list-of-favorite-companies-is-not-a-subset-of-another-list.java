class Solution {

    public class Pair {
        int index;
        List<String> companies;

        Pair(int index, List<String> companies){
            this.index = index;
            this.companies = companies;
        }
    }

    private boolean isSubset(List<String> candidate , List<List<String>> allFavorites){

        for (List<String> companies : allFavorites){

            int count = 0;
            Set<String> set = new HashSet<>(companies);

            for (String company : candidate){
                if (!set.contains(company)){
                    break;
                }
                else count++;
            }
            if (count == candidate.size()) return true;
        }
        return false;
    }

    public List<Integer> peopleIndexes(List<List<String>> favoriteCompanies) {
        
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> {

            return b.companies.size() - a.companies.size();
        });

        for (int i = 0; i < favoriteCompanies.size(); i++){
            List<String> companies = favoriteCompanies.get(i);
            pq.offer(new Pair(i , companies));
        }

        Set<Integer> set = new HashSet<>();
        List<List<String>> traversed = new ArrayList<>(); 

        while(!pq.isEmpty()){
            Pair pair = pq.poll();
            if (isSubset(pair.companies , traversed)){
                set.add(pair.index);
            }
            traversed.add(pair.companies);
        }

        List<Integer> ans = new ArrayList<>();
        
        for (int i = 0; i < favoriteCompanies.size(); i++){
             if (!set.contains(i)){
                ans.add(i);
            }
        }
        return ans;
    }
}