class Solution {
    public boolean areSentencesSimilar(String sentence1, String sentence2) {
        
        if (sentence1.equals(sentence2)) return true;

        String s1 = sentence1.length() > sentence2.length() ?  sentence1 : sentence2;
        String s2 = sentence1.equals(s1) ? sentence2 : sentence1;

        Set<String> set = new HashSet<>();

        String [] s1Arr = s1.split(" ");
        for (String word : s1Arr){
            set.add(word);
        }

        String [] s2Arr = s2.split(" ");
        for (String word : s2Arr){
            if (!set.contains(word)) return false;
        }

        int i = 0;
        while ( i < s2Arr.length){

            if (s1Arr[i].equals(s2Arr[i])){
                i++;
                continue;
            }

            int j = i + 1;
            while( j < s1Arr.length ){
                
                if (s1Arr[j].equals(s2Arr[i])){
                   
                    break;
                }
                j++;
            }
            if (j == s1Arr.length) return false;

            while ( j < s1Arr.length){
                if (Arrays.equals(s1Arr, j, s1Arr.length, s2Arr, i, s2Arr.length)) return true;
                j++;
            }
            return false;

        }
        return true;
    }
}