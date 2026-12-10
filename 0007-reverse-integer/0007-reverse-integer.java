class Solution {
    public int reverse(int x) {
        int length = String.valueOf(Math.abs(x)).length();
        int reverse = 0;
        if ( x < Integer.MIN_VALUE || x > Integer.MAX_VALUE) {
            return 0;
        }
        while(x!=0) {
            if ( reverse < Integer.MIN_VALUE/10 || reverse > Integer.MAX_VALUE/10) {
                return 0;
            }
            int digit = reverse*10 + x%10;  // 123
            reverse = digit;
            x /= 10;
        }
        return reverse;
    }
}
