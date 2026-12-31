class Solution {
    static int[] dp;
    public int minCostClimbingStairs(int[] cost) {
        dp=new int[cost.length];
        Arrays.fill(dp,-1); // initially fill our dp array with 0;
        return Math.min(climb(0,cost),climb(1,cost)); // to check whether the cost is min if we start from idx 0 or idx 1...
    }
    public int climb(int i,int[] cost){
        if(i>=cost.length) return 0; // base case
        if(dp[i]!=-1) return dp[i]; // if array have something return or to store the previous calls in the dp 
        int onejump=cost[i]+climb(i+1,cost); // store if he take one jump
        int twojump=cost[i]+climb(i+2,cost); // if two jumps
        int ans=Math.min(onejump,twojump); // min from one jump and two jump ..
        dp[i]=ans; // store the call in the dp array 
        return ans;
    }
}