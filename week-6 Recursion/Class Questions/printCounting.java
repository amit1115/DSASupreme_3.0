import java.util.Scanner;

public class printCounting {

    public static void printCount(int num)
    {
        if(num == 0)
        {
            return;
        }

        printCount(num - 1);
        System.out.print(num + " ");
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int input = scn.nextInt();
        System.out.print("Printing counting... ");
        printCount(input);
        scn.close();
    }
}
