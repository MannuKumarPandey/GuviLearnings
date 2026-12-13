package Day31;

public class FibnacciUsingRecusrion1 {

    static int count = 0;
    public static int fibonacci(int n) {
        count++;
        if (n == 0 || n == 1) {
            return n;
        }

        int first = fibonacci(n - 1);
        int second = fibonacci(n - 2 );

        return first + second;
    }

    public static void main(String[] args) {

        int n = 20;


        System.out.println(fibonacci(n));
        System.out.println(count);
    }
}