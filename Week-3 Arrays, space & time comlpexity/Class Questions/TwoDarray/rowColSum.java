package TwoDarray;

public class rowColSum {
    public static void printColSum(int[][] arr)
    {
        for(int j=0;j<arr[0].length;j++)
        {
            int sum = 0;
            for(int i=0;i<arr.length;i++)
            {
                sum += arr[i][j];
            }
            System.out.println("Col " + j + " sum : " + sum);
        }
    }

    public static void printRowSum(int[][] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            int sum = 0;
            for(int j=0;j<arr[0].length;j++)
            {
                sum += arr[i][j];
            }
            System.out.println("Row " + i + " sum : " + sum);
        }
    }

    public static void printDiadonalSum(int[][] arr)
    {
        int sumD1 = 0;
        for(int i=0;i<arr.length;i++)
        {
            sumD1 += arr[i][i];
        }
        System.out.println("Left Diagonal sum : " + sumD1);

        int sumD2 =0;
        for(int i=0;i<arr.length;i++)
        {
            sumD2 += arr[i][arr.length-1-i];
        }
        System.out.println("Right Diagonal sum : " + sumD2);
    }

    public static void main(String[] args) {
        int[][] arr = {{11,44,28},
                       {92, 1,65},
                       {3,52,18}};
        printRowSum(arr);
        System.out.println("\n");
        printColSum(arr);
        System.out.println("\n");
        printDiadonalSum(arr);
    }
}
