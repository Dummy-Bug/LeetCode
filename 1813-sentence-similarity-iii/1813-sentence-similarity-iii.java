class Solution {
    public boolean areSentencesSimilar(String sentence1, String sentence2) {

        String[] words1 = sentence1.split(" ");
        String[] words2 = sentence2.split(" ");

        if (words1.length > words2.length) {
            return areSentencesSimilar(sentence2, sentence1);
        }

        int i = 0;
        int n1 = words1.length;
        int n2 = words2.length;

        while (i < n1 && words1[i].equals(words2[i])) {
            i++;
        }

        int j = 0; 
        while (j < n1 - i && words1[n1 - 1 - j].equals(words2[n2 - 1 - j])) {
            j++;
        }
        
        return i + j == n1;
    }
}
