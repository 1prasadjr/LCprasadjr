import java.util.*;

class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> digits = new HashMap<>();
        for(int num : nums){
            if (digits.containsKey(num)) {               // [2,2,1,1,1,2,2]
                digits.put(num, digits.get(num) + 1);    //stored like {(2 = 4), (1 = 3)}
            } else {
                digits.put(num, 1);
            }
        }

        for(int key : digits.keySet()) {
            if(digits.get(key) > (nums.length/2)){
                return (key);
            }
        }
        return -1;
    }
}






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