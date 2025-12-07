package TwoDarray;

public class search2D {
    public static boolean searchIn2D(int[][] arr, int target)
    {
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[0].length;j++)
            {
                if(arr[i][j] == target)
                {
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] arr = {{11,44,28},{92,1,65},{3,52,18}};
        int target = 65;
        boolean ans = searchIn2D(arr,target);
        System.out.println(ans);
    }
}
