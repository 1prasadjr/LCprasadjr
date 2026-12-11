class Solution {
    public int[] rotate(int[] nums, int k) {
        k = k%nums.length;
        operation(nums, nums.length-k, nums.length-1);
        operation(nums, 0, (nums.length-k)-1);
        operation(nums, 0, nums.length-1);
        return nums;
    }

    public int[] operation(int[] arr, int start, int end) {
        while(start < end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        return arr;
    }
}

