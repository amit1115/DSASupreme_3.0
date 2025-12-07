package Assignment;

import java.util.*;

// Leetcode 44 
// tc = o(2^n)
// sc = o(n)
public class wildcardMatching {

    public static boolean matchHelper(String s,int si, String p,int pi)
    {
        //base case
        // both out of bound
        if(si == s.length() && pi == p.length()) return true;

        // si out of bound but pi not
        if(si == s.length() && pi < p.length())
        {
            while(pi < p.length())
            {
                if(p.charAt(pi) != '*') return false;
                pi++;
            }
            return true;
        }

        // pi out of bound
        if(pi == p.length()) return false;

        // matching one character
        if(s.charAt(si) == p.charAt(pi) || '?' == p.charAt(pi))
        {
            return matchHelper(s,si+1,p,pi+1);
        }

        if(p.charAt(pi) == '*')
        {
            // treating * as empty/null and checking with rest of p string
            boolean case1 = matchHelper(s,si,p,pi+1);
            // * consuming 1 char of s and now check for rest of s string
            boolean case2 = matchHelper(s,si+1,p,pi);

            return case1 || case2;   // if any is true return true
        }
        // character not matching
        return false;
    }

    public static boolean isMatch(String s, String p) {
        int si = 0; // starting index of s
        int pi = 0; // starting index of p
        return matchHelper(s,si,p,pi);
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter string : ");
        String s = scn.next();
        System.out.print("Enter pattern : ");
        String p = scn.next();
        boolean ans = isMatch(s,p);
        System.out.println(ans);
        scn.close();
    }
}
