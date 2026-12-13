package Day31;

import java.util.Arrays;

public class FibonacciUsingMemoization2 {
    static int count = 0;


    public static int fibonacci(int n, int[] dp) {
        count++;
        // Base condition
        if (n == 0 || n == 1) {
            return n;
        }

        // Check whether already calculated
        if (dp[n] != -1) {
            return dp[n];
        }

        // Calculate the smaller subproblems
        int first = fibonacci(n - 1, dp);
        int second = fibonacci(n - 2, dp);

        // Store the calculated result
        dp[n] = first + second;

        return dp[n];
    }

    public static void main(String[] args) {

        int n = 20;

        int[] dp = new int[n + 1];

        Arrays.fill(dp, -1);

        System.out.println(fibonacci(n, dp));
        System.out.println(count);
    }
}