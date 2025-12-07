import java.util.Scanner;

// tc = o(n)
// sc = o(1)
public class power {

    public static int pow(int n)
    {
        //base case
        if(n == 0)
        {
            return 1;
        }

        // recursion call
        int ans = 2 * pow(n-1);
        return ans;
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter the power : ");
        int input = scn.nextInt();
        int power = pow(input);
        System.out.print("2 to the power " + input + " = " + power);
        scn.close();
    }
}
