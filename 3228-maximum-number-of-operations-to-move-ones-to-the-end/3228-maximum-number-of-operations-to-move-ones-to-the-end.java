class Solution {
    public int maxOperations(String s) {
        
        int count = 0;
        int ans = 0;

        for (int i = 0; i < s.length(); i++){

            char ch = s.charAt(i);

            if ((ch == '1' && (i - 1) >= 0 && s.charAt(i - 1) == '0') || (i == s.length() - 1 && s.charAt(i) == '0')){
                ans += count;
            }

            if (ch == '1'){
                count++;
            }
            
        }
        return ans;
    }
}