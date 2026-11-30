class Solution {
    public long maximumSubsequenceCount(String text, String pattern) {
        
        long p0 = 0;
        int p0Count = 1;


        for (int i = 0; i < text.length(); i++){

            char ch = text.charAt(i);
            
            if (ch == pattern.charAt(1)){
                p0 += p0Count;
            }

            if (ch == pattern.charAt(0)){
                p0Count++;
            }

        }

        long p1 = 0;
        int p1Count = 1;

        for (int i = text.length() - 1; i >= 0; i--){

            char ch = text.charAt(i);

            if (ch == pattern.charAt(0)){
                p1 += p1Count;
            }
            if (ch == pattern.charAt(1)){
                p1Count++;
            }
            
        }

        return Math.max(p0 , p1);
    }
}