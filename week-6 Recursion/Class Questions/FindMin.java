import java.util.Scanner;

public class FindMin {

    public static int findMin(int[] arr, int size, int min)
    {
        if(size < 0)
           return min;

        min = Math.min(arr[size], min);
        
        int ans = findMin(arr, size-1, min);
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
        int min = findMin(arr,size-1, Integer.MAX_VALUE);
        System.out.println("Min element is : " + min);
        scn.close();
    }
}
