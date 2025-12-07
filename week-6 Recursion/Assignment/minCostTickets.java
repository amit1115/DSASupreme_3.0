package Assignment;
import java.util.*;

// Leetcode 983 Minimun cost for Tickets
// tc = o(n^k) n= no of days , k= no of passes
// sc = o(n)
public class minCostTickets {
    public static int minCostHelper(int[] days, int[] costs, int idx,int daysCovered,int[] duration)
    {
        // Base case: If all days are processed, no more cost is required
        if(idx >= days.length) return 0;

        // one case
        int minCost = Integer.MAX_VALUE;
           for(int i=0;i<costs.length;i++)
            {
                // Skip days that are already covered, 
                // days covered will not change during this time
                if(days[idx] <= daysCovered)
                {
                    return minCostHelper(days, costs, idx + 1, daysCovered ,duration);
                }

                int ans = costs[i] + minCostHelper(days,costs,idx+1,days[idx]+duration[i]-1,duration);
                if(ans < minCost) minCost = ans;
            }
        
        return minCost;
    }

    public static int mincostTickets(int[] days, int[] costs) {
        int[] duration = {1,7,30};
        return minCostHelper(days,costs,0,0,duration); // 0 is the index on days array
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int[] days = {1,2,3,4,5,6,7,8,9,10,30,31};
        int[] costs = {2,7,15};
        int ans = mincostTickets(days,costs);
        System.out.print("Min cost for tickets are : " + ans);
        scn.close();
    }
}
