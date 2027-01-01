class Solution {
    public int findDuplicate(int[] nums) {
        int duplicate = 0, index = 0;

        for(int i = 0; i < nums.length; i++){
            index = Math.abs(nums[i]);

            if(nums[index] < 0){
                return index;
            }

            nums[index] = -nums[index];
        }

        for(int i = 0; i<nums.length; i++){
            if(nums[i] > 0){
                duplicate = i;
                break;
            }
        }
        return duplicate;
    }
}

// TC => O(n)
// SC => O(1)