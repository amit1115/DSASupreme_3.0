package TwoDarray;

public class findMinMax {
    public static int findMin(int[][] arr)
    {
        int min = Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[0].length;j++)
            {
                if(arr[i][j] < min) min = arr[i][j];
            }
        }
        return min;
    }

    public static int findMax(int[][] arr)
    {
        int max = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[0].length;j++)
            {
                if(arr[i][j] > max) max = arr[i][j];
            }
        }
        return max;
    }
    public static void main(String[] args) {
        int[][] arr = {{11,44,28},{92,1,65},{3,52,18}};
        int min = findMin(arr);
        int max = findMax(arr);
        System.out.println("Min : " + min + ", Max : " + max);
    }
    
}
