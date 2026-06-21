import java.util.Scanner;

public  class Main {
    private static long[] fibonacciCash;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of terms you want to fibonacci series: ");
        int n = input.nextInt();

        fibonacciCash = new long[n + 1];

        for (int i = 0; i <= n; i++) {
            System.out.print(fibonacci(i) + " ");
        }
    }

    private static long fibonacci(int n) {
        if (n <= 1) {
            return n;
        }

        if (fibonacciCash[n] != 0) {
            return fibonacciCash[n];
        }

        long nthFibonacciNumber = fibonacci(n - 1) + fibonacci(n - 2);
        fibonacciCash[n] = nthFibonacciNumber;

        return nthFibonacciNumber;
    }
}

