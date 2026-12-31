class Solution {
    static int[] dp;
    public int rob(int[] nums) {
        dp=new int[nums.length];
        Arrays.fill(dp,-1);
        return lootgya(0,nums);
    }
    public int lootgya(int i ,int[] nums){
        if(i>=nums.length) return 0;
        if(dp[i]!=-1) return dp[i];
        int pick=nums[i]+lootgya(i+2,nums);
        int skip=lootgya(i+1,nums);
        int ans=Math.max(skip,pick);
        dp[i]=ans;
        return ans;
    }
}