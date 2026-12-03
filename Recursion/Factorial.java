public class Factorial {
    public static long factorial(int n) {
        if (n < 0 || n > 20) throw new IllegalArgumentException("Use n from 0 to 20");
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        System.out.println(factorial(5)); // 120
    }
}
