class Solution {
    public boolean check(int[] nums) {
        int count = 0; 
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] > nums[(i+1) % nums.length]) {  
                count++;
            }
        }
        if(count > 1) {
            return false;
        }
        return true;
    }
}






//         boolean wasSort = false;
//         int[] copy = new int[nums.length];

//         for (int i = 0; i < nums.length; i++) {
//             copy[i] = nums[i];
//         }

//         for(int i = 0; i < nums.length-1; i++) {  //    [1, 2, 3, 5, 4]
//             for(int j = (i+1); j < nums.length; j++) { //         i  j
//                 if(nums[i] > nums[j]){
//                     int store = nums[i];
//                     nums[i] = nums[j];
//                     nums[j] = store;
//                 }
//             }
//         }
//         int val = 0;
//         if (!(Arrays.equals(nums, copy))) {
//             for(int k = nums.length-1; k > 0; k--){
//                 if(nums[0] == copy[k]){
//                     val = (nums.length-1) - k;  
//                 }
//             }
//             reverse(copy, 0, (val-1));
//             reverse(copy, val, copy.length-1);
//             reverse(copy, 0, copy.length-1);
//             if(Arrays.equals(nums, copy)) {
//                 wasSort = true;
//             }

//         } else{
//             wasSort = true;
//         }
//         return wasSort;   
//     }

//     public int[] reverse(int[] arr, int start, int end){
//         while(start>end){
//             int temp = arr[end];
//             arr[end] = arr[start];
//             arr[start] = temp;
//             start++;
//             end--;
//         }
//         return arr;
//     }
// }




// for (int k = nums.length-1; k > 0; k--) {
//                 if(nums[0] == copy[k]){
//                     int val = nums.length - (k-1);
//                     wasSort = (nums[0] == copy[(0+val) % nums.length]);
//                 } else {
//                     return false;
//                 }
//             }