class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int ans[] = new int[n+n];
        int j = n;

        for(int i = 0; i<n; i++){
            ans[i]=nums[i];
            ans[j+i]=nums[i];
        }

        return ans;
    }
}