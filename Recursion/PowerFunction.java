public class PowerFunction {
    // Fast exponentiation: O(log |n|) time.
    public static double power(double x, int n) {
        long exp = n; // handles Integer.MIN_VALUE safely
        if (exp < 0) {
            x = 1.0 / x;
            exp = -exp;
        }
        return fastPower(x, exp);
    }

    private static double fastPower(double x, long n) {
        if (n == 0) return 1.0;
        double half = fastPower(x, n / 2);
        double result = half * half;
        return n % 2 == 0 ? result : result * x;
    }

    public static void main(String[] args) {
        System.out.println(power(2, 4));  // 16.0
        System.out.println(power(2, -2)); // 0.25
    }
}
