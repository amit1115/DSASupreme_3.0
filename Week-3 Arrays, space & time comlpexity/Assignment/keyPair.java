package Assignment;
import java.util.Arrays;

// GFG - Two Sum - Pair with Given Sum
// Tc = O(nlogn)  sc = O(1)
public class keyPair {
    public static boolean twoSumTwoPointerApproach(int arr[], int target) {
        // sorting the array so that our small/large pair approach works correclty
        Arrays.sort(arr);
        int low = 0,high = arr.length-1;
        while(low < high)
        {
            int sum = arr[low] + arr[high];
            if(sum == target) return true;
            // if sum is greater than target, it means current pair is too large
            // we have to move the high index to left to consider smaller pair.
            else if(sum > target) high--;
            // if sum is smaller than target, it means current pair is too small
            // we have to move the low index to right to consider larger pair.
            else if(sum < target) low++;
        }
        return false;
    }
    public static void main(String[] args) {
        int[] arr = {1,4,45,6,10,8};
        int target = 16;
        boolean ans = twoSumTwoPointerApproach(arr,target);
        System.out.println(ans);
    }
}
