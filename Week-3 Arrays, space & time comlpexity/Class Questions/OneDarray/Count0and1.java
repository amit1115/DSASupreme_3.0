public class Count0and1 {
    public static void main(String[] args) {
        int[] arr = {1,0,0,0,1,1,1,1,0};
        countZeroAndOne(arr);
    }

    public static void countZeroAndOne(int[] arr)
    {
        int countZero = 0;
        int countOne = 0;
        for(int i=0;i<arr.length;i++)
        {
           if(arr[i] == 0)
              countZero++;
            if(arr[i] == 1)
              countOne++;
        }

        System.out.println("Count of Zero are : " + countZero);
        System.out.println("Count of One are : " + countOne);
    }
}
