class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        boolean[] seen = new boolean[nums.length+1];
        for(int x:nums){
            seen[x] = true;
        }
        List<Integer> result = new ArrayList<>();
        for(int i=1;i<seen.length;i++){
            if(!seen[i]){
                result.add(i);
            }
        }
        return result;
    }
}