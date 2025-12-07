import java.util.Scanner;

public class rotateArray {

    public static int[] rotate(int[] arr,int si,int ei)
    {
        while(si <= ei)
        {
            int temp = arr[si];
            arr[si] = arr[ei];
            arr[ei] = temp;
            si++;
            ei--;
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50};
        Scanner scn = new Scanner(System.in);
        System.out.print("Position by which you want to shift : ");
        int shift = scn.nextInt();

        if(shift == 0) // if shift is zero, no need to do anything
        {
            for(int i=0;i<arr.length;i++)
            {
                System.out.print(arr[i] + " ");
            }
            scn.close();
            return;
        }

        if(shift >= arr.length)
        {
            shift = shift % arr.length;
        }

        rotate(arr,0,arr.length-1-shift);
        rotate(arr,arr.length-shift,arr.length-1);
        rotate(arr,0,arr.length-1);

        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i] + " ");
        }
        scn.close();
    }
}
