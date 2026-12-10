class Solution {
    public int fib(int n) { // n=2 
        if (n<=1) {
            return n;
        }
        int f = 0, s = 1;
        for(int i=2; i<=n; i++) {
            int sum =  f + s;
            f = s;
            s = sum;
        }
        return s;
    }
} 