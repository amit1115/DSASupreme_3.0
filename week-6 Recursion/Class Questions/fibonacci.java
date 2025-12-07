import java.util.*;

public class fibonacci {

    public static int fib(int n)
    {
        // base case
        if(n == 0 || n == 1)
        {
            return n;
        }

        // recursive relation
        // fin(n) = fib(n-1) + fib(n-2)
        int ans = fib(n-1) + fib(n-2);
        return ans;
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter the nth term for which you want the fibonacci : ");
        int input = scn.nextInt();
        int fibo = fib(input);
        System.out.print("Fibonacci of " + input + "th term is " + fibo);
        scn.close();
    }
}
