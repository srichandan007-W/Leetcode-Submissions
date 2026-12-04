class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        if((long)m*k > bloomDay.length) return -1;
        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;
        for(int s:bloomDay){
            low = Math.min(s,low);
            high = Math.max(s,high);
        }
        int ans = -1;
        while(low <= high){
            int mid = low+(high - low)/2;
            boolean val = cansum(bloomDay,  m, k, mid);
            if(val){
                ans = mid;
                high = mid-1;
            }else{
                low = mid+1;
            }
        }
        return ans;
    }
    public boolean cansum(int[] bloomDay, int m,int k,int d){
        int a = 0;
        int b = 0;
        for(int c:bloomDay){
            if(c<=d){
                b++;
                if(b == k){
                    a++;
                    b=0;
                }
            }else{
                b=0;
            }
        }
        return a>=m;
    }
}