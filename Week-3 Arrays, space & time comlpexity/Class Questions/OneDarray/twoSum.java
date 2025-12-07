public class twoSum {
    public static boolean checkTwoSum(int[] arr, int target)
    {
        // check all pairs
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr.length;j++)
            {
                if(arr[i] + arr[j] == target)
                {
                    // pair found
                    System.out.println(arr[i] + "," + arr[j]);
                    return true;
                }
            }
        }
        return false;
    }

    // Leetcode 1 Two sum
    // tc = o(n^2) sc = o(1)
    public static int[] TwoSum(int[] nums, int target)
    {
        int[] arr = new int[2];
        for(int i=0;i<nums.length-1;i++)
        {
            for(int j=i+1;j<nums.length;j++)
            {
                if(nums[i] + nums[j] == target)
                {
                    arr[0] = i;
                    arr[1] = j;
                }
            }
        }

        return arr;
    }

    public static void main(String[] args) {
        int[] arr = {10,5,15,20,30};
        int target = 35;
        //boolean ans = checkTwoSum(arr,target);
        int[] brr = TwoSum(arr, target);
        System.out.println("(" + brr[0] + "," + brr[1] + ")");
    }
}
