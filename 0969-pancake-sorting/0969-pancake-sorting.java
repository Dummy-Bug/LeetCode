class Solution {

    private int getMaxIndex(int [] arr , int i , int end){

        int maxIndex = i;
        int maxElement = arr[i];

        for (int index = i ; index <= end; index++){
            if (arr[index] > maxElement){
                maxElement = arr[index];
                maxIndex = index;
            }
        }
        System.out.println(maxElement +"\t"+ maxIndex);
        return maxIndex;
    }

    private void reverse(int [] arr , int start , int end){

        while(start < end){

            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
        
    }

    private boolean isSorted(int [] arr, int end){

        for (int i = 1; i <= end; i++){
            if (arr[i] < arr[i - 1]){
                return false;
            }
        }
        return true;
    }

    public List<Integer> pancakeSort(int[] arr) {
        
        int start = 0;
        int end = arr.length - 1;

        List<Integer> ans = new ArrayList<>();

        while(true){

            int maxIndex = getMaxIndex(arr, start , end);
            
            reverse(arr ,0,maxIndex);
            ans.add(maxIndex + 1);
            
            reverse(arr, 0, end);
            ans.add(end + 1);
            if (isSorted(arr,end)){
                return ans;
            }
            end = end - 1;
        }
    }
}