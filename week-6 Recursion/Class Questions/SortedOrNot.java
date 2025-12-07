import java.util.Scanner;

public class SortedOrNot {

    public static boolean checkSorted(int[] arr, int size, int index)
    {
        // single element case - single element is always treated as sorted
        if(index == size)
            return true;

        boolean currAns = false;
        boolean recursionAns = false;

        // 1 case solve kro
        if(arr[index+1] > arr[index])
            currAns = true;

        // baaki recursion dekh lega
        recursionAns = checkSorted(arr,size, index+1);

        // if both currAns and recursionAns are true then return true else false
        return (currAns && recursionAns);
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
        boolean ans = checkSorted(arr,size-1, 0);
        if(ans)
           System.out.println("Array is sorted");
        else
           System.out.println("Array is not sorted");
        scn.close();
    }
}
