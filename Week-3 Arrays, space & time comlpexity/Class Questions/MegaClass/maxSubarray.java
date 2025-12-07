package MegaClass;

// Leetcode 53 Maximum Subarray

// tc - o(n^2)  sc - o(1)
public class maxSubarray {
    public static int maxSubArray(int[] nums) {
        int maxSum = Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++)
        {
            int sum = 0;
            for(int j=i;j<nums.length;j++)
            {
                sum += nums[j];
                if(sum > maxSum) maxSum = sum;
            }
        }

        return maxSum;
    }

    // Kadane's Algorithm
    // tc = o(n)  sc = o(1)
    public static int kadanesAlgo(int[] nums)
    {
        int maxSum = Integer.MIN_VALUE;
        int sum = 0;
        for(int i=0;i<nums.length;i++)
        {
            sum += nums[i];
            maxSum = Math.max(maxSum, sum);
            if(sum < 0) sum = 0;
        }

        return maxSum;
    }

    public static void main(String[] args) {
        int[] arr = {-2,1,-3,4,-1,2,1,-5,4};
        int ans = kadanesAlgo(arr);
        System.out.println(ans);
    }
}
