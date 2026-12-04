class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for(int i : nums)sum+=i;

        if(sum%2 != 0)return false;
        int ta = sum/2;
        int n = nums.length;
        Boolean[][] dp = new Boolean[n+1][ta+1];

        return solve(nums,n,dp,ta);
    }

    private boolean solve(int[] nums, int i, Boolean[][] dp, int ta){
        if(ta == 0)return true;
        if(i == 0)return false;

        if(dp[i][ta]!=null)return dp[i][ta];

        if(nums[i-1]<=ta){
            dp[i][ta] = solve(nums, i-1, dp, ta-nums[i-1]) || solve(nums, i-1, dp, ta);
            return dp[i][ta];
        }
        else return dp[i][ta]=solve(nums, i-1, dp, ta);
    }
}