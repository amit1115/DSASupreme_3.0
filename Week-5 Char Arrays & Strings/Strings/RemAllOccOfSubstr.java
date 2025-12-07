package Strings;
import java.util.*;

// Leetcode 1910. Remove All Occurrences of a Substring

// tc = O(n*m) The time complexity is O(N * M), where N is the length of the string s
// and M is the length of the substring part. In each iteration, finding the substring 
// and deleting it can take O(N), and this can happen up to N/M times in the worst case

// sc = O(n) where N is the length of the string s, due to the usage of StringBuilder

public class RemAllOccOfSubstr {

    public static String removeAllOccurrencesOfaSubstring(String s, String part) {
        StringBuilder sb = new StringBuilder(s);
        int partlength = part.length();

        while(true)
        {
            int index = sb.indexOf(part);
            if(index == -1)
            {
                break;
            }

            sb.delete(index, index + partlength);
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the string : ");
        String input = scn.nextLine();
        System.out.println("Enter the part string : ");
        String part = scn.nextLine();
        String ans = removeAllOccurrencesOfaSubstring(input, part);

        System.out.println("Resultant string is : " + ans);
        scn.close();
    }
}
