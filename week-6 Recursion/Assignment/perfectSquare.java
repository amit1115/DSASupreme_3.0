package Assignment;
import java.util.*;

// leetcode 279 Perfect Squares
// tc = o(n^n)
// sc = o(n)
public class perfectSquare {

    public static int numSquareHelper(int n)
    {
        // base case
        if(n == 0) return 0;
        //if(n < 0) return 0;

        // one case
        int ans = Integer.MAX_VALUE;
        int end = (int)Math.sqrt(n);
        for(int i=1;i<=end;i++)
        {
            int perfectSquare = i*i;
            int NoOfPerfectSquares = 1 + numSquareHelper(n-perfectSquare);
            if(NoOfPerfectSquares < ans) 
            {
                ans = NoOfPerfectSquares;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter the target value : ");
        int n = scn.nextInt();
        int ans = numSquareHelper(n);
        System.out.print("Min number of perfect squares req to reach target are : " + ans);
        scn.close();
    }
}
