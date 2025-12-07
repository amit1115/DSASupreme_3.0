import java.util.Scanner;

public class printArray {

    public static void printArrayVal(int[] arr,int size)
    {
        if(size < 0)
        {
            return;
        }
        
        printArrayVal(arr, size-1 );
        System.out.println(arr[size]);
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
        System.out.println("Printing Array values");
        printArrayVal(arr,size-1);
        scn.close();
    }
}
