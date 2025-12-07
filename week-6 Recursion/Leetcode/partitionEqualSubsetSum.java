package Leetcode;

import java.util.Arrays;
import java.util.Scanner;

// Leetcode - 416 Partition Equal subset sum
// TC = o(2^n)
// sc = o(n)
public class partitionEqualSubsetSum {

    public static boolean solve(int[] nums, int target, int i)
    {
        if(target < 0 || i >= nums.length) return false;
        if(target == 0) return true;

        boolean inc = solve(nums, target-nums[i], i+1);
        boolean exc = solve(nums, target, i+1);

        return inc || exc;
    }

    public static boolean canPartition(int[] nums) {
        int sum =  Arrays.stream(nums).sum();  // used to find sum
        if(sum % 2 != 0) return false;
        int target = sum >> 1;     // sum/2 
        return solve(nums, target, 0);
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

        boolean ans = canPartition(arr);
        System.out.println(ans);
        scn.close();
    }
}
