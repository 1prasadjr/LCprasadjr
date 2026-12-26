class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        int ind = -1;
        for(int i = n-2; i >= 0; i--){
            if(nums[i] < nums[i+1]){
                ind = i;
                break;
            }
        }
        if(ind == -1){
            reverse(nums, 0, n-1);
            return;
        }
        for(int j = n-1; j>=ind; j--){
            if(nums[j] > nums[ind]){
                int temp = nums[ind];
                nums[ind] = nums[j];
                nums[j] = temp;
                break;
            }
        }
        reverse(nums, ind+1, n-1);

    }

    public int[] reverse(int[] nums, int low, int high){
        while(low<high){
            int temp = nums[low];
            nums[low] = nums[high];
            nums[high] = temp;
            low++;
            high--;
        }
        return nums;
    }
}

// Time Complexity => O(n)
// Space Complexity => O(1)