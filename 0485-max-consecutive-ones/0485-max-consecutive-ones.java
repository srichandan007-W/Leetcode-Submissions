class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int current = 0;
        int max_run = 0;
        for(int i=0;i<nums.length;i++){
            if(nums[i] == 1){
                current++;
                max_run = Math.max(max_run,current);
            }else{
                current = 0;
            }
        }
    return max_run;
    }
}