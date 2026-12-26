class Solution {
    public double myPow(double x, int n) {
        double result = 1.0;
        // Convert to long to avoid overflow for Integer.MIN_VALUE
        long i = n;

        // Convert negative exponent into positive exponent
        if (n < 0) {
            i = -i;
        }

        while (i > 0) {
            // If exponent is odd, store the extra factor
            if (i % 2 == 1) {
                result = result * x;
            }
            // Square the base
            x = x * x;
            // Reduce the exponent by half
            i = i / 2;
        }
        // Calculate reciprocal at the end
        if (n < 0) {
            return 1.0/result;
        }
        return result;
    }
}


// Time Complexity => O(log n)
// Space Complexity => O(1)