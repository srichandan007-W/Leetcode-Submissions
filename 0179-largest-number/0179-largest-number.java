class Solution {
    public String largestNumber(int[] nums) {
        String[] str = new String[nums.length];
        for(int i=0;i<nums.length;i++){
            str[i] = String.valueOf(nums[i]);
        }

        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                String s1 = str[i] + str[j];
                String s2 = str[j] + str[i];
                if(s2.compareTo(s1)>0){
                    String temp = str[i];
                    str[i] = str[j];
                    str[j] = temp;
                }
            }
        }
        if(str[0].equals("0")){
            return "0";
        }
        String result = "";
        for(String s:str){
            result+=s;
        }
    return result;
    }
}