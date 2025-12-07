import java.util.Scanner;

public class printOdd{

    public static void printODD(int[] arr, int size)
    {
        if(size < 0)
           return;

        if((arr[size] & 1) != 0)
           System.out.println(arr[size]);

        printODD(arr, size-1);
    }
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter the length of the Array : ");
        int size = scn.nextInt();
        System.out.println("Enter the elements of the Array");
        int[] arr = new int[size];
        for(int i=0;i<size;i++)
        {
            arr[i] = scn.nextInt();
        }
        System.out.println("ODD numbers are : ");
        printODD(arr,size-1);
        scn.close();
    }
}
