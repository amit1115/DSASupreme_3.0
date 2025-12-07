package Assignment;

public class pivotIndex {
    public static int findPivotIndex(int[] nums) {
        int low=0,high=nums.length-1;
        int leftSum = nums[low];
        int rightSum = nums[high];
        int pivotIdx=0;
        while(low < high)
        {
            if(leftSum == rightSum)
            {
                pivotIdx = low+1;
                if(pivotIdx == high) return -1;
            }
            else if(leftSum > rightSum)
            {
                high--;
                rightSum += nums[high];
            }
            else if(leftSum < rightSum)
            {
                low++;
                leftSum += nums[low];
            }
        }
        return pivotIdx;
    }
    
    public static void main(String[] args) {
        int[] nums = {1,7,3,6,5,6};
        int ans = findPivotIndex(nums);
        System.out.println("Pivot index is : " + ans);
    }
}
