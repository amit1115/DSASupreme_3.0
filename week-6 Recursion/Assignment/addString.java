package Assignment;

import java.util.*;

// tc = o(max(num1,num2))
// sc = o(max(num1,num2))
public class addString {
    public static String addRE(String num1, int p1, String num2, int p2, int carry)
    {
        //base case
        if(p1 < 0 && p2 < 0)
        {
            if(carry != 0)
            {
                return String.valueOf(carry);
            }
            return "";
        }

        // one case
        int n1 = (p1 >= 0 ? num1.charAt(p1) : '0') - '0';
        int n2 = (p2 >= 0 ? num2.charAt(p2) : '0') - '0';
        int csum = n1 + n2 + carry;
        int digit = csum % 10;
        carry = csum / 10;
        String ans = "";

        // recursive call
        ans = addRE(num1, p1-1, num2, p2-1,carry);
        // adding digit after the recursion so not to get ans in reverse
        //ans = ans.concat(String.valueOf(digit));
        ans = ans + digit;
        return ans;
    }

    public static String addStrings(String num1, String num2) {
        return addRE(num1, num1.length()-1, num2, num2.length()-1, 0);
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter the first string :");
        String str1 = scn.next();
        System.out.print("Enter the second string :");
        String str2 = scn.next();
        String ans = addStrings(str1,str2);
        System.out.println("Resultant string is : " + ans);
        scn.close();
    }
}
