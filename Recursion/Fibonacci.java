public class Fibonacci {
    // Memoized recursion avoids the repeated work of naive recursion.
    public static long fibonacci(int n) {
        if (n < 0 || n > 92) throw new IllegalArgumentException("Use n from 0 to 92");
        return fib(n, new long[n + 1], new boolean[n + 1]);
    }

    private static long fib(int n, long[] memo, boolean[] done) {
        if (n <= 1) return n;
        if (done[n]) return memo[n];
        memo[n] = fib(n - 1, memo, done) + fib(n - 2, memo, done);
        done[n] = true;
        return memo[n];
    }

    public static void main(String[] args) {
        System.out.println(fibonacci(10)); // 55
    }
}
