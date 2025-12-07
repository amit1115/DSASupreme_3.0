package Strings;
import java.util.*;

// Leetcode 1209
// Tc = 
// sc = 

public class RemoveKAdjDuplicates {

    public static String removeDuplicates(String s, int k) {
        StringBuilder ans = new StringBuilder();
        int count = k;
        
        return ans.toString();
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the input string : ");
        String input = scn.nextLine();
        System.out.println("Enter the number of adj duplicated you want to remove");
        int k = scn.nextInt();
        String ans = removeDuplicates(input, k);
        System.out.println("Resultant String : " + ans);
        scn.close();
    }
}
