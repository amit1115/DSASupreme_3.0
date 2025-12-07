package Leetcode;

import java.util.ArrayList;
import java.util.List;

// Leetcode 120 
// tc = o(2^n)
// sc = o(n)
public class triangle {

    public static int solve(List<List<Integer>> triangle, int row, int col)
    {
        if(row == triangle.size()) return 0; // going out of bound and returning 0 as we already added previous element

        int down = triangle.get(row).get(col) + solve(triangle, row+1, col);
        int downPlus = triangle.get(row).get(col) + solve(triangle, row+1, col+1);
        return Math.min(down, downPlus);
    }

    public static int minimumTotal(List<List<Integer>> triangle) {
        return solve(triangle,0,0);
    }

    public static void main(String[] args) {
        List<List<Integer>> triangle = new ArrayList<List<Integer>>();
        List<Integer> list1 = new ArrayList<Integer>(); 
        list1.add(2);  
        triangle.add(list1); 
  
        List<Integer> list2 = new ArrayList<Integer>(); 
        list2.add(3);
        list2.add(4); 
        triangle.add(list2); 
  
        List<Integer> list3 = new ArrayList<Integer>(); 
        list3.add(6); 
        list3.add(5); 
        list3.add(7); 
        triangle.add(list3);
        int ans = minimumTotal(triangle);
        System.out.println("Min path sum is : "+ ans);
    }
}
