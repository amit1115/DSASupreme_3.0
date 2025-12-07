package Leetcode;

import java.util.*;

// Leetcode - 198
public class HouseRobber198 {

    public static int robHouse(int[] nums, int index)
    {
        //base case
        if(index >= nums.length)
        {
            return 0;
        }

        //include case
        int incCurrent = nums[index]  + robHouse(nums, index+2);
        //exclude case
        int excCurrent = 0 + robHouse(nums, index+1);
        return (Math.max(incCurrent, excCurrent));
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
        int ans = robHouse(arr, 0);
        System.out.println("Max money can be robbed is : " + ans);
        scn.close();
        
    }

}
