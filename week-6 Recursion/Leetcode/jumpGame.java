package Leetcode;

// Leetcode 55 Jump game  TLE
public class jumpGame {

    public static boolean solve(int[] nums, int index)
    {
        if(index >= nums.length) return false;
        if(index == nums.length-1) return true;
        if(nums[index] == 0) return false; //this case is not needed bcoz loop will not run for jump<=0 

        boolean recAns = false;
        for(int jump=1;jump<=nums[index];jump++)
        {
            recAns = recAns || solve(nums,index+jump);
        }

        return recAns;
    }

    public static boolean canJump(int[] nums) {
        return solve(nums,0);
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3};
        boolean ans = canJump(arr);
        System.out.println(ans);
    }
}
