class Solution {
    public double myPow(double x, int n) {
        double ans = 1;
        int flag = 0;
        if (n == Integer.MIN_VALUE) {
            x = 1 / x;
            return x * myPow(x, Integer.MAX_VALUE);
        }

        int power = Math.abs(n);
        if (power == 0)
            return 1;
        if (n > 0)
            flag = 1;

        double half = myPow(x, power / 2);
        if (power % 2 == 0) {
            ans = half * half;
        } else if (power % 2 == 1) {
            ans = x * half * half;
        }
        if (flag > 0)
            return ans;
        return 1 / ans;
    }
}