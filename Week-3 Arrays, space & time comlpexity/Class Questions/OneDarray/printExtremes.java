
public class printExtremes {
    public static void printExt(int[] arr)
    {
        int i=0,j=arr.length-1;
        while(i <= j)
        {
            if(i == j)
            {
                System.out.print(arr[i] + " ");
                break;
            }
            else{
                System.out.print(arr[i] + " ");
                i++;
                System.out.print(arr[j] + " ");
                j--;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        printExt(arr);
    }
}
