class Solution {
    public int maxNumberOfFamilies(int n, int[][] reservedSeats) {
        
        Arrays.sort(reservedSeats , (a , b) -> a[0] - b[0]);

        int size = reservedSeats.length;
        int current = 0;
        int ans = 0;

        Set<Integer> rowSet = new LinkedHashSet<>();

        for (int [] arrangement : reservedSeats){
            rowSet.add(arrangement[0]);
        }

        for (int row : rowSet){

            Set<Integer> set = new HashSet<>();

            while(current < size){

                if (reservedSeats[current][0] != row){
                    break;
                }

                int seat = reservedSeats[current][1] ;

                if (seat == 2 || seat == 3){
                    set.add(2345);
                }
                else if (seat == 4 || seat == 5){
                    set.add(2345);
                    set.add(4567);
                }
                else if (seat == 6 || seat == 7){
                    set.add(4567);
                    set.add(6789);
                }
                else if (seat == 8 || seat == 9){
                    set.add(6789);
                }
                current++;
            }

            if (set.size() == 0){
                ans = ans + 2;
            }
            else if (set.size() == 1){
                ans = ans + 1;
            }
            else ans = ans + 3 - set.size();
        }
        
        return ans + (n - rowSet.size())*2;
    }
}