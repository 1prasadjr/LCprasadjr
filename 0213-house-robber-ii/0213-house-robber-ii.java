class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1) return nums[0];
        if(n == 2) return Math.max(nums[0], nums[1]);

        int prev2 = 0, prev1 = nums[0], ans1 = 0;

        for(int i = 2; i < n; i++){
            int pick = nums[i-1] + prev2;
            int unpick = 0 + prev1;
            ans1 = Math.max(pick, unpick);
            prev2 = prev1;
            prev1 = ans1;
        }

        prev2 = 0;
        prev1 = nums[1];
        int ans2 = 0;
        for(int i = 3; i < n+1; i++){
            int pick = nums[i-1] + prev2;
            int unpick = 0 + prev1;
            ans2 = Math.max(pick, unpick);
            prev2 = prev1;
            prev1 = ans2;
        }

        int money = Math.max(ans1, ans2);
        return money;
    }
}

// TC => O(n)
// SC => O(1)