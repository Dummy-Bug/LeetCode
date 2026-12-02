class Solution {
    public List<List<String>> suggestedProducts(String[] products, String searchWord) {
        
        Arrays.sort(products);

        List<List<String>> ans = new ArrayList<>();

        for (int i = 0; i < searchWord.length(); i++){
            
            List<String> level = new ArrayList<>();
            
            String search = searchWord.substring(0,i + 1);
            System.out.println(search);

            for (String product : products){
                
                if (product.length() >= search.length()){
                    
                    String prd = product.substring(0,i + 1);
                    
                    if (prd.equals(search)){
                        level.add(product);
                    }
                    if (level.size() == 3) break;
                }
            }
            ans.add(level);
        }
        return ans;
    }
}