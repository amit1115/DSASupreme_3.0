package Assignment;
import java.util.*;

// t.c = o(n)
// s.c = o(n)
public class lastOccOfChar {

    public static int ans = -1;

    // Search from right to left =========================================================
    public static void findOccurance(String str, char ch, int i)
    {
        if(i >= str.length()) return;
        
        if(str.charAt(i) == ch) 
           ans = i;
        
        findOccurance(str, ch, i+1);
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the string");
        String str = scn.next();
        System.out.println("Enter the char");
        char ch = scn.next().charAt(0);  // reads first char of the input
        findOccurance(str,ch,0);
        System.out.println("found at : " + ans);
        scn.close();
    }

    // Search from Left to right =====================================================
    // public static void findOccurance(String str, char ch, int i)
    // {
    //     if(i < 0) return;
        
    //     if(str.charAt(i) == ch) 
    //     {
    //         ans = i;
    //         return;
    //     }
        
    //     findOccurance(str, ch, i-1);
    // }

    // public static void main(String[] args) {
    //     Scanner scn = new Scanner(System.in);
    //     System.out.println("Enter the string");
    //     String str = scn.next();
    //     System.out.println("Enter the char");
    //     char ch = scn.next().charAt(0);  // reads first char of the input
    //     findOccurance(str,ch,str.length()-1);
    //     System.out.println("found at : " + ans);
    //     scn.close();
    // }

}
