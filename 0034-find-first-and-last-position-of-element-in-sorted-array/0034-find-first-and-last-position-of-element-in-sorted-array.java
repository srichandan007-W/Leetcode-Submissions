class Solution {
    public int[] searchRange(int[] nums, int target) {
        int[] not_found = {-1,-1};
        int[] this_ = new int[2];
        int lower = 0;
        int high = nums.length-1;
        int s = 0;
        while(lower<= high){
            int mid = lower + (high-lower)/2;
            if(nums[mid] == target){
                s++;
                this_[0] = mid;
                high = mid-1;
            }else if(nums[mid]< target){
                lower = mid+1;
            }else{
                high = mid-1;
            }
        
        }
        if(s ==0){
            return not_found;
        }
        lower = 0;
        high = nums.length-1;
        while(lower<= high){
            int mid = lower + (high-lower)/2;
            if(nums[mid] == target){
                s++;
                this_[1] = mid;
                lower = mid +1;
            }else if(nums[mid]> target){
                high = mid-1;
            }else{
                lower = mid+1;
            }
        
        }
        return this_;
    }
}