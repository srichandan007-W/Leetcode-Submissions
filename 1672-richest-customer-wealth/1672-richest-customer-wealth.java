class Solution {
    public int maximumWealth(int[][] accounts) {
        int sum=0;
        int maxx = sum;
        for(int i=0;i<accounts.length;i++){
            for(int j=0;j<accounts[i].length;j++){
                sum+=accounts[i][j];
            }
            if(sum> maxx){
                maxx = Math.max(maxx,sum); 
            }
            sum =0;
        }
    return maxx;
    }
}