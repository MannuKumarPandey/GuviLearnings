package Day31;

public class FibonacciUsingTabulation3 {

    public static int fibonacci(int n) {

        if (n == 0 || n == 1) {
            return n;
        }

        int[] dp = new int[n + 1];

        // Initialize base conditions
        dp[0] = 0;
        dp[1] = 1;

        // Calculate remaining states
        for (int i = 2; i <= n; i++) {

            dp[i] = dp[i - 1] + dp[i - 2];
        }

        return dp[n];
    }

    public static void main(String[] args) {

        int n = 6;

        System.out.println(fibonacci(n));
    }
}