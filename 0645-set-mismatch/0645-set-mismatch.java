class Solution {
    public int[] findErrorNums(int[] nums) {
        int n = nums.length;
        int[] arr = new int[n+1];
        int dup = -1;
        int missing = -1;
        for(int x: nums){
            arr[x]++;
        }
        for(int i=1;i<=n;i++){
            if(arr[i] == 2){
                dup = i;
            }else if (arr[i] == 0){
                missing = i;
            }
        }
        return new int[]{dup,missing};
    }
}