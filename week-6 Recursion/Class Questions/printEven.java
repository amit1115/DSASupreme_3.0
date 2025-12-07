import java.util.Scanner;

public class printEven {
        public static void printEVEN(int[] arr, int size)
    {
        if(size < 0)
           return;

        if((arr[size]&1) == 0)
           System.out.println(arr[size]);

        printEVEN(arr, size-1);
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
        System.out.println("Even numbers are : ");
        printEVEN(arr,size-1);
        scn.close();
    }
}
