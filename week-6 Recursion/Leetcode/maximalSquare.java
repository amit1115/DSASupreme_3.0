package Leetcode;

public class maximalSquare
{

    public static int solve(char[][] matrix, int i, int j, int row, int col, int[] max)
    {
        if(i >= row || j >= col)
            return 0;
        
        //explore all 3 directions
        int right = solve(matrix, i, j+1, row, col, max);
        int diagonal = solve(matrix, i+1, j+1, row, col, max);
        int down = solve(matrix, i+1, j, row, col, max);

        // check if we can build square from current location
        if(matrix[i][j] == '1')
        {
            int ans = 1 + Math.min(right, Math.min(diagonal, down));
            max[0] = Math.max(ans, max[0]);
            return ans;
        }
        else // agar 0 pe khade ho to ans bhi 0 hoga
        {
            return 0;
        }
    }

    public static int MaximalSquare(char[][] matrix) {
        int row = matrix.length;
        int col = matrix[0].length;
        int[] max = new int[1];
        int ans = solve(matrix, 0, 0,row, col, max);
        return max[0]*max[0];
    }

    public static void main(String[] args) {
        char[][] arr = {{'1', '0', '1', '0', '0'},
                        {'1', '0', '1', '1', '1'},
                        {'1', '1', '1', '1', '1'}, 
                        {'1', '0', '1', '0', '0'}};
        int ans = MaximalSquare(arr);
        System.out.println("Area of Max square can be formed is : " + ans);
    }
}