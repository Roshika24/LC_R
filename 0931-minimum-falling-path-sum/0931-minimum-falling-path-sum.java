class Solution {
    public int minFallingPathSum(int[][] grid) {
        int n=grid.length;
        int [][] dp=new int[n][n];
        int ans=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            dp[0][i]=grid[0][i];
            ans=Math.min(dp[0][i],ans);
        }
        if(n==1)return ans;
        for(int i=1;i<n;i++){
            ans=Integer.MAX_VALUE;
            for(int j=0;j<n;j++){
               int one=Integer.MAX_VALUE;
              
               int three=one;
               if(j-1>=0)one=dp[i-1][j-1];
               if(j+1<n)three=dp[i-1][j+1];
               int two=dp[i-1][j];
               dp[i][j]=grid[i][j]+Math.min(one,Math.min(two,three));
               ans=Math.min(ans,dp[i][j]);
            }
        }
        return ans;
    }
}