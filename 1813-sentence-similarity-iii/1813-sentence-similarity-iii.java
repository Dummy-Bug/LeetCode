class Solution {
    public boolean areSentencesSimilar(String sentence1, String sentence2) {
        
        if (sentence1.length() > sentence2.length()){
            return areSentencesSimilar(sentence2,sentence1);
        }



        String [] s1 = sentence1.split(" ");
        String [] s2 = sentence2.split(" ");

        int n = s1.length;
        int i = 0;

        while (i < n){

            if (!s1[i].equals(s2[i])){
                break;
            }
            i++;
        }
        if (i == n) return true;

        int j = n - 1;
        int k = s2.length - 1;

        while (j >= 0){
            
            if (!s1[j].equals(s2[k])){
                break;
            }
            j--;
            k--;
        }

        if (i > j) return true;
        return false;
    }
}