package Assignment;

import java.util.Scanner;

// t.c = o(n)
// s.c = o(n)
public class reverseString {

    public static String reverse(String str)
    {
        if(str.length() == 1) return str;

        return reverse(str.substring(1)) + str.charAt(0);
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the string");
        String str = scn.next();
        String ans = reverse(str);
        System.out.println("Reversed String is :" + ans);
        scn.close();
    }
}
