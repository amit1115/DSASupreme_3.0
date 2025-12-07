package Assignment;

import java.util.*;

public class removeAllOccOfSubstr {

    // Iterative approach ====================================================
    // tc = O(n*n/partlength) ~ O(n^2)    delete = O(n), finding = O(n)
    // sc = O(n)   for String Builder
    // public static String removeOccurrences(String s, String part) {
    //     StringBuilder sb = new StringBuilder(s);
    //     int partlength = part.length();

    //     while(true)
    //     {
    //         int index = sb.indexOf(part);
    //         // we are checking for -1 bcoz when part is not found then .indexOf returns -1
    //         if(index == -1)
    //         {
    //             break;
    //         }

    //         sb.delete(index, index + partlength);
    //     }

    //     return sb.toString();
    // }

    // Recursive approach ====================================================
    // tc = o(n^2)
    // sc = o(n/m)  no. of calls in worst case
    public static String removeOccurrences(String s, String part)
    {
        // if string does not contains the part then return
        if(!s.contains(part)) return s;

        int index = s.indexOf(part);   // finding first occurance of part in s
        // removing the part string by foming the new string by 
        // concatinating the before and after string of part
        String newStr = s.substring(0, index) + s.substring(index + part.length());

        return removeOccurrences(newStr, part);
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter the string : ");
        String str = scn.next();
        System.out.print("Enter the part string : ");
        String part = scn.next();
        String ans = removeOccurrences(str, part);
        System.out.println(ans);
        scn.close();
    }
}
