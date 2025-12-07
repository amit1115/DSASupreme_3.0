package Strings;
import java.util.*;

// Leetcode - 1047. Remove All Adjacent Duplicates In String

// Tc = o(n)
// sc = o(n) in worst case when there are no duplicates, otherwise complexity < o(n)

public class RemoveAdjDuplicate {

    public static String removeDuplicates(String s) {
        StringBuilder ans = new StringBuilder();
        for(int i=0;i<s.length();i++)
        {
            char ch = s.charAt(i);
            if(ans.length() == 0)
            {
                ans.append(ch);
            }
            else if(ans.charAt(ans.length() - 1) == ch)
            {
                ans.deleteCharAt(ans.length() - 1);
            }
            else if(ans.charAt(ans.length() - 1) != ch)
            {
                ans.append(ch);
            }
        }
        return ans.toString();
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the String : ");
        String input = scn.nextLine();
        String ans = removeDuplicates(input);
        System.out.println(ans);
        scn.close();
    }
}
