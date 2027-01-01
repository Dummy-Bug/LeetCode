class Solution {

    StringBuilder ans = new StringBuilder();

    public String smallestNumber(String pattern) {
        
        
        int n = pattern.length();

        for (int i = n + 1; i >= 1; i--){
            this.ans.append(i);
        }

        for (int i = 1; i <= n + 1; i++){
            
            StringBuilder sb = new StringBuilder();
            sb.append(i);

            HashSet<Integer> set = new HashSet<>();
            set.add(i);

            helper(pattern, 0 , i, sb , set);
        }
        return ans.toString();
    }

    private void helper(String pattern , int index , int prev , StringBuilder sb , HashSet<Integer> set){

        int n = pattern.length();

        if (index == n){

            if (sb.length() != n + 1) return ;

            if (sb.compareTo(ans) < 0){
                this.ans = new StringBuilder(sb);
            }
            return ;
        }

        if (pattern.charAt(index) == 'I'){
            
            for (int i = prev + 1; i <= n + 1; i++){

                if (set.add(i)){
                    sb.append(i);
                    helper(pattern , index + 1 , i , sb , set);
                    set.remove(i);
                    sb.deleteCharAt(sb.length() - 1);
                }
            }
        }
        else {

            for (int i = prev - 1; i >= 1; i--){

                if (set.add(i)){
                    sb.append(i);
                    helper(pattern , index + 1, i , sb , set);
                    set.remove(i);
                    sb.deleteCharAt(sb.length() - 1);
                }
            }
        }
    }







}