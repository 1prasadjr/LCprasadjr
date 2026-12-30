class Solution {
    public int rob(int[] nums) {
        int n = nums.length;

        if(n == 1) return nums[0];
        int prev2 = 0, prev1 = nums[0], ans = 0;

        for(int i = 2; i<n+1; i++){
            int pick = nums[i-1] + prev2;
            int unpick = 0 + prev1;
            ans = Math.max(pick, unpick);
            prev2 = prev1;
            prev1 = ans;
        }
        return ans;
    }
}


// Tabulation Approach
// TC => O(n)
// SC => O(1)



// Memoization Approach
    // public int rob(int[] nums) {
    //     int n =  nums.length;
    //     int[] dp = new int[n+1];
    //     Arrays.fill(dp, -1);
    //     return recursion(nums, n, dp);
    // }
    // public int recursion(int[] nums, int index, int[] dp){
    //     if(index==0){
    //         dp[index] = 0;
    //         return 0;
    //     }
    //     if(index==1){
    //         dp[index] = nums[index-1];
    //     }
    //     if(dp[index] != -1) return dp[index];

    //     int pick = nums[index-1] + recursion(nums, index-2, dp);
    //     int unpick = 0 + recursion(nums, index-1, dp);
    //     dp[index] = Math.max(pick, unpick);
    //     return dp[index];
    // }


// TC => O(n)
// SC => O(n)
