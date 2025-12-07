package Leetcode;
import java.util.Scanner;

// Leetcode - 322 with infinte no of coins
public class coinChangeIC {

    public static int coinChange(int[] coins, int amount)
    {
        //base case - zero amount can be created with 0 number of coins
        if(amount == 0)
           return 0;
        
        int minCoinAns = Integer.MAX_VALUE;
        for(int i=0;i<coins.length;i++)
        {
            int coin = coins[i];
            if(coin <= amount)
            {
                // ek coin to use ho gya so amount=amount-1, 
                // baaki recursion dekh lega
                int recAns = coinChange(coins, amount-coin);
                // Handling invalid case ----
                // If recAns is still MAX value it means, there is no way to 
                // reach that target with the available coins
                // Invalid case -> recAns = Integer.MAX_VALUE
                // Valid case -> recAns != Integer.MAX_VALUE
                if(recAns != Integer.MAX_VALUE)
                {
                   // if recAns is valid then i can add myself to recAns to make the target
                   int coinsUsed = 1 + recAns;
                   // above ans min or not
                   minCoinAns = Math.min(minCoinAns, coinsUsed);
                }
            }
        }
        return minCoinAns;    
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter the length of the Array : ");
        int size = scn.nextInt();
        System.out.println("Enter the elements of the Array");
        int[] arr = new int[size];
        for(int i=0;i<size;i++)
        {
            arr[i] = scn.nextInt();
        }
        int ans = coinChange(arr, 3);
        if(ans == Integer.MAX_VALUE)
        {
           ans = -1;
        }
        System.out.println("Min no of coins used : " + ans);
        scn.close();
    }
}
