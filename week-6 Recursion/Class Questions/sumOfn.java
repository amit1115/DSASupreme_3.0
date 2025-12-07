import java.util.Scanner;

public class sumOfn {

    public static int sum(int n)
    {
        // base case
        if(n == 0)
        {
            return n;
        }

        // recursive call
        int ans = n + sum(n-1);
        return ans;
    }
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int input = scn.nextInt();
        int sum = sum(input);
        System.out.print("Sum of " + input + " = " + sum);
        scn.close();
    }
}
