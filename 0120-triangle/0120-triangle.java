class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n=triangle.size();
       
        int [] prev=new int[n];
       // Arrays.fill(prev,Integer.MAX_VALUE);
        prev[0]=triangle.get(0).get(0);
        for(int i=1;i<n;i++){
             int [] curr=new int[n];
            for(int j=0;j<triangle.get(i).size();j++){
                int one=Integer.MAX_VALUE;
                int two=Integer.MAX_VALUE;
                if((j-1)>=0)one=triangle.get(i).get(j)+prev[j-1];
                if(j<triangle.get(i-1).size())two=triangle.get(i).get(j)+prev[j];
                curr[j]=Math.min(one,two);
            }
            prev=curr;
        }
        int ans=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
          //if(prev[i]!=Integer.MAX_VALUE)
          ans=Math.min(ans, prev[i]);
        }
        return ans;
    }
}