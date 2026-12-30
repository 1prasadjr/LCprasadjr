class Solution {
    public int minCostClimbingStairs(int[] cost) {
        // bottom up (tabulation) approach
        int n = cost.length;
        int prev2 = 0, prev1 = 0, sum = 0;

        for(int i=2; i<=n; i++){

            int onestep = cost[i-1] + prev1;
            int twostep = cost[i-2] + prev2;

            sum = Math.min(onestep,twostep);
            prev2 = prev1;
            prev1 = sum;
        }
        return sum;
    }
}

// TC => O(n)
// SC => O(1)


// Top down (Memoization) Approach
// public int minCostClimbingStairs(int[] cost) {
//         int n = cost.length;
//         int[] dp = new int[n+1];
//         Arrays.fill(dp, -1);
//         return recursion(n, cost, dp);
//     }
//     public int recursion(int n, int[] cost, int[] dp){
//         if(n == 0 || n == 1){
//             dp[0] = 0;
//             return 0;
//         }
//         if(dp[n] != -1) return dp[n];
//         int onestep = cost[n-1] + recursion(n-1, cost, dp);
//         int twostep = cost[n-2] + recursion(n-2, cost, dp);
//         dp[n] = Math.min(onestep, twostep);
//         return dp[n];

// TC => O(n)
// SC => O(n)