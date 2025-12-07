import java.util.Arrays;

public class sort0sAnd1s {

    // tc = o(n)  sc = o(1)
    public static void sortZerosOnes(int[] arr)
    {
        int countZero = 0,countOne= 0;
        // counting
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i] == 0) countZero++;
            if(arr[i] == 1) countOne++;
        }

        // insertion
        for(int i=0;i<countZero;i++)
        {
            arr[i] = 0;
        }

        for(int i=countOne;i<arr.length;i++)
        {
            arr[i] = 1;
        }
    }

    // Sort using in-built Arrays.sort function ================================
    // tc = o(nlogn) sc = o(1)
    public static void sort(int[] arr)
    {
        Arrays.sort(arr);
    }
    
    // Using Arrays.fill function ==============================================
    // tc = o(n)  sc = o(1)
    public static void sortUsingFill(int[] arr)
    {
        int countZero = 0,countOne= 0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i] == 0) countZero++;
            if(arr[i] == 1) countOne++;
        }

        Arrays.fill(arr,0, countZero,0); // to index is exclusive
        Arrays.fill(arr, countOne, arr.length,1);
    }

    // 2 pointer approach ======================================================
    // tc = o(n) sc = o(1)
    public static void twoPointerSort(int[] arr)
    {
        int i=0,j=arr.length-1;
        while(i <= j)
        {
            if(arr[i] == 0) i++;
            else if(arr[j] == 1) j--;
            else if(arr[i] == 1 && arr[j] == 0)
            {
                arr[i] = 0;
                arr[j] = 1;
                i++;
                j--;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {0,1,1,1,0,1,0,0,1,0};
        //sortZerosOnes(arr);
        //sort(arr);
        //sortUsingFill(arr);
        twoPointerSort(arr);
        System.out.println("Array after sorting : ");
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]);
        }
    }
}
