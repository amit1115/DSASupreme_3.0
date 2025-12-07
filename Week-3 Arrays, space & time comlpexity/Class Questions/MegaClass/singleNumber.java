package MegaClass;
import java.util.HashMap;

// Leetcode 137 Single Number
// Tc - O(n) sc - O(n)
public class singleNumber {
    public static int findSingleNum(int[] arr)
    {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int num : arr)
        {
            if(map.containsKey(num))
            {
                map.put(num, map.get(num) + 1);
            }
            else{
                map.put(num, 1);
            }

            // if .getOrDefault founds the number in hashap then it returns its value
            // else it gets the default value as 0, which is defined in func (num,0)
            // map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for(int key : map.keySet())
        {
            if(map.get(key) == 1)
            {
                return key;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {0,1,2,1,3,0,1,2,0,2};
        int ans = findSingleNum(arr);
        System.out.println("Single Number is : " + ans);
    }
}
