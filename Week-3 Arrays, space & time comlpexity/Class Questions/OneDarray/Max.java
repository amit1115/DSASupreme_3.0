public class Max {
    public static void main(String[] args) {
        int[] arr = {283,73,27183,662,-1};
        int ans = findMax(arr);
        System.out.println("Maximum element is :" + ans);
    }

    public static int findMax(int[] arr)
    {
        int maxAns = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] > maxAns)
            {
                maxAns = Math.max(maxAns, arr[i]);
            }
        }
        return maxAns;
    }
}
