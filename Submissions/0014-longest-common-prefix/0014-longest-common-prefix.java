class Solution {
    public String longestCommonPrefix(String[] strs) {
        int n = strs.length;
        String ans = "", base = strs[0];
        if (strs == null || n == 0) return ans;

        for(int i = 0; i<base.length(); i++){
            for(int j = 1; j<n; j++){
                if( i == strs[j].length() || strs[j].charAt(i) != base.charAt(i)){
                    return ans;
                }
            }
            ans = ans + base.charAt(i);
        }
        return ans;
    }
}

// TC => O(m * n)  m-base word length , n = array size
// SC => O(1)