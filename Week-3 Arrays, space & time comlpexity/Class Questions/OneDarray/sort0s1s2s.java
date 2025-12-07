public class sort0s1s2s {

    // Also known as Dutch National Flag problem
    // tc = o(n)   sc = o(1)
    public static void sortZeroOneAndTwo(int[] arr)
    {
        int low=0,mid=0; 
        int high = arr.length-1;

        while(mid <= high)
        {
            int temp = 0;
            if(arr[mid] == 0)
            {
                temp = arr[low];
                arr[low] = arr[mid];
                arr[mid] = temp;
                low++;
                mid++;
            }
            else if(arr[mid] == 1)
            {
                mid++;
            }
            else if(arr[mid] == 2)
            {
                temp = arr[mid];
                arr[mid] = arr[high];
                arr[high] = temp;
                high--;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {2,0,2,1,1,0,2};
        sortZeroOneAndTwo(arr);
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i] + " ");
        }
    }
}
