import java.util.Scanner;

public class FindMax {

    public static int findMax(int[] arr, int size, int max)
    {
        if(size < 0)
           return max;
        
        if(arr[size] > max)
           max = arr[size];
        
        int ans = findMax(arr, size-1, max);
        return ans;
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
        int max = findMax(arr,size-1, Integer.MIN_VALUE);
        System.out.println("Max element is : " + max);
        scn.close();
    }
}
