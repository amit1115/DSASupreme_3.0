package Assignment;
import java.util.*;

// Leetcode 1155 Number of dice rolls with target sum
// tc = o(k^n)
// sc = o(n)
public class DiceRollTargetSum {
    public static final int MOD = (int) 1e9 + 7;
    public static int numRollsToTarget(int n, int k, int target) {
        // base case
        if(n == 0 && target == 0) return 1;
        if(n == 0 && target != 0) return 0;
        if(n != 0 && target == 0) return 0;

        // one case
        int totalways = 0;
        for(int i=1;i<=k;i++)
        {
            totalways = (totalways + numRollsToTarget(n-1,k,target-i)) % MOD;
        }

        return totalways;
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter the no of dice : ");
        int n = scn.nextInt();
        System.out.print("Enter the no of dice faces : ");
        int k = scn.nextInt();
        System.out.print("Enter the target : ");
        int target = scn.nextInt();
        int ans = numRollsToTarget(n,k,target);
        System.out.print("No of ways to raech target : " + ans);
        scn.close();
    }
}
