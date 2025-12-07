package Leetcode;

public class leetcode1981 {

    public static void solve(int[][] mat, int target, int sum, int row, int[] mini)
    {
        if(row == mat.length)
        {
            mini[0] = Math.min(mini[0], Math.abs(target-sum));
            return;
        }

        for(int col=0; col<mat[0].length;col++)
        {
            solve(mat, target, sum+mat[row][col], row+1, mini);
        }
    }

    public static int minimizeDiff(int[][] mat, int target)
    {
        int sum = 0, row = 0;
        int[] mini = { Integer.MAX_VALUE }; // storing mini in array of int to use it as pass by reference
        solve(mat, target, sum, row, mini);
        return mini[0];
    }


    // ANOTHER APPROACH ----------------------------------------------------
    // public static int solve(int[][] mat, int target, int sum, int row)
    // {
    //     if(row == mat.length)
    //     {
    //         return Math.abs(target-sum);
    //     }
        
    //     int mini = Integer.MAX_VALUE;
    //     for(int col=0; col<mat[0].length;col++)
    //     {
    //         int ans = solve(mat, target, sum+mat[row][col], row+1);
    //         mini = Math.min(ans, mini);
    //     }

    //     return mini;
    // }

    // public static int minimizeDiff(int[][] mat, int target)
    // {
    //     int sum = 0, row = 0;
    //     return solve(mat, target, sum, row);
    // }

    public static void main(String[] args) {
        int[][] arr = {{1,2,3}, {4,5,6}, {7,8,9}};
        int target = 13;
        int ans = minimizeDiff(arr, target);
        System.out.println("Min abs diff is : " + ans);
    }
}
