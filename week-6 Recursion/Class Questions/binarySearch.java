import java.util.Scanner;

public class binarySearch {

    public static int BinarySearch(int[] arr, int start, int end, int target)
    {
        // base case 1
        if(start > end)
           return -1;

        int mid = (start+end) / 2;
        
        // base case 2
        if(target == arr[mid])
           return mid;

        // if target is not equal to mid then it means either target is
        // smaller or greater
        if(target > arr[mid])
           // left ki call
           return BinarySearch(arr, mid+1, end, target);
        else
            // right ki call
            return BinarySearch(arr, start, mid-1, target);
        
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
        int s = 0;
        int e = size-1;
        int ans = BinarySearch(arr,s,e,100);
        System.out.println("Found at index : " + ans);
        scn.close();
    }
}
