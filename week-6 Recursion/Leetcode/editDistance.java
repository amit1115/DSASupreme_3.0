package Leetcode;
import java.util.*;

// Leetcode 72 Edit Distance
public class editDistance {

    public static int convertString(String str1, String str2, int i, int j)
    {
        if(i >= str1.length())
        // word1 wali string end hogayi
        // means word1 ki length may be word2 se choti hai
           return str2.length() - j;

        if(j >= str2.length())
        // word2 wali string end hogyi
        // means word2 ki length may be word1 se choti hai
           return str1.length() - i;

        int ans = 0;
        if(str1.charAt(i) == str2.charAt(j))  // char match hogya
        {
            ans = 0 + convertString(str1, str2, i+1, j+1);
        }
        else  // char match nhi hua
        {
            // perform operation 
            //insert
            int option1 = 1 + convertString(str1, str2, i, j+1);
            //remove
            int option2 = 1 + convertString(str1, str2, i+1, j);
            //replace
            int option3 = 1 + convertString(str1, str2, i+1, j+1);
            ans = Math.min(option1, Math.min(option2, option3));
        }
        return ans;    
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter word 1 : ");
        String str1 = scn.nextLine();
        System.out.print("Enter word 2 : ");
        String str2 = scn.nextLine();
        int ans = convertString(str1,str2,0,0);
        System.out.println("Min no of operations are : " + ans);
        scn.close();
    }
}
