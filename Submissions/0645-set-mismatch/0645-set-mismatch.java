class Solution {
    public int[] findErrorNums(int[] nums) {
        int[] ans = new int[2];

        // Step 1: Find the duplicate by marking visited indices as negative
        for (int i = 0; i < nums.length; i++) {
            int val = Math.abs(nums[i]);
            
            if (nums[val - 1] < 0) {  
                ans[0] = val; // Already negative = duplicate found
            } else {
                nums[val - 1] *= -1; // Mark as visited
            }
        }

        // Step 2: The index that remains positive corresponds to the missing number
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0) {
                ans[1] = i + 1;
                break;
            }
        }
        return ans;
    }
}

// TC => O(n)
// SC => O(1)



// int n = nums.length;
//         long sum = (long) n*((n)+1)/2;   
//         int[] ans = new int[2];  

//         HashMap<Integer, Integer> ansMap = new HashMap<>();
//         for(int i : nums){
//             ansMap.put(i, ansMap.getOrDefault(i, 0) + 1);   // Key: element, Value: occurance
//         }

//         for(int key : ansMap.keySet()){
//             sum = sum - key;   
//             if (ansMap.get(key) == 2){
//                 ans[0] = key; 
//             }
//         }
//         ans[1] = (int)sum; 
//         return ans;

// TC => O(n)
// SC => O(n)