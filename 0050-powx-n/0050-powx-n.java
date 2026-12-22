class Solution {
    public double myPow(double x, int n) {
        double ans = 1;
        int flag = 0;// 1 means n is positive, 0 means n is negative

        // Edge case: int ki range -2147483648 se +2147483647 tak hoti hai.
        // Isliye Math.abs(Integer.MIN_VALUE) overflow hoke -2147483648 hi reh jata hai.
        // Solution: x ko pehle 1/x kar do (negative sign khatam),
        // aur power -2147483648 ko split kar do: (1/x)^1 * (1/x)^2147483647
        if (n == Integer.MIN_VALUE) {
            x = 1 / x;
            return x * myPow(x, Integer.MAX_VALUE);
        }

        int power = Math.abs(n);// Work with positive exponent first

        // Base case: anything raised to the power 0 is 1
        if (power == 0)
            return 1;
        if (n > 0)
            flag = 1; // Track original sign of n so we know whether to return ans or 1/ans

        double half = myPow(x, power / 2);// Binary exponentiation: compute half once and reuse it (avoids O(n) / TLE)

        if (power % 2 == 0) {
            ans = half * half;// Even exponent: x^n = (x^(n/2))^2
        } else if (power % 2 == 1) {
            ans = x * half * half;// Odd exponent: x^n = x * (x^(n/2))^2
        }
        // Return ans directly if n was positive, else take reciprocal for negative n
        if (flag > 0)
            return ans;
        return 1 / ans;
    }
}