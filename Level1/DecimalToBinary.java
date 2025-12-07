import java.util.*;

public class DecimalToBinary
{
    public static int DivisionMethod(int n)
    {
        int remainder = 0;
        int ans=0;
        int i=0;

        while(n > 0)
        {
            remainder = n % 2;
            ans = (int) (remainder * Math.pow(10,i)) + ans;
            n = n / 2;
            i++;
        }
        return ans;
    }

    public static int BitwiseAndMethod(int n)
    {
        int remainder = 0;
        int ans=0;
        int i=0;

        while(n > 0)
        {
            remainder = n & 2;
            ans = (int) (remainder * Math.pow(10,i)) + ans;
            n = n >> 1;
            i++;
        }
        return ans;
    }


    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter a decimal number: ");
        int number = scn.nextInt();

        //int binary = DivisionMethod(number);
        int binary = BitwiseAndMethod(number);

        System.out.println("Binary conversion is :" + binary);
        scn.close();
    }
}