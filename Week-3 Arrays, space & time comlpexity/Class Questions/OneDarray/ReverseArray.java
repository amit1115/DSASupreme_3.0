public class ReverseArray {
    public static void swapArray(int[] arr)
    {
        int i=0,j=arr.length-1;
        int temp =0;
        while(i <= j)
        {
            temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50};
        swapArray(arr);
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i] + " ");
        }
    }
}
