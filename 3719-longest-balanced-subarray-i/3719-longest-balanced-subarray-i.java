class Solution {
    public int longestBalanced(int[] nums) {
        int lengthmax = 0;
        for(int i=0;i<nums.length;i++){
            int even_count = 0;
            int odd_count = 0;
            boolean[] seen = new boolean[100001];
            for(int j=i;j<nums.length;j++){
                int num = nums[j];
                if(!seen[num]){
                    seen[num] = true; 
                    if(num%2 == 0){
                        even_count++;
                    }else{
                        odd_count++;
                    }
                }
                if(even_count == odd_count){
                lengthmax = Math.max(lengthmax,j-i+1);
                }
            }
        
        }
    return lengthmax;
    }
}