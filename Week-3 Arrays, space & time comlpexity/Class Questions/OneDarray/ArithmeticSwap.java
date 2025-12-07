public class ArithmeticSwap {
    public static void arithmeticSwap(int[] arr,int i,int j)
    {
        arr[i] = arr[i] + arr[j];
        arr[j] = arr[i] - arr[j];
        arr[i] = arr[i] - arr[j];
    }

    public static void main(String[] args) {
        int[] arr = {10,93,21,55,43,17};
        int i = 2;
        int j = 5;
        arithmeticSwap(arr,i,j);
        for(int k=0;k<arr.length;k++)
        {
            System.out.print(arr[k] + " ");
        }
    }
}
