package Leetcode;
import java.util.*;

public class Dearrangement {
    public static int countDearrangement(int n)
    {
        if(n == 1)
           return 0;
        if(n == 2)
           return 1;

        int ans = (n-1)*(countDearrangement(n-1) + countDearrangement(n-2));
        return ans;
    }
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter number of elements");
        int n = scn.nextInt();
        int ans = countDearrangement(n);
        System.out.println("No of dearrangements are : " + ans);
        scn.close();
    }
}
