class Solution {
    public String getHappyString(int n, int k) {
        
        return helper(n , k - 1);
    }

    private String helper(int n , int k){

        if (n == 1){
            if (k == 0) return "a";
            else if (k == 1) return "b";
            else if (k == 2) return "c";
            else return "";
        }

        String parent = helper(n - 1, k/2);
        if (parent.isEmpty()) return "";
        char prevChar = parent.charAt(parent.length()-1);

        if (prevChar == 'a'){
            if ((k&1) == 1){
                return parent + "c";
            }
            else return parent + "b";
        }
        else if (prevChar == 'b'){
            if ((k&1) == 1){
                return parent + "c";
            }
            else return parent + "a";
        }
        else {
            if ((k&1) == 1){
                return parent + "b";
            }
            else return parent + "a";
        }
    }
}