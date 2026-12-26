class Solution {
    public int longestConsecutive(int[] nums) {

        HashSet<Integer> seq = new HashSet<>();
        for(int i : nums){
            seq.add(i);
        }

        int longest = 0;
        for(int i : seq){
            int count = 1, j = 1;
            if(!seq.contains(i - 1)){
                while(seq.contains(i+j)){
                    count++;
                    j++;
                }
            }
            if(count>longest) longest = count;
        }
        return longest;   
    }
}

// TC => O(n)
// SC => O(n)