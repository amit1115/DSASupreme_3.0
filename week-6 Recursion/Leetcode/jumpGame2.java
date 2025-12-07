package Leetcode;

public class jumpGame2 {

    public static int solve(int[] nums, int index, int step)
    {
        if(index == nums.length-1)
            return step;

        int mini = Integer.MAX_VALUE;
        for(int jump=1;jump<=nums[index]&& jump+index<=nums.length-1;jump++)
        {
            int ans = solve(nums,index+jump,step+1);
            mini = Math.min(ans, mini);
        }
        return mini;
    }

    public static int jump(int[] nums) {
        int ans=solve(nums,0,0);
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {5,6,4,4,6,9,4,4,7,4,4,8,2,6,8,1,5,9,6,5,2,7,9,7,9,6,9,4,1,6,8,8,4,4,2,0,3,8,5};
        int ans = jump(arr);
        System.out.println(ans);
    }
}
