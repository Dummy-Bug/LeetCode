class Solution {
    public List<String> wordSubsets(String[] words1, String[] words2) {
        
        List<String> ans = new ArrayList<>();

        int [] chars = new int [26];

        for (String word : words2){

            for (int i = 0; i < word.length(); i++){
                int index = word.charAt(i) - 'a' ;
                chars[index]++;
            }
        }

        for (String word : words1){

            int [] universalChars = new int[26];

            for (int i = 0; i < word.length(); i++){
                int index = word.charAt(i) - 'a';
                universalChars[index]++;
            }

            boolean isUniversal = true;

            for (int i = 0; i < 26; i++){

                if (chars[i] > universalChars[i]){
                    isUniversal = false;
                    break;
                }
            }
            if (isUniversal){
                ans.add(word);
            }
        }
        return ans;
    }
}