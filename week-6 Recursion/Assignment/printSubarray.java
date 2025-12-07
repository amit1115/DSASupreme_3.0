package Assignment;

import java.util.*;

public class printSubarray {

    public static void subarray(int[] arr, int start, int end)
    {
        // base case
        if(end == arr.length) return;

        //one case
        for(int i=start;i<=end;i++)
        {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        
        //recursion call
        subarray(arr, start, end+1);
    }

    public static void printAllSubarray(int[] arr)
    {
        for(int start=0;start<arr.length;start++)
        {
            int end = start;
            subarray(arr, start, end);
        }
    }
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int[] arr = {1,2,3,4,5};
        printAllSubarray(arr);
        scn.close();
    }
}
