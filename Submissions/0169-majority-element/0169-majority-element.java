// Moore's Voting Algorithm (Optimal)
class Solution {
    public int majorityElement(int[] nums) {
       int element = 0;
        int count = 0;
        for (int i = 0; i < nums.length; i++) {   
            if (count == 0) {
                element = nums[i];
            }
            if (nums[i] == element) {
                count++;
            } else {
                count--;
            }
        }
        return element;
    }
}

// Time Complexity => O(n)
// Space Complexity => o(1)


// Hashmap Better approach
// HashMap<Integer, Integer> digits = new HashMap<>();
//         for(int num : nums){
//             if (digits.containsKey(num)) {              
//                 digits.put(num, digits.get(num) + 1);   
//             } else {
//                 digits.put(num, 1);
//             }
//         }
//         for(int key : digits.keySet()) {
//             if(digits.get(key) > (nums.length/2)){
//                 return (key);
//             }
//         }
//         return -1;


// Hashset Bruteforce approach
// HashSet<Integer> digits = new HashSet<>();
//         for(int num : nums) digits.add(num);
//         for(int digit : digits){
//             int count = 0;
//             for(int num : nums){
//                 if(digit == num){
//                     count++;
//                 }
//             }
//             if(count > (nums.length/2)){
//                 return digit;
//             }
//         }
//         return -1;
