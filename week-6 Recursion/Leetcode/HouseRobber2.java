package Leetcode;
import java.util.Scanner;


// Leetcode 213
public class HouseRobber2 {
    public static int solve(int[] nums, int start, int end)
    {
        if(start > end)  // base case
        {
            return 0;
        }
         
        int inc = nums[start] + solve(nums, start+2, end); // include
        int exc = 0 + solve(nums, start+1, end);  // exclude
        return Math.max(inc, exc);
    }

    public static int rob(int[] nums) {
        //single element case
        if(nums.length == 1)
        {
            return nums[0];
        }
        // call from 0 - (n-2) to make sure to exclude last house
        int option1 = solve(nums, 0, nums.length-2);
        // call from 1 - (n-1) to make sure to exclude first house
        int option2 = solve(nums, 1, nums.length-1);
        return Math.max(option1, option2);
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

        int ans = rob(arr);
        System.out.println("Max amount can be robbed is : " + ans);
        scn.close();
    }
}
