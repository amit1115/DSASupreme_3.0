import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.Arrays;
import java.util.HashSet;

public class threeSum {
    public static List<List<Integer>> ThreeSum(int[] nums) {
        // using set becoz set don't allow duplicates
        Set<List<Integer>> set = new HashSet<>();
        // sorting so if there is duplicate triplet they will all be in same order
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++)
        {
            for(int j=i+1;j<nums.length;j++)
            {
                for(int k=j+1;k<nums.length;k++)
                {
                    if(nums[i] + nums[j] + nums[k] == 0)
                    {
                        List<Integer> li = new ArrayList<>();
                        li.add(nums[i]);
                        li.add(nums[j]);
                        li.add(nums[k]);
                        set.add(li);
                    }
                }
            }
        }
        return new ArrayList(set);
    }

    public static void main(String[] args) {
        int[] arr = {-1,0,1,2,-1,-4}; // {-4,-1,-1,0,1,2}
        List<List<Integer>> ans = new ArrayList<>();
        ans = ThreeSum(arr);
        System.out.println(ans);
    }
}
