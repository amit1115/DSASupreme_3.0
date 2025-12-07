package Assignment;
import java.util.*;

public class BuyNsellStock {
    // Recursive soln =========================================================
    // tc = o(n)    sc = o(n)
    public static int maxProfitFinder(int[] prices, int i, int minPrice, int maxProfit)
    {
        // base case
        if(i == prices.length) return maxProfit;

        // one case
        if(prices[i] < minPrice) minPrice = prices[i];
        int todaysProfit = prices[i] - minPrice;
        if(todaysProfit > maxProfit) maxProfit = todaysProfit;

        //recursive call
        return maxProfitFinder(prices,i+1,minPrice,maxProfit);
    }

    // Iterative soln =========================================================
    // tc = o(n)    sc = o(1)
    // public static int maxProfitFinder(int[] prices, int i, int minPrice, int maxProfit)
    // {
    //     while(i < prices.length)
    //     {
    //        if(prices[i] < minPrice) minPrice = prices[i];
    //        int todaysProfit = prices[i] - minPrice;
    //        if(todaysProfit > maxProfit) maxProfit = todaysProfit;

    //        i++;
    //     }

    //     return maxProfit;
    // }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int[] arr = {7,1,5,3,6,4};
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = Integer.MIN_VALUE;
        maxProfit = maxProfitFinder(arr,0,minPrice,maxProfit);
        System.out.println("Max profit will be : " + maxProfit);
        scn.close();
    }
}
