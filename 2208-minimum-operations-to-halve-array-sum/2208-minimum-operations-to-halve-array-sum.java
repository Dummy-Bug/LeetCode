class Solution {
    public int halveArray(int[] nums) {

        PriorityQueue<Double> pq = new PriorityQueue<>((a,b) -> Double.compare(b,a));
        double sum = 0;

        for (int num : nums){
            sum += num;
            pq.offer((double)num);
        }

        double halfSum = sum / 2;

        int count = 0;
        while (sum > halfSum){
            
            double num = pq.poll();
            
            sum = sum - (double)num / 2;

            pq.offer((double)num / 2);

            count++;
        }
        return count;

    }
}