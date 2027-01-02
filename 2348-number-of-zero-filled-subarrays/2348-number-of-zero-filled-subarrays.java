class Solution {
    public long zeroFilledSubarray(int[] nums) {
        long total = 0;
        long streak = 0;
        for(int n : nums){
            if(n == 0){
                streak++;
                total += streak;
            }
            else{
                streak = 0;
            }
        }

        return total;
    }
}