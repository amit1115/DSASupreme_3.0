package Assignment;

import java.util.*;

// tc = o(n)
// sc = o(n)
public class palindrome {

    public static boolean isPlaindrome(String str, int start, int end)
    {
        if(start >= end) return true;

        if(str.charAt(start) != str.charAt(end))
           return false;
           
        return isPlaindrome(str, start+1, end-1);
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter the string : ");
        String str = scn.next();
        boolean ans = isPlaindrome(str,0,str.length()-1);
        System.out.println(ans == true ? "Palindrome" : "Not a Palindrome");
        scn.close();
    }
}
