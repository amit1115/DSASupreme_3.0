package Leetcode;
import java.util.*;

// GFG Pait Fence Algo
public class paintFence {

    public static long PaintFence(long n, long k)
    {
        if(n == 1)
           return k;
        if(n == 2)
           return k + k*(k-1);

        long ans = (k-1) * (PaintFence(n-1, k) + PaintFence(n-2, k));
        return ans;
    }
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter the no of posts in the fence : ");
        long posts = scn.nextInt();
        System.out.print("Enter the no of colors : ");
        long colors = scn.nextInt();
        long ans = PaintFence(posts, colors);
        System.out.println("No of ways to paint fence : " + ans);
        scn.close();
    }
}
