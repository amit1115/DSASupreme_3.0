package TwoDarray;

public class transpose {
    // tc - o(n^2), sc - o(n^2)
    public static void transposeMatrix(int[][] arr)
    {
        int[][] brr = new int[arr.length][arr[0].length];
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[0].length;j++)
            {
                brr[i][j] = arr[j][i];
            }
        }

        for(int i=0;i<brr.length;i++)
        {
            for(int j=0;j<brr[0].length;j++)
            {
                System.out.print(brr[i][j] + " ");
            }
            System.out.println();
        }
    }

    // without taking extra space
    // tc = o(n), sc o(1)
    public static void transposeMatrix2(int[][] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            for(int j=i+1;j<arr[0].length;j++)
            {
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }

        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[0].length;j++)
            {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] arr = {{11,44,28},
                       {92,38,65},
                       {31,52,18}};

        //transposeMatrix(arr);
        transposeMatrix2(arr);
    }
}
