import java.util.*;

// tc = o(n)
// sc = o(n)
public class Factorial
{
    public static int getFactorial(int num)
    {
        //base case
        if(num == 1)
        {
            return 1;
        }

        // recusrion call
        int fact = num * getFactorial(num - 1);
        return fact;
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter the number for factorial : ");
        int input = scn.nextInt();
        int fact = getFactorial(input);
        System.out.println("Factorial of the number is : " + fact);
        scn.close();
    }
}