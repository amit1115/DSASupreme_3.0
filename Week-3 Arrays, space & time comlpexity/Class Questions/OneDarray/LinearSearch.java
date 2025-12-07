
public class LinearSearch
{
    public static void main(String[] args)
    {
        int[] arr = {10,28,44,23,721,82,45};
        int target = 44;
        boolean ans = find(arr, target);
        System.out.println(ans);
    }

    public static boolean find(int[] arr, int target)
    {
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i] == target)
            {
                return true;
            }
        }
        return false;
    }
}