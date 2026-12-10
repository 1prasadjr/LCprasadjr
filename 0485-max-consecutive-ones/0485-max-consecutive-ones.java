class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int counter = 0, count1 = 0, fcount = 0;

        for(int i = 0; i < nums.length; i++) {
            if (nums[i] ==  1) {
                counter++; 
                count1 = counter ;
                if(count1 > fcount) {
                    fcount = count1;  
                }
            } else {
                count1 = 0;
                counter = 0;  
            }
        }
        return fcount;
    }
}