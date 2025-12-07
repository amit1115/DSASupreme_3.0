import java.util.Scanner;

public class ArraySearch {

    public static boolean searchInArray(int[] arr, int size, int target)
    {
        if(size < 0)
            return false;

        if(arr[size] == target)
            return true;

        boolean found = searchInArray(arr, size-1, target);
        return found;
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
        System.out.print("Enter the target value : ");
        int target = scn.nextInt();
        boolean found = searchInArray(arr,size-1,target);
        System.out.println(found);
        scn.close();
    }
}
