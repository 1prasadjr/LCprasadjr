class Solution {
    public boolean isPalindrome(String s) {
        if(s.equals(" ")) {
            return true;
        }
        String og = s.toLowerCase().replaceAll("[^a-zA-Z0-9]", "");
        StringBuilder rev = new StringBuilder();
        
        for( int i = og.length()-1; i >= 0; i--) {
            rev.append(og.charAt(i));
        }
        return og.equals(rev.toString());
    }
}