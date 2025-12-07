import java.util.Arrays;

// Leetcode 136 Single number
// tc = o(n)
// sc = o(1)
public class singleOccurance {

    // Using XOR operator ==================================================
    // public static int singleNumber(int[] nums) {
    //     int ans  = 0;
    //     for(int i=0;i<nums.length;i++)
    //     {
    //         // xor cancels out same numbers
    //         // so all double occurance numbers will cancel out each other
    //         // and in the end only single occurance number will remain
    //         ans = ans ^ nums[i];
    //     }
    //     return ans;
    // }

    public static int singleNumber(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        int ans = -1;
        int i=0;
        while(i<n)
        {
            if(i+1 < n && nums[i] == nums[i+1])
            {
                i+=2;
            }
            else
            {
                ans = nums[i];
                break;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,5,2,1,3,5};
        int ans = singleNumber(arr);
        System.out.println("Single occurance number is : " + ans);
    }
}
