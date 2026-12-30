class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int[] ans = new int[maxE(nums)+1]; 
        
        // Count sort
        for(int i = 0; i < nums.length; i++){
            ans[nums[i]] += 1;  
        }
        for(int i = 1; i<ans.length; i++){
            ans[i] += ans[i-1];
        }

        for(int i = 0; i < nums.length; i++){
            nums[i] = (nums[i] == 0) ? 0 : ans[nums[i]-1];
        }
        return nums;
    }
    public int maxE(int[] arr){
        int max = 0, n = arr.length;
        for(int i = 0; i<n; i++){
            if(max < arr[i]){
                max = arr[i];
            }
        }
        return max;  
    }
}

// TC => O(n + k)  k = max element
// SC => O(k)