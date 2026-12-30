class Solution {
    public int subarraySum(int[] nums, int k) {
        int count = 0, n = nums.length;
        long sum = 0;
        
        // Key: prefix sum, Value: how many times this sum has occurred
        HashMap<Long, Integer> submap = new HashMap<>();  
        
        submap.put(0L, 1);

        for(int i : nums){
            sum += i;
            
            // Checking if (sum - k) appeared earlier in hashmap
            long check = sum - k;
            if(submap.containsKey(check)) count += submap.get(check);
            
            // Recording the frequency of the current prefix sum
            submap.put(sum, submap.getOrDefault(sum, 0) + 1);

        }
        return count;
    }
}

// TC => O(n)
// SC => O(n)

