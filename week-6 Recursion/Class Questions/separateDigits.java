import java.util.Scanner;

public class separateDigits {

    public static void printDigits(int num)
    {
        //base case
        if(num == 0)
           return;
        
        // pass the remaining number to recurive call by dividing it by 10
        printDigits(num/10); 
        
        // putting this after recursion call to print from first to last
        int digit = num % 10;
        System.out.print(digit + " ");
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int n = scn.nextInt();
        printDigits(n);
        scn.close();
    }
}
