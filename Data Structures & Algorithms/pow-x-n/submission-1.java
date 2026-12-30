class Solution {
    private double dnC(double x, long n) {
        if (n == 0) {
            return 1.0;
        }
        if (n == 1) {
            return x;
        }

        double half = dnC(x, n / 2);
        return (n % 2 == 0) ? half * half : x * half * half;
    }

    public double myPow(double x, int n) {
        long exp = n;
        if (exp < 0) {
            x = 1.0 / x;
            exp = -exp;
        }
        return dnC(x, exp);
    }
}
